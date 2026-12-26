# 05 — Teammate Setup and Usage

> **Audience:** the teammate who runs the CapsuleAI backend on their own computer, for example to develop the frontend against it. You need **Docker Desktop** and a **GitHub account**. You do **not** need Java, Maven, PostgreSQL or the backend source code.
> **Terminal:** Windows PowerShell. Bash/macOS/Linux alternatives are in [§16](#16-manual-commands-without-the-script-bash-macos-linux).
> A shorter version of this guide ships with the files: [ops/teammate/README.md](../../../ops/teammate/README.md).

## Table of contents

1. [What you will have at the end](#1-what-you-will-have-at-the-end)
2. [Files you receive and software you install](#2-files-you-receive-and-software-you-install)
3. [GitHub access and your personal access token](#3-github-access-and-your-personal-access-token)
4. [Sign in to GHCR](#4-sign-in-to-ghcr)
5. [Create your local configuration](#5-create-your-local-configuration)
6. [Start the environment](#6-start-the-environment)
7. [Check container health](#7-check-container-health)
8. [Use the backend API](#8-use-the-backend-api)
9. [Connect your frontend](#9-connect-your-frontend)
10. [View test emails](#10-view-test-emails)
11. [Update to a newer backend](#11-update-to-a-newer-backend)
12. [Select a previous backend version](#12-select-a-previous-backend-version)
13. [Stop, restart and keep your data](#13-stop-restart-and-keep-your-data)
14. [Docker command differences](#14-docker-command-differences)
15. [Inspect downloaded images](#15-inspect-downloaded-images)
16. [Manual commands without the script (Bash, macOS, Linux)](#16-manual-commands-without-the-script-bash-macos-linux)
17. [Diagnose common errors](#17-diagnose-common-errors)
18. [Sign out of GHCR](#18-sign-out-of-ghcr)
19. [Checklist and key takeaways](#19-checklist-and-key-takeaways)

---

## 1. What you will have at the end

★★★★★ — Essential.

| Address on your computer | What it is |
| --- | --- |
| `http://localhost:8080` | The CapsuleAI backend API |
| `http://localhost:8025` | Mailpit: a fake inbox showing every email the backend sends |
| `localhost:5434` | PostgreSQL (optional, for a database tool such as pgAdmin) |

Four containers run together, started by one command: `backend` (downloaded from GitHub Container Registry), `postgres`, `mailpit` and `s3mock` (local photo storage). Your data is kept in two Docker volumes between restarts.

---

## 2. Files you receive and software you install

★★★★★ — Essential.

**Files** (from the backend developer, for example as a zip of the repository folder `ops/teammate/`). Put them in a folder of your choice, for example `C:\Users\<you>\capsuleai-backend`:

| File | Purpose |
| --- | --- |
| `compose.yaml` | Describes the four containers |
| `.env.example` | Template for your private settings |
| `capsuleai.ps1` | Helper with simple commands (`init`, `start`, `update`, …) |
| `README.md` | Short version of this guide |

You will create a fifth file, `.env`, yourself (§5). **Never** ask for or use the developer's `.env`, and never send yours to anyone.

**Software:**

- **Docker Desktop** ([installation guide](https://docs.docker.com/desktop/setup/install/windows-install/)) with the WSL 2 backend (the default on Windows 11). After installing, start Docker Desktop and wait until it shows *Engine running*.
- Windows PowerShell is already part of Windows. Nothing else is needed.

**Check (PowerShell, any folder):**

```powershell
docker version --format '{{.Server.Version}}'
docker compose version
```

**Example output:**

```text
29.x.x
Docker Compose version v2.x.x
```

If the first command prints `error during connect`, Docker Desktop is not running.

---

## 3. GitHub access and your personal access token

★★★★★ — Essential.

The backend image is **private**. Two things are needed:

**3.1 Access to the package.** The backend developer grants your GitHub account the **Read** role on the `capsuleai-backend` package. You receive an invitation by email / GitHub notification: **accept it**. (If you are already a collaborator on the CapsuleAI repository, you may already have access through the repository.)

**3.2 A personal access token (classic) with `read:packages`.** Docker uses it instead of your GitHub password. GitHub Container Registry does **not** accept fine-grained tokens.

1. On GitHub: click your profile picture → **Settings**.
2. Left sidebar, at the bottom: **Developer settings**.
3. **Personal access tokens** → **Tokens (classic)**.
4. **Generate new token** → **Generate new token (classic)**.
5. **Note:** `CapsuleAI GHCR pull` · **Expiration:** for example 90 days.
6. **Select scopes:** tick **only** `read:packages`. Do not tick `repo`, `write:packages` or anything else.
7. Click **Generate token** and **copy it now**: GitHub shows it only once.

> **Security:** the token is a password. Do not paste it into chats, files in a repository, or screenshots. If it leaks, delete it on the same page and create a new one.

---

## 4. Sign in to GHCR

★★★★★ — Essential.

**Terminal:** PowerShell · **Folder:** any

```powershell
docker login ghcr.io -u <your-github-username>
```

At the `Password:` prompt, **paste the token** (nothing appears while you paste, that is normal) and press Enter.

**Example output:**

```text
Password:
Login Succeeded
```

Docker Desktop stores the credential in the Windows Credential Manager; you need to do this only once per computer (and again when the token expires).

**Common failures:** `unauthorized` or `denied` → wrong username, a fine-grained token, a token without `read:packages`, or an expired token.

---

## 5. Create your local configuration

★★★★★ — Essential.

**Terminal:** PowerShell · **Folder:** the folder with the four files

```powershell
Set-Location "$HOME\capsuleai-backend"
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 init
```

- `-ExecutionPolicy Bypass -File …` lets this one script run even if script execution is blocked on your computer; it changes no system setting.
- `init` copies `.env.example` to `.env` and fills in two **random secrets**: `POSTGRES_PASSWORD` (database password) and `CAPSULE_JWT_SIGNING_SECRET` (key that signs login tokens). They never leave your computer. `init` never overwrites an existing `.env`.

**Example output:**

```text
==> Creating .env with new random secrets
Created C:\Users\you\capsuleai-backend\.env (secrets are not displayed). Keep this file private.
Next: log in to GHCR once (see README), then run: .\capsuleai.ps1 start
```

**Settings you may change in `.env`** (open it in any text editor):

| Variable | Default | Change when |
| --- | --- | --- |
| `CAPSULEAI_BACKEND_TAG` | `main` | You want a specific version (prefer `capsuleai.ps1 use …`, §12) |
| `BACKEND_HOST_PORT` | `8080` | Port 8080 is taken on your computer |
| `MAILPIT_UI_HOST_PORT` | `8025` | Port 8025 is taken |
| `POSTGRES_HOST_PORT` | `5434` | Port 5434 is taken |
| `CAPSULE_CORS_ALLOWED_ORIGINS` | Swagger Editor, `http://localhost:5173`, `http://localhost:3000` | Your web frontend runs on another origin (§9) |
| `BACKEND_BIND_ADDRESS` | `127.0.0.1` | Only for testing from a phone on your network (§9.4) |

> **Do not change `POSTGRES_PASSWORD` after the first start.** PostgreSQL stores the password when it creates the database the first time. A different value in `.env` later means the backend cannot log in (see [07](07_Troubleshooting_and_FAQ.md#17-database-authentication-failure)).

---

## 6. Start the environment

★★★★★ — Essential.

**Recommended, everything at once:**

```powershell
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 start
```

`start` runs `docker compose up --detach --wait --wait-timeout 300`: it downloads missing images (the first time about 140 MB for the backend plus PostgreSQL, Mailpit and S3Mock), creates the network and volumes, starts PostgreSQL, Mailpit and S3Mock first, then the backend, and waits until all are healthy. On a new database the backend creates all tables automatically (Flyway migrations).

**Example output** (abridged):

```text
==> Starting ghcr.io/luubinhdeptrai/capsuleai-backend:main with PostgreSQL, Mailpit and S3Mock
    docker compose up --detach --wait --wait-timeout 300
 ✔ Container capsuleai-teammate-postgres-1  Healthy
 ✔ Container capsuleai-teammate-mailpit-1   Healthy
 ✔ Container capsuleai-teammate-backend-1   Healthy
    docker compose ps
...
Backend API:   http://localhost:8080   (GET / answers 401: expected, every API except login needs a token)
Mailpit inbox: http://localhost:8025   (password-reset emails)
PostgreSQL:    localhost:5434   (optional, for pgAdmin; user/database from .env)
```

**Step by step** (to understand the parts; same folder):

```powershell
docker compose up --detach postgres mailpit s3mock   # supporting services only
docker compose ps                                    # wait until postgres and mailpit show (healthy)
docker compose up --detach --wait backend            # then the backend
```

Compose reads `.env` from the folder of `compose.yaml` automatically.

> **Tip:** you can create a shortcut for this PowerShell window: `function capsuleai { powershell -ExecutionPolicy Bypass -File "$HOME\capsuleai-backend\capsuleai.ps1" @args }`, then type `capsuleai start`, `capsuleai status`, and so on.

---

## 7. Check container health

★★★★☆ — Very important.

```powershell
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 status     # = docker compose ps --all
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 logs       # backend logs; Ctrl+C stops following
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 logs postgres
```

**Example output** of `status`:

```text
NAME                            SERVICE    STATUS                    PORTS
capsuleai-teammate-backend-1    backend    Up 3 minutes (healthy)    127.0.0.1:8080->8080/tcp
capsuleai-teammate-mailpit-1    mailpit    Up 3 minutes (healthy)    127.0.0.1:8025->8025/tcp
capsuleai-teammate-postgres-1   postgres   Up 3 minutes (healthy)    127.0.0.1:5434->5432/tcp
capsuleai-teammate-s3mock-1     s3mock     Up 3 minutes              9090/tcp, ...
```

| Status | Meaning |
| --- | --- |
| `(healthy)` | Working |
| `(health: starting)` | Still starting; the backend needs up to about a minute |
| `(unhealthy)` or `Exited (1)` | Problem: read `logs` and [07](07_Troubleshooting_and_FAQ.md) |

---

## 8. Use the backend API

★★★★★ — Essential.

- **Base URL:** `http://localhost:8080` (or your `BACKEND_HOST_PORT`).
- **API contract:** `docs/05-api/openapi.yaml` in the repository (ask the developer for the file, or import it into Postman).
- `GET http://localhost:8080/` answers **401**: expected, because almost everything requires a login token.

**Test registration, login and a protected endpoint (PowerShell):**

```powershell
$base = 'http://localhost:8080'
$email = "me-$(Get-Random)@capsuleai.test"
$password = 'My local password 2026'      # 12 to 128 characters

# Register: answers 201 Created
$register = @{ email = $email; password = $password; confirmPassword = $password; displayName = 'Local Tester' } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri "$base/api/v1/auth/registrations" -ContentType 'application/json' -Body $register

# Log in: the response contains accessToken (kept in a variable, not printed)
$login = Invoke-RestMethod -Method Post -Uri "$base/api/v1/auth/login" -ContentType 'application/json' -Body (@{ email = $email; password = $password } | ConvertTo-Json)
$headers = @{ Authorization = "Bearer $($login.accessToken)" }

# Protected endpoint with the token
Invoke-RestMethod -Uri "$base/api/v1/wardrobe/garments" -Headers $headers | Select-Object resultState

# The same endpoint without the token: 401
curl.exe --silent --output NUL --write-out '%{http_code}' "$base/api/v1/wardrobe/garments"
```

**Example output:**

```text
resultState
-----------
EMPTY_WARDROBE
401
```

`409` on registration means the email is already registered; `400` means invalid input (for example a password shorter than 12 characters).

---

## 9. Connect your frontend

★★★★★ — Essential.

`localhost` means "this machine" **from the point of view of whoever makes the request**. Where your frontend's code runs decides which address it must use.

```mermaid
flowchart LR
    subgraph pc["Your computer"]
        browser["Browser app<br/>origin http://localhost:5173"]
        fecont["Frontend server container<br/>(SSR / proxy)"]
        emu["Android emulator"]
        port["Published port<br/>127.0.0.1:8080"]
        be["backend container"]
    end
    phone["Phone on the same Wi-Fi"]
    browser -->|"http://localhost:8080"| port
    emu -->|"http://10.0.2.2:8080"| port
    fecont -->|"http://host.docker.internal:8080<br/>or http://backend:8080 on the Compose network"| be
    phone -->|"http://PC-LAN-IP:8080<br/>only with BACKEND_BIND_ADDRESS=0.0.0.0"| port
    port --> be
```

| Where the calling code runs | API base URL | Extra requirements |
| --- | --- | --- |
| **9.1** Browser app on this computer (dev server such as `http://localhost:5173`) | `http://localhost:8080` | The page's origin must be listed in `CAPSULE_CORS_ALLOWED_ORIGINS` |
| Browser app whose files are served from a container | `http://localhost:8080` | The **browser** makes the calls, and the browser runs on your computer |
| **9.2** Server-side code in another container (SSR, API proxy) | `http://host.docker.internal:8080` (Docker Desktop), or attach the container to the network `capsuleai-teammate_default` and use `http://backend:8080` | `localhost` inside a container is that container itself |
| **9.3** Android emulator | `http://10.0.2.2:8080` | `10.0.2.2` is the emulator's alias for your computer's loopback. Android 9+ blocks plain HTTP by default: your development build needs a cleartext exception |
| iOS Simulator (Mac only) | `http://localhost:8080` | The simulator shares the Mac's network; App Transport Security may need a development exception for HTTP |
| **9.4** Physical phone/tablet on the same Wi-Fi | `http://<your PC's LAN IP>:8080` | Extra steps below |

Both container options in 9.2 were tested with Docker Desktop on Windows.

**9.1 CORS (browser apps only).** Browsers refuse API responses unless the backend allows the page's **origin** (scheme + host + port, for example `http://localhost:5173`). Edit `.env`:

```text
CAPSULE_CORS_ALLOWED_ORIGINS=https://editor.swagger.io,http://localhost:5173,http://localhost:3000,http://localhost:4200
```

Then apply it: `powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 restart`. (`restart`/`start` recreate the backend with the new setting; plain `docker compose restart` would **not** apply `.env` changes.) Native mobile apps are not affected by CORS.

**9.2 Attach a frontend container to the backend network** (Compose file of your frontend):

```yaml
services:
  frontend:
    # ...
    networks: [capsuleai]
networks:
  capsuleai:
    name: capsuleai-teammate_default
    external: true
```

**9.4 Phone on the same network.** This exposes the backend to everyone on that network: use it only on a trusted home network and undo it afterwards.

1. In `.env`, set `BACKEND_BIND_ADDRESS=0.0.0.0`, then `.\capsuleai.ps1 restart`.
2. Find your PC's address: `ipconfig` → **IPv4 Address** of your Wi-Fi adapter, for example `192.168.1.23` (an example; yours differs).
3. If the phone cannot connect, allow the port in Windows Defender Firewall (PowerShell **as Administrator**), for private networks only:

   ```powershell
   New-NetFirewallRule -DisplayName 'CapsuleAI backend 8080 (dev)' -Direction Inbound -Protocol TCP -LocalPort 8080 -Action Allow -Profile Private
   ```

4. Use `http://192.168.1.23:8080` in the app.
5. **Afterwards:** set `BACKEND_BIND_ADDRESS=127.0.0.1` again, `restart`, and remove the rule: `Remove-NetFirewallRule -DisplayName 'CapsuleAI backend 8080 (dev)'`.

---

## 10. View test emails

★★★☆☆ — Important.

Open `http://localhost:8025`. Every email the backend sends (for example password-reset emails) appears here. Nothing is sent to real addresses.

Test it:

```powershell
Invoke-WebRequest -UseBasicParsing -Method Post -Uri "$base/api/v1/auth/password-reset/request" -ContentType 'application/json' -Body (@{ email = $email } | ConvertTo-Json) | Select-Object StatusCode
```

**Example output:** `StatusCode 202`. A few seconds later the email is in the Mailpit inbox. Its link uses the app scheme `capsuleai://reset-password` (configurable with `CAPSULE_PASSWORD_RESET_LINK` in `.env`).

---

## 11. Update to a newer backend

★★★★★ — Essential.

When the developer tells you a new version is available (every merge into `main` publishes one):

```powershell
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 update
```

`update` = `docker compose pull backend` (download the newest image for your tag) → `docker compose up --detach --wait` (recreate **only** the backend with it) → `version` (show what runs now). Your database and photos stay. If the new version contains database migrations, the backend applies them automatically at startup.

```mermaid
flowchart TD
    a["Developer: new version published to main"] --> b["You: capsuleai.ps1 update"]
    b --> c["docker compose pull backend<br/>downloads only changed layers"]
    c --> d{"Pull succeeded?"}
    d -->|"no: denied / unauthorized"| e["docker login ghcr.io again,<br/>check package access"]
    d -->|"yes"| f["docker compose up --wait<br/>recreates the backend container"]
    f --> g["Flyway applies new migrations<br/>to your existing database"]
    g --> h["capsuleai.ps1 version<br/>shows the new source revision"]
```

**Example output** (end of `update`):

```text
Configured image: ghcr.io/luubinhdeptrai/capsuleai-backend:main
Container:        running, created from ghcr.io/luubinhdeptrai/capsuleai-backend:main
Image ID:         sha256:5e6f…
Source revision:  1a2b3c4d…
Image built at:   2026-12-26T10:15:42Z
Registry digest:  ghcr.io/luubinhdeptrai/capsuleai-backend@sha256:7a8b…
```

> **Downloaded but not running?** `docker pull` alone only downloads. The running container keeps using the old image until it is recreated. `version` warns you: "A different image … has been downloaded, but the container still runs the old one." Fix: `.\capsuleai.ps1 start`.

---

## 12. Select a previous backend version

★★★★☆ — Very important.

Every published version has a fixed tag `sha-<full commit id>`. The developer can give you the tag (it is shown in the GitHub Actions run summary and on the package page).

```powershell
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 use sha-1a2b3c4d5e6f7a8b9c0d1e2f3a4b5c6d7e8f9a0b   # example tag
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 use main                                          # back to the newest
```

`use` writes the tag into `.env` (`CAPSULEAI_BACKEND_TAG`), pulls it and recreates the backend. A digest-pinned tag such as `main@sha256:…` is accepted too.

> **Database warning:** going **back** to an older version does **not** undo database changes made by a newer version. An older backend usually still starts, but may fail on features whose tables changed. If it misbehaves, ask the developer; see [06 Scenario 10](06_Daily_Workflow_and_Version_Management.md#scenario-10--i-need-to-return-to-a-previous-backend-image). Make a backup (§13.3) before switching back.

---

## 13. Stop, restart and keep your data

★★★★★ — Essential.

### 13.1 Everyday commands

| Command | Containers | Your data (database, photos) |
| --- | --- | --- |
| `.\capsuleai.ps1 stop` | Stopped (still exist) | **Kept** |
| `.\capsuleai.ps1 start` | Started / recreated if configuration changed | **Kept** |
| `.\capsuleai.ps1 restart` | Stopped, then started (applies `.env` changes) | **Kept** |
| `.\capsuleai.ps1 down` | Removed (with the network) | **Kept** (volumes stay) |
| `.\capsuleai.ps1 update` / `use <tag>` | Backend recreated | **Kept** |
| Restarting Windows / Docker Desktop | Stopped; start again with `start` | **Kept** |

Data lives in the Docker volumes `capsuleai-teammate_pgdata` (database) and `capsuleai-teammate_s3mockdata` (photos).

### 13.2 Commands that delete data permanently

> **DANGER — these permanently delete your CapsuleAI database and photos. There is no undo.**
>
> | Command | Deletes |
> | --- | --- |
> | `.\capsuleai.ps1 reset-data` (asks you to type `DELETE`) | This stack's volumes |
> | `docker compose down --volumes` / `docker compose down -v` | This stack's volumes |
> | `docker volume rm capsuleai-teammate_pgdata` | The database |
> | `docker volume prune`, `docker system prune --volumes` | **Every** unused volume on your computer, from any project |
> | Docker Desktop → **Troubleshoot** → *Clean / Purge data* or *Reset to factory defaults* | **Everything** in Docker Desktop |
> | Uninstalling Docker Desktop | Everything |
>
> Deleting `.env` does not delete data, but a **new** `.env` has a new database password that no longer matches your existing database (see §5).

### 13.3 Back up and restore the database

**Back up** (backend may keep running; same folder):

```powershell
docker compose exec postgres pg_dump --username capsuleai --dbname capsuleai --format custom --file /tmp/capsuleai.dump
docker compose cp postgres:/tmp/capsuleai.dump .\capsuleai-backup.dump
```

The dump is written inside the container, then copied out. This avoids PowerShell 5.1 changing the bytes of binary output redirected with `>`. Keep the file private: it contains all accounts and data.

**Restore** (replaces the current database contents):

```powershell
docker compose stop backend
docker compose cp .\capsuleai-backup.dump postgres:/tmp/capsuleai.dump
docker compose exec postgres pg_restore --username capsuleai --dbname capsuleai --clean --if-exists /tmp/capsuleai.dump
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 start
```

(If you changed `POSTGRES_USER`/`POSTGRES_DB` in `.env`, use those names instead of `capsuleai`.) Photos in S3Mock are not part of this backup.

---

## 14. Docker command differences

★★★★☆ — Very important.

| Command | What it does | Downloads? | Creates containers? | Data |
| --- | --- | --- | --- | --- |
| `docker pull <image>` | Downloads one image | Yes | No | — |
| `docker run <image>` | Creates **and** starts one new container from an image (pulls if missing) | If missing | Yes, every time | Its own; not part of the Compose stack |
| `docker compose pull` | Downloads the images of the services in `compose.yaml` | Yes | No | — |
| `docker compose up -d` | Creates missing containers, **recreates** changed ones, starts all | If missing | Yes / recreates | Kept |
| `docker compose start` | Starts **existing** stopped containers; no changes applied | No | No | Kept |
| `docker compose stop` | Stops containers; they still exist | No | No | Kept |
| `docker compose down` | Stops and **removes** containers and the network | No | Removes | Kept (volumes stay) |
| `docker compose down --volumes` | As `down`, **plus deletes the volumes** | No | Removes | **Deleted** |

**Rule of thumb:** after `pull`, use `up` (not `start`) so the container is recreated from the new image. Use the stack's commands rather than `docker run` for the backend: `docker run` would start a container without the database, configuration or network.

---

## 15. Inspect downloaded images

★★★☆☆ — Important.

```powershell
docker image ls ghcr.io/luubinhdeptrai/capsuleai-backend
docker image inspect ghcr.io/luubinhdeptrai/capsuleai-backend:main --format '{{json .Config.Labels}}'
powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 version
```

**Example output** of the first command:

```text
REPOSITORY                                 TAG       IMAGE ID       CREATED        SIZE
ghcr.io/luubinhdeptrai/capsuleai-backend   main      5e6f7a8b9c0d   2 hours ago    494MB
```

The label `org.opencontainers.image.revision` is the exact source commit; give it to the developer when you report a bug.

Old image versions accumulate after many updates. You may remove **old backend images that no container uses**: `docker image rm <IMAGE ID>`. Docker refuses to remove an image a container still uses.

---

## 16. Manual commands without the script (Bash, macOS, Linux)

★★★☆☆ — Important.

`capsuleai.ps1` is only a convenience. Everything works with plain Docker commands in the folder with `compose.yaml` (Bash shown; the `docker` commands are identical in PowerShell):

```bash
# once: create .env with random secrets
cp .env.example .env
db_password="$(openssl rand -hex 24)"
jwt_secret="$(openssl rand -base64 48 | tr -d '\n')"
sed -i.bak "s|^POSTGRES_PASSWORD=.*|POSTGRES_PASSWORD=$db_password|; s|^CAPSULE_JWT_SIGNING_SECRET=.*|CAPSULE_JWT_SIGNING_SECRET=$jwt_secret|" .env && rm .env.bak
chmod 600 .env

docker login ghcr.io -u <your-github-username>       # password: your classic PAT
docker compose up --detach --wait                     # start (= capsuleai.ps1 start)
docker compose ps --all                               # status
docker compose logs --follow --tail 200 backend       # logs
docker compose pull backend && docker compose up --detach --wait   # update
docker compose stop                                   # stop, data kept
docker compose down                                   # remove containers, data kept
```

To choose a version, edit `CAPSULEAI_BACKEND_TAG=` in `.env`, then run the update line.

> **Apple Silicon and other ARM computers:** the image is built for `linux/amd64`. Docker Desktop runs it through emulation, which works but starts more slowly. See [07](07_Troubleshooting_and_FAQ.md).

---

## 17. Diagnose common errors

★★★★☆ — Very important.

| Message or symptom | Likely cause | Fix |
| --- | --- | --- |
| `No .env file yet` | `init` not run | `.\capsuleai.ps1 init` |
| `unauthorized`, `denied`, `denied: permission_denied` on pull | Not logged in, wrong token type/scope, invitation not accepted, no access | §3–§4; ask the developer to check your access |
| `manifest unknown` / `not found` | Tag does not exist (typo, or not published yet) | Check `CAPSULEAI_BACKEND_TAG`; `use main` |
| `Bind for 127.0.0.1:8080 failed: port is already allocated` | Something else uses the port | Change `BACKEND_HOST_PORT` in `.env`, `start` |
| Backend `unhealthy` / keeps restarting | Configuration or database problem | `.\capsuleai.ps1 logs`, then [07](07_Troubleshooting_and_FAQ.md) |
| `password authentication failed for user "capsuleai"` | `POSTGRES_PASSWORD` changed after the database was created | Put the old password back, or `reset-data` (deletes data) |
| Browser console: `blocked by CORS policy` | Frontend origin not allowed | §9.1 |
| Frontend in a container gets `connection refused` on `localhost:8080` | `localhost` is the container itself | §9.2 |
| New version announced, but behaviour unchanged | Old container still running | `.\capsuleai.ps1 update`, check `version` |
| `execution of scripts is disabled on this system` | PowerShell execution policy | Use `powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 …` |

The full troubleshooting guide is [07 Troubleshooting and FAQ](07_Troubleshooting_and_FAQ.md).

---

## 18. Sign out of GHCR

★★☆☆☆ — Useful.

```powershell
docker logout ghcr.io
```

**Example output:** `Removing login credentials for ghcr.io`. To revoke the token completely: GitHub → **Settings** → **Developer settings** → **Personal access tokens** → **Tokens (classic)** → **Delete** next to the token. Images already downloaded keep working; new pulls need a new login.

---

## 19. Checklist and key takeaways

**First time:**

- [ ] Docker Desktop installed and running.
- [ ] Package invitation accepted (or repository access confirmed).
- [ ] Classic PAT with only `read:packages` created and stored safely.
- [ ] `docker login ghcr.io -u <username>` → `Login Succeeded`.
- [ ] `.\capsuleai.ps1 init` → `.env` created (never shared).
- [ ] `.\capsuleai.ps1 start` → backend healthy; `http://localhost:8025` opens.

**Every day:** `start` when you begin, `stop` when you finish, `update` when a new version is announced, `version` when reporting a bug.

**Key takeaways:**

- One folder, four files, one private `.env`; Docker Desktop is the only software you need.
- `stop` and `down` keep data; anything with `--volumes`, `prune` or `reset-data` deletes it.
- After pulling a new image, the container must be **recreated** (`update`/`start` do this).
- `localhost` depends on who is asking: browser → `localhost:8080`; emulator → `10.0.2.2:8080`; containers → `host.docker.internal:8080` or `backend:8080`.

**Official references:** [Working with the Container registry](https://docs.github.com/en/packages/working-with-a-github-packages-registry/working-with-the-container-registry) · [Managing personal access tokens](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/managing-your-personal-access-tokens) · [docker login](https://docs.docker.com/reference/cli/docker/login/) · [Docker Compose CLI](https://docs.docker.com/reference/cli/docker/compose/) · [Docker Desktop networking](https://docs.docker.com/desktop/features/networking/) · [Android emulator networking](https://developer.android.com/studio/run/emulator-networking)
