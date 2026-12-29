# Mealth — Security & Privacy Incident Response

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Response Phases

1. **Detection & Triage:** Automated alerts on cross-family access anomalies, mass downloads, or worker/storage breaches.
2. **Containment:** Revoke compromised sessions/tokens, disable affected sharing links, isolate affected worker/API keys.
3. **Investigation:** Trace via `X-Correlation-ID` and immutable `audit_logs`.
4. **Notification (DPDP-Aligned):** Notify the Data Protection Board of India (DPBI) and affected Data Principals per statutory timelines once DPDP breach-notification rules are in force.
5. **Post-Mortem:** Root-cause analysis and regression test added to CI.
