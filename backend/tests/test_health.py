from unittest.mock import AsyncMock, patch

from httpx import ASGITransport, AsyncClient

from app.main import create_app


async def test_liveness_returns_200():
    app = create_app()
    async with AsyncClient(transport=ASGITransport(app=app), base_url="http://test") as client:
        resp = await client.get("/api/v1/health/live")
    assert resp.status_code == 200
    assert resp.json() == {"status": "alive"}
    assert "X-Correlation-ID" in resp.headers


async def test_readiness_returns_503_when_dependencies_down():
    app = create_app()
    app.state.db_engine = AsyncMock()
    app.state.redis_client = AsyncMock()

    with (
        patch("app.api.v1.health.check_database_health", return_value=False),
        patch("app.api.v1.health.check_redis_health", return_value=False),
    ):
        async with AsyncClient(transport=ASGITransport(app=app), base_url="http://test") as client:
            resp = await client.get("/api/v1/health/ready")

    assert resp.status_code == 503
    assert resp.json()["status"] == "degraded"
    assert resp.json()["dependencies"] == {"postgres": "down", "redis": "down"}
