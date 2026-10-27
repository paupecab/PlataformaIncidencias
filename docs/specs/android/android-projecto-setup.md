# Preparación del proyecto Android

## Objetivo

Crear una base Android con Kotlin y Jetpack Compose que el equipo
pueda abrir, compilar y ejecutar.

## Criterios de aceptación

- [x] El proyecto está dentro de `android/` en el repositorio común.
- [x] Utiliza Kotlin y Jetpack Compose.
- [x] Compila una versión debug mediante el Gradle Wrapper.
- [x] Arranca en un emulador y muestra una pantalla inicial sencilla.
- [x] `android/README.md` explica los requisitos y cómo compilar y ejecutar.
- [x] Los cambios excluyen configuración local, archivos generados y secretos.

Los criterios se han contrastado con archivos, salidas y confirmaciones
aportados por Álvaro. Se revisaron el listado preparado, las exclusiones,
la documentación y el contenido relevante de arranque y configuración.
En los textos revisados no se identificaron credenciales. Las comprobaciones
locales de esta base están completadas; el commit, la PR y la revisión e
integración por el equipo siguen pendientes.

## Límites de esta tarea

El login y la conexión con el backend se abordarán en tareas posteriores.

## Configuración inicial registrada

| Elemento | Valor |
| --- | --- |
| Plantilla | Empty Activity |
| Nombre | `PlataformaIncidencias` |
| Namespace y application ID | `com.plataforma.incidencias` |
| Interfaz | Kotlin y Jetpack Compose |
| Configuración de Gradle | Kotlin DSL |
| SDK mínimo | API 24 · Android 7.0 |
| SDK de compilación | API 37 |
| SDK objetivo | API 37 |
| Gradle Wrapper | `9.6.0` |
| Android Gradle Plugin | `9.4.1` |
| Plugin del compilador de Compose | `2.2.10` |
| Compose BOM | `2026.02.01` |
| Criterio Java del daemon de Gradle | Java 25 |
| Compatibilidad del código Java de la app | Java 11 |

Los valores del módulo se contrastaron con `android/app/build.gradle.kts`
y los plugins y dependencias con `android/gradle/libs.versions.toml`,
según el contenido aportado por Álvaro.

Java 25 es el criterio de la configuración actual para ejecutar el daemon;
no se ha establecido como requisito común para el backend. Cualquier cambio
de este criterio debe comprobar su compatibilidad con Gradle y AGP y volver
a validar la compilación.

La guía de puesta en marcha y el detalle del entorno se mantienen en
[`android/README.md`](../../../android/README.md).

## Evidencias de validación

- **Compilación:** desde `android/`, `./gradlew :app:assembleDebug` terminó
  con `BUILD SUCCESSFUL in 2m 11s` y 36 tareas ejecutadas.
- **Ejecución:** Álvaro confirmó que la app se instaló y abrió en el emulador
  Medium Phone API 37.0 y mostró «Hello Android!».
- **Entorno:** `./gradlew --version` mostró Gradle 9.6.0, un lanzador Java
  26.0.1 y el criterio Java 25 para el daemon. La versión exacta del daemon
  en ejecución no se ha registrado.
- **Pruebas unitarias y Lint:** desde `android/`, el comando
  `./gradlew :app:testDebugUnitTest :app:lintDebug --console=plain` terminó
  con `BUILD SUCCESSFUL in 1m 30s`; 33 tareas: 19 ejecutadas y 14 `UP-TO-DATE`.
- **Exclusiones:** `git check-ignore -v` confirmó las reglas para
  `android/build/`, `android/app/build/` y `android/local.properties`.
- **Formato:** se definieron los finales de línea de los scripts del Wrapper
  en `android/.gitattributes` y se aplicó `git add --renormalize`.
  La última salida aportada de `git diff --cached --check` no mostró avisos.
- **Revisión del diff:** el Manifest declara `MainActivity` como actividad
  de entrada y su código muestra el saludo inicial con Compose. Se revisaron
  también `gradle.properties` y `gradle-wrapper.properties`; el Wrapper fija
  Gradle 9.6.0 e incluye un checksum de la distribución.
- **Permiso del Wrapper:** `git ls-files --stage -- android/gradlew` mostró
  el modo `100755`, que conserva el permiso de ejecución en Git.

Estas evidencias corresponden al entorno local de Álvaro. Las pruebas
instrumentadas de `androidTest` no se han ejecutado. El informe HTML de Lint
está en `android/app/build/reports/lint-results-debug.html`; no se ha revisado
su detalle ni se afirma que esté libre de advertencias.

## Pendientes para cerrar la tarea

- Incorporar esta actualización documental a los cambios preparados.
- Crear el commit, subir la rama y abrir la PR hacia `develop`, siguiendo
  el README del equipo.
- Completar la revisión e integración antes de dar la tarea por terminada.
