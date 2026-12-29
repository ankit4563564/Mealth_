# Mealth — M1 Local Setup Guide (Windows 11)

**Date:** 2026-12-30  

## 1. Infrastructure (Docker Compose)
```powershell
Copy-Item .env.example .env
docker compose -f infrastructure/docker-compose.yml up -d
docker compose -f infrastructure/docker-compose.yml ps
```
- **Stop:** `docker compose -f infrastructure/docker-compose.yml down`
- **Reset (WARNING: deletes local DB/Redis volumes):** `docker compose -f infrastructure/docker-compose.yml down -v`

## 2. Optional `.wslconfig` (8 GB RAM Host)
Create `C:\Users\<User>\.wslconfig` (not yet measured under full load):
```ini
[wsl2]
memory=2560MB
processors=2
```

## 3. Backend (Python 3.13)
Ensure `.env` has `LOCAL_STORAGE_ROOT=D:/MealthData/storage` (matching your `D:\Mealth` workspace). `backend/app/core/config.py` resolves `.env` from the repository root regardless of working directory.

```powershell
cd backend
python -m venv .venv
.\.venv\Scripts\Activate.ps1
pip install -e ".[dev]"
uvicorn app.main:app --reload
pytest -q
ruff check .
```

## 4. Android
Open `android/` in Android Studio (Ladybug+ / AGP 8.7.3, JDK 17+) or run Gradle once Android SDK (`compileSdk 35`) is installed:
```powershell
cd android
gradle testDebugUnitTest lintDebug
```
