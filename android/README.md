# Android · PlataformaIncidencias

Aplicación Android del ciudadano, desarrollada con Kotlin y Jetpack Compose.
La versión actual es una demostración navegable: Acceso → Inicio → Mis incidencias → Detalle,
con datos de ejemplo y el tema común provisional. No incluye autenticación real, conexión con
el backend ni persistencia.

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
| Kotlin (integrado en AGP) y plugins del compilador de Compose y de serialización | `2.2.10` |
| Compose BOM | `2026.02.01` (Compose 1.10.4, Material 3 1.4.0) |
| Navigation 3 (`navigation3-runtime` y `navigation3-ui`) | `1.1.1` |
| `kotlinx-serialization-core` | `1.9.0` |
| Tipografía | Inter 4.1, incluida en `app/src/main/res/font/` |
| Compatibilidad del código Java | Java 11 |

Las versiones de plugins y bibliotecas se declaran en `gradle/libs.versions.toml`. El valor
`kotlin = "2.2.10"` de ese catálogo se usa para los plugins `org.jetbrains.kotlin.plugin.compose`
y `org.jetbrains.kotlin.plugin.serialization`. Debe coincidir con el Kotlin que incorpora AGP,
que se puede consultar con `./gradlew buildEnvironment`. AGP 9 integra Kotlin, así que no se
aplica el plugin `org.jetbrains.kotlin.android`.

Navigation 3 se mantiene en la 1.1.1 a propósito. La 1.2.0 y las 1.1.2–1.1.7 dependen de
NavigationEvent 1.1.x, que pide Compose 1.11 y subiría Compose por encima del BOM del proyecto
(la 1.2.0 a la versión candidata 1.11.0-rc01). Lint avisa de que hay una versión más reciente;
es esperado. Cuando se actualice el BOM a uno con Compose 1.11 estable, conviene pasar a la
1.1.7 o posterior, porque la 1.1.6 corrige un fallo al pulsar Atrás muy rápido.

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
4. Comprobar que aparece la pantalla de Acceso con el botón «Entrar en modo demostración».

## Pruebas unitarias y análisis estático

Desde la carpeta `android/`, ejecutar:

```bash
./gradlew :app:testDebugUnitTest :app:lintDebug --console=plain
```

Esto ejecuta las pruebas unitarias del módulo (catálogo de ejemplo, acciones de navegación,
claves serializables, contraste de colores y formato de fecha) y Android Lint.
El informe de Lint se genera en `app/build/reports/lint-results-debug.html`.

## Pruebas instrumentadas

Necesitan un emulador o dispositivo conectado; el de referencia es Medium Phone API 37.0.
Desde `android/`:

```bash
./gradlew :app:connectedDebugAndroidTest
```

Cubren el recorrido completo, Atrás en cada pantalla, las pulsaciones repetidas, dos Atrás
rápidos, la recreación de la Activity, la restauración del estado guardado y el tamaño mínimo
de los elementos pulsables. El informe se genera en
`app/build/reports/androidTests/connected/debug/`.

Si Espresso falla con `RootViewWithoutFocusException`, comprobar que no haya un diálogo del
sistema abierto en el emulador (por ejemplo, «System UI isn't responding»), cerrarlo y repetir.

La restauración tras la muerte real del proceso no se puede automatizar desde la propia prueba.
Para comprobarla a mano: abrir el detalle de una incidencia, pulsar Inicio del dispositivo,
ejecutar `adb shell am kill com.plataforma.incidencias` y volver a la app desde Recientes. Debe
mostrarse el mismo detalle. `am force-stop` no sirve para esta comprobación, porque elimina la
tarea.

## Comprobaciones realizadas

**Base inicial del proyecto:**

- Compilación debug con el Wrapper: `BUILD SUCCESSFUL in 2m 11s`.
- Instalación y arranque reportados por Álvaro en Medium Phone API 37.0:
  aparecía «Hello Android!».

**Navegación y tema** (27-10-2026, emulador Medium Phone API 37.0):

- `./gradlew clean :app:assembleDebug :app:testDebugUnitTest :app:lintDebug`: `BUILD SUCCESSFUL`.
  Hay 22 pruebas unitarias sin fallos. Lint termina sin errores, con 10 advertencias:
  versiones más recientes disponibles y una etiqueta redundante en el Manifest heredada de la
  plantilla.
- `./gradlew :app:connectedDebugAndroidTest`: 14 pruebas sin fallos.
- Muerte real del proceso con `am kill`: tras reabrir desde Recientes se muestra el mismo detalle.
- La confirmación visual en el emulador (paleta, tipografía, letra al máximo y modo oscuro) queda
  pendiente de Álvaro.

El detalle se recoge en [`docs/specs/android/navigation-theme.md`](../docs/specs/android/navigation-theme.md).
El resultado de Lint confirma que la tarea terminó correctamente; no implica que el informe
carezca de advertencias.

## Licencias de terceros

La tipografía Inter se distribuye con la app bajo la SIL Open Font License 1.1
(«Copyright (c) 2016 The Inter Project Authors»). El texto completo de la licencia se incluye en
`app/src/main/assets/licenses/inter-OFL.txt` y viaja dentro del APK. Los archivos de fuente solo
se han renombrado para cumplir las reglas de `res/font`; no se han modificado.

El icono de la flecha (`ic_arrow_back.xml`) procede de Material Icons (Apache License 2.0).

## Archivos locales

Las carpetas `.idea/`, `.gradle/`, las salidas `build/` y el archivo
`local.properties` deben quedar fuera de Git. Las reglas se revisan antes
del commit. La carpeta `gradle/`, sin punto, y los scripts del Wrapper
forman parte del proyecto y se comparten.

El archivo `.gitattributes` de esta carpeta fija LF para `gradlew` y CRLF
para `gradlew.bat` al extraerlos de Git. Ambos se almacenan normalizados
internamente en Git.
