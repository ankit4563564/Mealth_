from functools import lru_cache
from pathlib import Path

from pydantic_settings import BaseSettings, SettingsConfigDict

_REPO_ROOT_ENV = Path(__file__).resolve().parents[3] / ".env"


class Settings(BaseSettings):
    """Central application configuration loaded from environment variables."""

    model_config = SettingsConfigDict(
        env_file=str(_REPO_ROOT_ENV) if _REPO_ROOT_ENV.exists() else ".env",
        env_file_encoding="utf-8",
        extra="ignore",
    )

    app_env: str = "development"
    app_name: str = "Mealth"
    log_level: str = "INFO"

    database_url: str = "postgresql+asyncpg://mealth:change_me_local_dev@127.0.0.1:5432/mealth"
    db_pool_size: int = 5
    db_max_overflow: int = 5

    redis_url: str = "redis://127.0.0.1:6379/0"
    local_storage_root: str = "C:/MealthData/storage"


@lru_cache
def get_settings() -> Settings:
    return Settings()
