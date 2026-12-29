# Mealth — Mobile Security (OWASP MASVS v2.1.0)

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. OWASP MASVS v2.1.0 Alignment

| Category | Mealth Android Control |
| :--- | :--- |
| **MASVS-STORAGE** | **Do NOT use `EncryptedSharedPreferences`** (deprecated in AndroidX Security Crypto 1.1.0). Store tokens in **Jetpack DataStore + Google Tink (`StreamingAead`)** or direct **`AndroidKeyStore` AES-256-GCM** `Cipher` with ciphertext in private app storage. Exclude from cloud backup (`android:allowBackup="false"`). |
| **MASVS-CRYPTO** | AES-256-GCM via `AndroidKeyStore`; no hardcoded keys or weak hashes. |
| **MASVS-AUTH** | Short-lived JWTs + rotating refresh tokens; optional `BiometricPrompt` tied to Keystore crypto object; clear tokens on logout/revocation. |
| **MASVS-NETWORK** | `network_security_config.xml` with `cleartextTrafficPermitted="false"` in release builds; TLS 1.2/1.3. |
| **MASVS-PLATFORM** | `android:exported="false"` on internal components; apply `FLAG_SECURE` **screen-by-screen** (e.g., Vault document viewer, Share link generator) rather than globally, preserving accessibility/usability on general screens. |
| **MASVS-CODE** | R8/ProGuard enabled in release; automated dependency CVE scanning in GitHub Actions. |
| **MASVS-PRIVACY** | Least-privilege runtime permissions (Camera/Storage only when uploading); zero PHI in analytics. |
