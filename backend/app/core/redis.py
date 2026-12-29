from redis.asyncio import Redis

from app.core.config import Settings


def create_redis_client(settings: Settings) -> Redis:
    return Redis.from_url(settings.redis_url, decode_responses=True)


async def check_redis_health(client: Redis) -> bool:
    """Verify Redis connectivity without exposing connection strings."""
    try:
        return bool(await client.ping())
    except Exception:
        return False
