<#
.SYNOPSIS
    Runs the published CapsuleAI backend (plus PostgreSQL, Mailpit and S3Mock) on this computer.

.DESCRIPTION
    A thin, readable wrapper around "docker compose" for compose.yaml in this folder. Every command prints
    the docker command it runs, so you can always do the same thing by hand.

    Tested in Windows PowerShell 5.1 (built into Windows 10/11); it avoids 5.1-only features, so PowerShell 7
    is expected to work as well. If script execution is blocked, run it like this
    (affects only this one process, changes no system setting):
        powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 <command>

.PARAMETER Command
    init        Create .env from .env.example with new random secrets (never overwrites an existing .env).
    start       Start everything (pulls the image if missing) and wait until the backend is healthy.
    stop        Stop the containers. Data is kept.
    restart     stop, then start.
    status      Show the containers and their health.
    logs        Follow logs (default: backend). Example: .\capsuleai.ps1 logs postgres
    update      Download the newest image for the configured tag and restart the backend with it.
    use         Switch to another image tag and start it. Example: .\capsuleai.ps1 use sha-<commit sha>
    version     Show which image and source revision is running.
    down        Remove the containers and network. Data volumes are kept.
    reset-data  DANGER: remove containers AND all data volumes (database, photos). Asks for confirmation.
    help        Show this help.

.EXAMPLE
    powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 init
    powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 start
