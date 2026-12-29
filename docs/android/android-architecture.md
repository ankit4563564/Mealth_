# Mealth — Android Architecture

**Document Status:** Draft v1.0 (M0)  
**Last Updated:** 2026-12-30  

---

## 1. Tech Stack (Kotlin / Jetpack Compose)

- **UI:** Jetpack Compose + Material 3 + Navigation Compose
- **Architecture:** MVVM + Clean Architecture (Presentation → Domain → Data)
- **DI:** Hilt
- **Async:** Kotlin Coroutines & `StateFlow` / `Flow`
- **Networking:** Retrofit + OkHttp + Kotlinx Serialization (aligned with FastAPI OpenAPI)
- **Local Storage:** Room (non-sensitive metadata/cache) + **Jetpack DataStore + Google Tink (`StreamingAead`) / `AndroidKeyStore` AES-256-GCM** (tokens; **never** `EncryptedSharedPreferences`, which is deprecated in `security-crypto` 1.1.0; DataStore does not encrypt by itself). Exclude from cloud backup (`android:allowBackup="false"`). Clear all tokens/keys on logout or refresh-token revocation.
- **Background Work:** WorkManager (resumable upload/sync)
- **Images/Docs:** Coil (with authenticated OkHttp interceptor) + Android `PdfRenderer` / secure viewer

---

## 2. Android Architecture Diagram

```mermaid
flowchart TB
    UI["Compose Screens (Material 3)"] --> VM["ViewModels (StateFlow + UiState)"]
    VM --> UC["Domain UseCases"]
    UC --> Repo["Repositories"]
    Repo --> Net["Retrofit / OkHttp (Auth + Refresh Interceptor)"]
    Repo --> Room["Room DB (Offline Cache)"]
    Repo --> Keystore["Android Keystore / EncryptedPrefs"]
    WM["WorkManager"] --> Repo
```

---

## 3. Package Structure (Planned for M1)

```
android/app/src/main/java/com/mealth/app/
  core/
    network/       # Retrofit, OkHttp, AuthAuthenticator, CorrelationIdInterceptor
    security/      # Keystore, BiometricPrompt, EncryptedPrefs
    ui/            # Theme, Design System components, Error/Empty/Loading states
    database/      # Room DB, DAOs
  feature/
    auth/
    family/
    vault/
    memory/        # Ask Mealth + Citations
    medications/
    appointments/
    settings/
```
