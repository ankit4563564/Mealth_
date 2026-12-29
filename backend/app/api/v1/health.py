from fastapi import APIRouter, Request, status
from fastapi.responses import JSONResponse

from app.core.database import check_database_health
from app.core.redis import check_redis_health

router = APIRouter(tags=["health"])


@router.get("/health/live", status_code=status.HTTP_200_OK)
async def liveness() -> dict[str, str]:
    """Liveness probe: confirms the FastAPI process is running."""
    return {"status": "alive"}


@router.get("/health/ready")
async def readiness(request: Request) -> JSONResponse:
    """Readiness probe: verifies PostgreSQL and Redis without exposing secrets."""
    db_ok = await check_database_health(request.app.state.db_engine)
    redis_ok = await check_redis_health(request.app.state.redis_client)

    all_ok = db_ok and redis_ok
    payload = {
        "status": "ready" if all_ok else "degraded",
        "dependencies": {
            "postgres": "up" if db_ok else "down",
            "redis": "up" if redis_ok else "down",
        },
    }
    return JSONResponse(
        status_code=status.HTTP_200_OK if all_ok else status.HTTP_503_SERVICE_UNAVAILABLE,
        content=payload,
    )