#>
[CmdletBinding()]
param(
    [Parameter(Position = 0)]
    [ValidateSet('init', 'start', 'stop', 'restart', 'status', 'logs', 'update', 'use', 'version', 'down',
        'reset-data', 'help')]
    [string] $Command = 'help',

    [Parameter(Position = 1)]
    [string] $Argument
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

$ComposeFile = Join-Path $PSScriptRoot 'compose.yaml'
$EnvFile = Join-Path $PSScriptRoot '.env'
$EnvExample = Join-Path $PSScriptRoot '.env.example'
$StartTimeoutSeconds = 300

function Write-Step([string] $Message) {
    Write-Host ''
    Write-Host "==> $Message" -ForegroundColor Cyan
}

function Invoke-Compose {
    # Runs "docker compose <arguments>" for compose.yaml next to this script, echoes the command, and stops
    # on a non-zero exit code. (Compose reads .env from the same folder automatically.)
    param([Parameter(Mandatory = $true)][string[]] $Arguments)
    $shown = "docker compose $($Arguments -join ' ')"
    Write-Host "    $shown" -ForegroundColor DarkGray
    & docker compose --file $ComposeFile @Arguments
    if ($LASTEXITCODE -ne 0) {
        throw "'$shown' failed with exit code $LASTEXITCODE (see the docker message above)."
    }
}

function Test-Docker {
    # Runs docker quietly and returns $true on exit code 0. In Windows PowerShell 5.1, redirecting a native
    # command's error output while $ErrorActionPreference is 'Stop' would throw, so relax it just here.
    param([Parameter(Mandatory = $true)][string[]] $Arguments)
    $previous = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    try {
        & docker @Arguments *> $null
        return ($LASTEXITCODE -eq 0)
    } catch {
        return $false
    } finally {
        $ErrorActionPreference = $previous
    }
}

function Assert-Docker {
    if (-not (Get-Command docker -ErrorAction SilentlyContinue)) {
        throw 'The docker command was not found. Install Docker Desktop and open a new terminal.'
    }
    if (-not (Test-Docker -Arguments @('info', '--format', '{{.ServerVersion}}'))) {
        throw 'Docker is not running. Start Docker Desktop, wait until it says "Engine running", and try again.'
    }
    if (-not (Test-Docker -Arguments @('compose', 'version'))) {
        throw 'Docker Compose v2 ("docker compose") is not available. Update Docker Desktop.'
    }
}

function Read-EnvFile {
    # Returns the NAME=value pairs of .env as a hashtable (comments and blank lines ignored).
    $values = @{}
    if (-not (Test-Path -LiteralPath $EnvFile)) { return $values }
    foreach ($line in [System.IO.File]::ReadAllLines($EnvFile)) {
        if ($line -match '^\s*([A-Za-z_][A-Za-z0-9_]*)=(.*)$') {
            $values[$Matches[1]] = $Matches[2].Trim()
        }
    }
    return $values
}

function Get-EnvValue([hashtable] $Values, [string] $Name, [string] $Default) {
    if ($Values.ContainsKey($Name) -and $Values[$Name] -ne '') { return $Values[$Name] }
    return $Default
}

function Write-TextFileUtf8NoBom([string] $Path, [string] $Text) {
    # Docker Compose reads .env as UTF-8; Windows PowerShell 5.1's Set-Content would add a BOM.
    [System.IO.File]::WriteAllText($Path, $Text, (New-Object System.Text.UTF8Encoding($false)))
}

function Set-EnvValue([string] $Name, [string] $Value) {
    $text = [System.IO.File]::ReadAllText($EnvFile)
    $pattern = "(?m)^$([regex]::Escape($Name))=.*$"
    if ([regex]::IsMatch($text, $pattern)) {
        $text = [regex]::Replace($text, $pattern, "$Name=$Value")
    } else {
        if (-not $text.EndsWith("`n")) { $text += "`n" }
        $text += "$Name=$Value`n"
    }
    Write-TextFileUtf8NoBom -Path $EnvFile -Text $text
}

function New-RandomBytes([int] $Count) {
    $bytes = New-Object byte[] $Count
    $generator = [System.Security.Cryptography.RandomNumberGenerator]::Create()
    try { $generator.GetBytes($bytes) } finally { $generator.Dispose() }
    return , $bytes
}

function Assert-EnvReady {
    if (-not (Test-Path -LiteralPath $EnvFile)) {
        throw "No .env file yet. Run: powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 init"
    }
    $values = Read-EnvFile
    foreach ($name in @('POSTGRES_PASSWORD', 'CAPSULE_JWT_SIGNING_SECRET')) {
        if ((Get-EnvValue $values $name '') -eq '') {
            throw "$name is empty in .env. Delete .env and run init again, or set a value by hand (see README)."
        }
    }
    return $values
}

function Get-ImageReference([hashtable] $Values) {
    $image = Get-EnvValue $Values 'CAPSULEAI_BACKEND_IMAGE' 'ghcr.io/luubinhdeptrai/capsuleai-backend'
    $tag = Get-EnvValue $Values 'CAPSULEAI_BACKEND_TAG' 'main'
    return "${image}:${tag}"
}

function Write-Urls([hashtable] $Values) {
    $port = Get-EnvValue $Values 'BACKEND_HOST_PORT' '8080'
    $mailPort = Get-EnvValue $Values 'MAILPIT_UI_HOST_PORT' '8025'
    $dbPort = Get-EnvValue $Values 'POSTGRES_HOST_PORT' '5434'
    Write-Host ''
    Write-Host "Backend API:   http://localhost:$port   (GET / answers 401: expected, every API except login needs a token)"
    Write-Host "Mailpit inbox: http://localhost:$mailPort   (password-reset emails)"
    Write-Host "PostgreSQL:    localhost:$dbPort   (optional, for pgAdmin; user/database from .env)"
}

function Show-PullHelp {
    Write-Host ''
    Write-Host 'If the error says "denied", "unauthorized" or "manifest unknown":' -ForegroundColor Yellow
    Write-Host '  - Log in once: docker login ghcr.io -u <your-github-username>   (password: your classic PAT with read:packages)'
    Write-Host '  - Ask the backend developer to give your GitHub account Read access to the capsuleai-backend package.'
    Write-Host '  - Check CAPSULEAI_BACKEND_TAG in .env (it must be an existing tag such as main or sha-<commit sha>).'
}

function Start-Stack {
    $values = Assert-EnvReady
    Write-Step "Starting $(Get-ImageReference $values) with PostgreSQL, Mailpit and S3Mock"
    try {
        Invoke-Compose -Arguments @('up', '--detach', '--wait', '--wait-timeout', "$StartTimeoutSeconds")
    } catch {
        Show-PullHelp
        Write-Host '  - Otherwise read the backend log: .\capsuleai.ps1 logs' -ForegroundColor Yellow
        throw
    }
    Invoke-Compose -Arguments @('ps')
    Write-Urls $values
}

function Show-Version {
    $values = Read-EnvFile
    $configured = Get-ImageReference $values
    Write-Host "Configured image: $configured"
    $container = (& docker compose --file $ComposeFile ps --all --quiet backend)
    if ($LASTEXITCODE -ne 0 -or -not $container) {
        Write-Host 'The backend container does not exist yet (run start).'
        return
    }
    $container = @($container)[0]
    $runningImageId = (& docker inspect --format '{{.Image}}' $container)
    $runningImageRef = (& docker inspect --format '{{.Config.Image}}' $container)
    $state = (& docker inspect --format '{{.State.Status}}' $container)
    # Labels as JSON, parsed here: Windows PowerShell 5.1 would strip the double quotes that a template such
    # as {{ index .Config.Labels "name" }} needs when passing it to docker.
    $labels = (& docker image inspect --format '{{json .Config.Labels}}' $runningImageId) | ConvertFrom-Json
    $revision = 'unknown'
    $created = 'unknown'
    if ($labels) {
        $revisionProperty = $labels.PSObject.Properties['org.opencontainers.image.revision']
        $createdProperty = $labels.PSObject.Properties['org.opencontainers.image.created']
        if ($revisionProperty) { $revision = $revisionProperty.Value }
        if ($createdProperty) { $created = $createdProperty.Value }
    }
    Write-Host "Container:        $state, created from $runningImageRef"
    Write-Host "Image ID:         $runningImageId"
    Write-Host "Source revision:  $revision"
    Write-Host "Image built at:   $created"
    $digests = (& docker image inspect --format '{{range .RepoDigests}}{{println .}}{{end}}' $runningImageId)
    if ($digests) { Write-Host "Registry digest:  $((@($digests) | Where-Object { $_ }) -join ', ')" }

    $localImageId = $null
    if (Test-Docker -Arguments @('image', 'inspect', $configured)) {
        $localImageId = (& docker image inspect --format '{{.Id}}' $configured)
    }
    if ($localImageId -and $localImageId -ne $runningImageId) {
        Write-Host ''
        Write-Host "A different image for $configured has been downloaded, but the container still runs the old one." -ForegroundColor Yellow
        Write-Host 'Run ".\capsuleai.ps1 start" to recreate the backend with it.' -ForegroundColor Yellow
    }
}

try {
    switch ($Command) {
        'help' {
            Get-Help -Name $PSCommandPath -Detailed
        }

        'init' {
            if (Test-Path -LiteralPath $EnvFile) {
                Write-Host '.env already exists: keeping it unchanged (existing secrets and data stay valid).'
                $null = Assert-EnvReady
                break
            }
            if (-not (Test-Path -LiteralPath $EnvExample)) { throw ".env.example not found next to this script." }
            Write-Step 'Creating .env with new random secrets'
            $databasePassword = -join ((New-RandomBytes 24) | ForEach-Object { $_.ToString('x2') })
            $signingSecret = [Convert]::ToBase64String((New-RandomBytes 48))
            $text = [System.IO.File]::ReadAllText($EnvExample)
            $text = [regex]::Replace($text, '(?m)^POSTGRES_PASSWORD=.*$', "POSTGRES_PASSWORD=$databasePassword")
            $text = [regex]::Replace($text, '(?m)^CAPSULE_JWT_SIGNING_SECRET=.*$', "CAPSULE_JWT_SIGNING_SECRET=$signingSecret")
            Write-TextFileUtf8NoBom -Path $EnvFile -Text $text
            Write-Host "Created $EnvFile (secrets are not displayed). Keep this file private."
            Write-Host 'Next: log in to GHCR once (see README), then run: .\capsuleai.ps1 start'
        }

        'start' {
            Assert-Docker
            Start-Stack
        }

        'stop' {
            Assert-Docker
            Write-Step 'Stopping containers (data is kept)'
            Invoke-Compose -Arguments @('stop')
        }

        'restart' {
            Assert-Docker
            Write-Step 'Stopping containers (data is kept)'
            Invoke-Compose -Arguments @('stop')
            Start-Stack
        }

        'status' {
            Assert-Docker
            Invoke-Compose -Arguments @('ps', '--all')
        }

        'logs' {
            Assert-Docker
            $service = 'backend'
            if ($Argument) { $service = $Argument }
            Write-Step "Following $service logs (press Ctrl+C to stop following; containers keep running)"
            Invoke-Compose -Arguments @('logs', '--follow', '--tail', '200', $service)
        }

        'update' {
            Assert-Docker
            $values = Assert-EnvReady
            Write-Step "Downloading the newest image for $(Get-ImageReference $values)"
            try {
                Invoke-Compose -Arguments @('pull', 'backend')
            } catch {
                Show-PullHelp
                throw
            }
            Start-Stack
            Show-Version
        }

        'use' {
            Assert-Docker
            if (-not $Argument) { throw 'Give a tag, for example: .\capsuleai.ps1 use main   or   .\capsuleai.ps1 use sha-<commit sha>' }
            if ($Argument -notmatch '^[A-Za-z0-9_][A-Za-z0-9_.-]{0,127}(@sha256:[a-f0-9]{64})?$') {
                throw "'$Argument' is not a valid image tag."
            }
            $null = Assert-EnvReady
            Write-Step "Switching CAPSULEAI_BACKEND_TAG to $Argument"
            Set-EnvValue -Name 'CAPSULEAI_BACKEND_TAG' -Value $Argument
            try {
                Invoke-Compose -Arguments @('pull', 'backend')
            } catch {
                Show-PullHelp
                throw
            }
            Start-Stack
            Show-Version
        }

        'version' {
            Assert-Docker
            Show-Version
        }

        'down' {
            Assert-Docker
            Write-Step 'Removing containers and network (data volumes are kept)'
            Invoke-Compose -Arguments @('down')
        }

        'reset-data' {
            Assert-Docker
            $project = 'capsuleai-teammate'
            Write-Host ''
            Write-Host 'DANGER: this permanently deletes the CapsuleAI database (all accounts and garments) and all' -ForegroundColor Red
            Write-Host "stored photos of the '$project' stack. It cannot be undone." -ForegroundColor Red
            $answer = Read-Host "Type DELETE to continue"
            if ($answer -cne 'DELETE') {
                Write-Host 'Cancelled: nothing was deleted.'
                break
            }
            Write-Step 'Removing containers, network and data volumes'
            Invoke-Compose -Arguments @('down', '--volumes')
            Write-Host 'Done. The next start creates an empty database (Flyway migrates it from scratch).'
        }
    }
} catch {
    # One readable line instead of PowerShell's multi-line error record.
    Write-Host ''
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
    exit 1
}
