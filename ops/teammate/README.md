# CapsuleAI backend — teammate kit

Run the CapsuleAI backend on your computer with **Docker Desktop only**: no Java, Maven, PostgreSQL or source code needed. The backend image is built and tested automatically by GitHub Actions and downloaded from GitHub Container Registry (`ghcr.io/luubinhdeptrai/capsuleai-backend`).

Full guide (in the repository): `docs/engineering/ci-cd/05_Teammate_Setup_and_Usage.md`.

## What is in this folder

| File | Purpose |
| --- | --- |
| `compose.yaml` | Four containers: `backend`, `postgres`, `mailpit` (test inbox), `s3mock` (photo storage) |
| `.env.example` | Template for your private settings |
| `capsuleai.ps1` | Helper commands for Windows PowerShell |
| `seed-community.sql` | Optional demo data: mock users and the outfits they shared |
| `README.md` | This file |
| `.env` | **Created by you** (`init`). Private: never share or commit it |

## One-time setup (Windows PowerShell)

1. **Install and start Docker Desktop** and wait for *Engine running*.
2. **Accept the package invitation** the backend developer sends you on GitHub (role *Read* on `capsuleai-backend`).
3. **Create a classic personal access token:** GitHub → profile picture → **Settings** → **Developer settings** → **Personal access tokens** → **Tokens (classic)** → **Generate new token (classic)**. Tick **only** `read:packages`, then copy the token. Fine-grained tokens do not work with GHCR.
4. **Sign in to GHCR** (paste the token at the password prompt; nothing is shown while pasting):

   ```powershell
   docker login ghcr.io -u <your-github-username>
   ```

   Expected: `Login Succeeded`.
5. **Create your `.env`** with random secrets, then **start**. Run both in this folder:

   ```powershell
   powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 init
   powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 start
   ```

   The first start downloads the images and creates the database (a few minutes).

## Addresses

| Address | What |
| --- | --- |
| `http://localhost:8080` | Backend API (`GET /` answers 401: expected) |
| `http://localhost:8025` | Mailpit: every email the backend sends |
| `localhost:5434` | PostgreSQL, optional (user and database `capsuleai`, password in `.env`) |

Change ports in `.env` (`BACKEND_HOST_PORT`, `MAILPIT_UI_HOST_PORT`, `POSTGRES_HOST_PORT`) if they are taken.

## Commands

Run as `powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 <command>`:

| Command | What it does | Data |
| --- | --- | --- |
| `start` | Start everything and wait until healthy | Kept |
| `stop` | Stop the containers | Kept |
| `restart` | Stop, then start (applies `.env` changes) | Kept |
| `status` | Containers and health | — |
| `logs [service]` | Follow logs (default `backend`); Ctrl+C stops following | — |
| `update` | Download the newest image for your tag and recreate the backend | Kept |
| `use <tag>` | Switch version, e.g. `use sha-<full commit id>`, back with `use main` | Kept |
| `version` | Which image and source commit is running | — |
| `down` | Remove containers and network | Kept |
| `reset-data` | **Deletes the database and photos** (asks you to type `DELETE`) | **Deleted** |

## Connecting a frontend

| Your frontend runs | API base URL |
| --- | --- |
| In a browser on this computer | `http://localhost:8080`. Add the page's origin, e.g. `http://localhost:5173`, to `CAPSULE_CORS_ALLOWED_ORIGINS` in `.env`, then `restart` |
| As server code inside another container | `http://host.docker.internal:8080` |
| In the Android emulator | `http://10.0.2.2:8080` |
| On a phone on the same Wi-Fi | `http://<your PC's IPv4 address>:8080` after setting `BACKEND_BIND_ADDRESS=0.0.0.0` and `restart` (trusted networks only; see the full guide) |

## Fill the Community feed

A new database has no other users, so the feed of their outfits is empty. Add 8 mock users with 28 shared outfits, in this folder, while the containers run (same commands in every shell):

```bash
docker compose cp seed-community.sql postgres:/tmp/seed-community.sql
docker compose exec postgres psql --username capsuleai --dbname capsuleai --set ON_ERROR_STOP=1 --file /tmp/seed-community.sql
```

It adds rows only and can be run again. The backend must already be a version with the Community feed (`update` first); otherwise the script fails and changes nothing. The mock users cannot sign in. The top of the script lists the statements that remove everything again.

## Keep your data safe

- `stop`, `down`, `update`, `use` and restarting your computer **keep** your data (Docker volumes `capsuleai-teammate_pgdata` and `capsuleai-teammate_s3mockdata`).
- **These delete data permanently:** `reset-data`, `docker compose down --volumes`, `docker volume rm …`, `docker volume prune`, `docker system prune --volumes`, and Docker Desktop's *Clean / Purge data* or *Reset to factory defaults*.
- **Do not change `POSTGRES_PASSWORD` after the first start**: the existing database keeps the old password.
- Back up before switching to an older version:

  ```powershell
  docker compose exec postgres pg_dump --username capsuleai --dbname capsuleai --format custom --file /tmp/capsuleai.dump
  docker compose cp postgres:/tmp/capsuleai.dump .\capsuleai-backup.dump
  ```

## Without PowerShell (macOS, Linux, Git Bash)

```bash
cp .env.example .env
sed -i.bak "s|^POSTGRES_PASSWORD=.*|POSTGRES_PASSWORD=$(openssl rand -hex 24)|; s|^CAPSULE_JWT_SIGNING_SECRET=.*|CAPSULE_JWT_SIGNING_SECRET=$(openssl rand -base64 48 | tr -d '\n')|" .env && rm .env.bak
chmod 600 .env
docker login ghcr.io -u <your-github-username>
docker compose up --detach --wait                                   # start
docker compose pull backend && docker compose up --detach --wait    # update
docker compose stop                                                 # stop (data kept)
```

The image is built for `linux/amd64`; on Apple Silicon or other ARM computers Docker Desktop emulates it (slower startup).

## Quick troubleshooting

| Problem | Fix |
| --- | --- |
| `denied` / `unauthorized` when pulling | `docker login ghcr.io` again with a **classic** token that has `read:packages`; check that you accepted the invitation |
| `manifest unknown` | The tag does not exist: `use main`, or copy the exact `sha-…` tag |
| `port is already allocated` | Change the port in `.env`, then `start` |
| Backend `unhealthy` | `logs`, then the full guide's troubleshooting chapter |
| `password authentication failed` | `.env` was recreated; restore the old `POSTGRES_PASSWORD` |
| Browser `blocked by CORS policy` | Add your frontend's origin to `CAPSULE_CORS_ALLOWED_ORIGINS`, then `restart` |
| New version announced but nothing changed | `update`, then `version` |
| `scripts is disabled on this system` | Run it as `powershell -ExecutionPolicy Bypass -File .\capsuleai.ps1 …` |

Sign out when you no longer need access: `docker logout ghcr.io`, and delete the token on GitHub.
