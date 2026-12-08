# FinanzaSegura Android (v2.0 - Optimización y Seguridad)

Prototipo funcional y arquitectura de referencia para la optimización de rendimiento, eficiencia energética, seguridad avanzada y accesibilidad en aplicaciones móviles financieras desarrolladas en Android (Kotlin).

## 📋 Arquitectura y Tecnologías Aplicadas

* **Arquitectura:** MVVM (Model-View-ViewModel) + Patrón Repository con flujos reactivos (`StateFlow` y `Kotlin Coroutines`).
* **Optimización y Profiling:**
  * Desacoplamiento de operaciones I/O hacia `Dispatchers.IO` para eliminar bloqueos en el hilo principal (UI Thread) y reducir fotogramas congelados (*Jank*).
  * Ejecución diferida con restricciones de batería mediante `WorkManager`.
  * Eliminación de fugas de memoria (*Memory Leaks*) auditadas con **LeakCanary** y **Android Studio Profiler**.
* **Seguridad Móvil (OWASP MASVS):**
  * Cifrado en reposo **AES-256** mediante `SQLCipher` y gestión de claves respaldada por hardware en **Android Keystore**.
  * Autenticación biométrica fuerte (`BIOMETRIC_STRONG`) con `BiometricPrompt`.
  * Protección en tránsito mediante *Certificate Pinning* en `OkHttp`.
* **Accesibilidad y Analítica:**
  * Etiquetado semántico para TalkBack y áreas táctiles mínimas de `48dp × 48dp` (WCAG 2.2).
  * Experimentación A/B y telemetría anonimizada mediante `Firebase Remote Config` y `Firebase Analytics`.

## 📂 Estructura del Proyecto

```text
app/src/main/java/com/finanzasegura/
├── data/
│   └── repository/
│       └── TransactionRepository.kt     # Gestión segura de datos (SQLCipher + Coroutines)
├── security/
│   └── BiometricAuthManager.kt        # Autenticación biométrica fuerte (BiometricPrompt)
└── ui/
    └── dashboard/
        └── DashboardViewModel.kt      # Estado reactivo UI (MVVM + StateFlow)
