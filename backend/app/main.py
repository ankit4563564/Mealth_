from contextlib import asynccontextmanager

import structlog
from fastapi import FastAPI

from app.api.v1.router import api_v1_router
from app.core.config import Settings, get_settings
from app.core.database import create_engine_and_sessionmaker
from app.core.exceptions import register_exception_handlers
from app.core.logging import configure_logging
from app.core.middleware import CorrelationIdMiddleware
from app.core.redis import create_redis_client

logger = structlog.get_logger(__name__)


@asynccontextmanager
async def lifespan(app: FastAPI):
    settings: Settings = app.state.settings
    db_engine, session_factory = create_engine_and_sessionmaker(settings)
    redis_client = create_redis_client(settings)

    app.state.db_engine = db_engine
    app.state.db_session_factory = session_factory
    app.state.redis_client = redis_client

    logger.info("mealth_backend_started", env=settings.app_env)
    try:
        yield
    finally:
        await redis_client.aclose()
        await db_engine.dispose()
        logger.info("mealth_backend_stopped")


def create_app(settings: Settings | None = None) -> FastAPI:
    resolved_settings = settings or get_settings()
    configure_logging(resolved_settings.log_level)

    docs_url = "/docs" if resolved_settings.app_env == "development" else None
    redoc_url = "/redoc" if resolved_settings.app_env == "development" else None

    app = FastAPI(
        title="Mealth API",
        version="0.1.0",
        docs_url=docs_url,
        redoc_url=redoc_url,
        lifespan=lifespan,
    )
    app.state.settings = resolved_settings

    app.add_middleware(CorrelationIdMiddleware)
    register_exception_handlers(app)
    app.include_router(api_v1_router)
    return app


app = create_app()
