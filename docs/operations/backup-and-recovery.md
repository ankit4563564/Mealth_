# Mealth — Backup and Recovery

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Backup Strategy (Production M10)

- **PostgreSQL:** Automated daily encrypted snapshots + continuous WAL archiving (Point-in-Time Recovery, RPO < 5 min, RTO < 1 hr).
- **S3 Object Storage:** Versioning enabled + cross-region replication or immutable backup lock for `vault/` prefix.
- **Restore Drills:** Mandatory quarterly restore test into an isolated staging environment, verifying Alembic schema integrity and document checksums.
