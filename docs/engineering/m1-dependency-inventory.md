# Mealth — M1 Dependency Inventory

**Date:** 2026-12-30  

## Backend (`backend/pyproject.toml`)
- `fastapi>=0.115.0,<1.0.0` (API framework)
- `uvicorn[standard]>=0.32.0,<1.0.0` (ASGI server)
- `pydantic>=2.9.0,<3.0.0`, `pydantic-settings>=2.6.0,<3.0.0` (Validation & config)
- `sqlalchemy[asyncio]>=2.0.36,<3.0.0`, `asyncpg>=0.30.0,<1.0.0`, `alembic>=1.14.0,<2.0.0` (DB & migrations)
- `redis>=5.2.0,<6.0.0` (Redis client)
- `structlog>=24.4.0,<26.0.0` (Structured JSON logging)
- Dev: `pytest`, `pytest-asyncio`, `httpx`, `ruff`

## Android (`android/gradle/libs.versions.toml`)
- AGP `8.7.3`, Kotlin `2.0.21`, Compose BOM `2024.11.00`, Navigation Compose `2.8.4`, Lifecycle `2.8.7`, Core KTX `1.15.0`, Activity Compose `1.9.3`, JUnit `4.13.2`.
