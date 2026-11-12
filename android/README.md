# Android · Incidencias ciudadanas

Aplicación Android del proyecto PlataformaIncidencias, desarrollada con Kotlin
y Jetpack Compose. La demo permite entrar, abrir Mis incidencias y consultar
el detalle de una incidencia de ejemplo.

## Puesta en marcha

1. Abre `android/` en Android Studio y sincroniza Gradle.
2. Instala Android SDK Platform 37 si el IDE lo solicita.
3. Selecciona `app` y pulsa **Run** con un dispositivo o emulador con Android
   7.0 (API 24) o posterior.
4. En Acceso, pulsa **Entrar en modo demostración**.

El proyecto fija Java 25 como criterio del daemon de Gradle. Las versiones
de las dependencias están en [`libs.versions.toml`](gradle/libs.versions.toml)
y la configuración del módulo en [`app/build.gradle.kts`](app/build.gradle.kts).

## Comprobaciones

Desde `android/`:

```bash
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug --console=plain
```

El APK debug queda en `app/build/outputs/apk/debug/` y el informe de Lint en
`app/build/reports/lint-results-debug.html`. En Windows se usa `gradlew.bat`.

Las cuatro pantallas tienen un preview de Compose. Para comprobar el recorrido
en un dispositivo o emulador, ejecuta `./gradlew :app:connectedDebugAndroidTest`.
El informe queda en `app/build/reports/androidTests/connected/debug/`.

## Documentación

- [Preparación del módulo](../docs/specs/android/android-projecto-setup.md)
- [Prototipo ciudadano en Figma](../docs/specs/android/citizen-prototype.md)
- [Navegación y tema de la demo](../docs/specs/android/navigation-theme.md)

## Archivos locales y licencias

`local.properties`, `.idea/`, `.gradle/` y las salidas `build/` son locales.
El directorio `gradle/` y los scripts del Wrapper se comparten en Git.
[`.gitattributes`](.gitattributes) fija los finales de línea de los scripts.

La tipografía Inter se distribuye bajo la
[SIL Open Font License 1.1](app/src/main/assets/licenses/inter-OFL.txt).
La flecha de navegación procede de Material Icons (Apache License 2.0).
