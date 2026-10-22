# Android · PlataformaIncidencias

Aplicación Android del ciudadano, desarrollada con Kotlin y Jetpack Compose.
La base inicial utiliza la plantilla Empty Activity y muestra «Hello Android!».

## Configuración

| Elemento | Valor |
| --- | --- |
| Nombre | PlataformaIncidencias |
| Namespace | `com.plataforma.incidencias` |
| Application ID | `com.plataforma.incidencias` |
| SDK mínimo | API 24 · Android 7.0 |
| SDK de compilación | API 37 |
| SDK objetivo | API 37 |
| Versión de la app | `1.0` · código `1` |
| Gradle Wrapper | `9.6.0` |
| Android Gradle Plugin (AGP) | `9.4.1` |
| Plugin del compilador de Compose | `2.2.10` |
| Compose BOM | `2026.02.01` |
| Compatibilidad del código Java | Java 11 |

Las versiones de plugins y bibliotecas se declaran en
`gradle/libs.versions.toml`. El valor `kotlin = "2.2.10"` de ese catálogo
se utiliza para el plugin `org.jetbrains.kotlin.plugin.compose`.

## Requisitos y apertura

- Android Studio con soporte para las versiones de construcción del proyecto.
- Android SDK Platform 37 instalado.
- Un JDK compatible con la configuración de Gradle. El criterio del daemon
  registrado en `gradle/gradle-daemon-jvm.properties` solicita Java 25.
- Un emulador o dispositivo con Android API 24 o superior para ejecutar la app.

En Android Studio, abrir la carpeta `android/` del repositorio y dejar que
termine la sincronización de Gradle. La ruta local del SDK puede configurarse
mediante Android Studio; `local.properties` pertenece al entorno de cada persona.

En la primera compilación reportada, Warp inició Gradle con Oracle JDK
`26.0.1`. La salida indicaba el criterio Java 25 para el daemon; su versión
exacta en ejecución no se ha registrado. Estos valores son distintos de la
compatibilidad Java 11 del código de la app.

## Compilar una versión debug

Desde la raíz del repositorio, en macOS o Linux:

```bash
cd android
./gradlew :app:assembleDebug
```

El resultado esperado es `BUILD SUCCESSFUL`. El APK debug se genera en
`app/build/outputs/apk/debug/`, dentro de esta carpeta Android.
En Windows, utilizar `gradlew.bat :app:assembleDebug` desde `android/`.

## Ejecutar desde Android Studio

1. Con la carpeta `android/` abierta y sincronizada, seleccionar la configuración `app`.
2. Seleccionar un emulador o dispositivo compatible.
3. Pulsar Run (▶) y esperar a que se instale y abra la aplicación.
4. Comprobar que aparece «Hello Android!».

## Pruebas unitarias y análisis estático

Desde la carpeta `android/`, ejecutar:

```bash
./gradlew :app:testDebugUnitTest :app:lintDebug --console=plain
```

Esto ejecuta las pruebas unitarias existentes del módulo y Android Lint.
El informe de Lint se genera en `app/build/reports/lint-results-debug.html`.

## Comprobaciones realizadas

- Compilación debug con el Wrapper: `BUILD SUCCESSFUL in 2m 11s`.
- Instalación y arranque reportados por Álvaro en Medium Phone API 37.0:
  aparece «Hello Android!».
- Pruebas unitarias y Android Lint: el comando conjunto anterior terminó
  con `BUILD SUCCESSFUL in 1m 30s` (33 tareas: 19 ejecutadas y 14 `UP-TO-DATE`).

Estas comprobaciones corresponden al entorno local de Álvaro. Las pruebas
instrumentadas de `androidTest` no se han ejecutado. El resultado de Lint
confirma que la tarea terminó correctamente; no implica que el informe
carezca de advertencias.

## Alcance de esta base

Esta tarea prepara el proyecto y su puesta en marcha. El login y la conexión
con el backend se abordarán en tareas posteriores.

## Archivos locales

Las carpetas `.idea/`, `.gradle/`, las salidas `build/` y el archivo
`local.properties` deben quedar fuera de Git. Las reglas se revisan antes
del commit. La carpeta `gradle/`, sin punto, y los scripts del Wrapper
forman parte del proyecto y se comparten.

El archivo `.gitattributes` de esta carpeta fija LF para `gradlew` y CRLF
para `gradlew.bat` al extraerlos de Git. Ambos se almacenan normalizados
internamente en Git.
