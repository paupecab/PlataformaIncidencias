# Navegación y tema de la aplicación Android

## Objetivo

Convertir la base Android en una primera estructura navegable
**Acceso → Inicio → Mis incidencias → Detalle**, con pantallas mínimas, datos de ejemplo y una
apariencia común basada en la identidad provisional del prototipo del ciudadano.

## Alcance y límites

Incluye:

- Acceso de demostración sin credenciales.
- Inicio, listado de incidencias de ejemplo y detalle de cada una.
- Regreso con la flecha de la cabecera y con Atrás del sistema.
- Conservación del estado de navegación.
- Tema claro común.

Fuera de alcance: autenticación real, registro, API, persistencia, mapas, fotografías,
creación de incidencias, adhesiones, firma, justificantes, novedades, variante oscura del tema
y reproducción completa del acabado de Figma.

## Comportamiento

| Pantalla | Contenido | Flecha | Atrás del sistema |
| --- | --- | --- | --- |
| Acceso | Nombre provisional, símbolo «PI», aviso «Demostración con datos de ejemplo. No se comprueban credenciales.» y botón «Entrar en modo demostración» | No | Lo gestiona el sistema: la app deja de estar visible |
| Inicio | Aviso «Datos de ejemplo», texto breve y acción «Mis incidencias» | No | Igual que en Acceso; Acceso no vuelve a aparecer |
| Mis incidencias | Aviso «Datos de ejemplo» y tarjetas con título (máximo dos líneas), categoría y estado | Sí: vuelve a Inicio | Vuelve a Inicio |
| Detalle | Aviso «Datos de ejemplo», título completo, categoría, estado, ubicación, fecha y descripción | Sí: vuelve al listado | Vuelve al listado |

Reglas comunes:

- **Acceso se retira del historial** al entrar en la demostración. Inicio pasa a ser la raíz.
- **Pulsaciones repetidas**: una acción solo actúa si su pantalla de origen sigue en primer
  plano. Pulsar dos veces una incidencia antes de que cambie la pantalla abre un único detalle.
- **Giro del dispositivo**: se mantienen la pantalla, la incidencia seleccionada y la posición
  del listado.
- **Reanudar una tarea existente**, incluso después de que el sistema haya terminado el proceso
  en segundo plano: se muestra la última pantalla.
- **Arranque desde cero** (una tarea nueva): siempre empieza en Acceso con los datos iniciales.
- **Reabrir tras pulsar Atrás en Inicio o en Acceso**: el resultado depende del sistema, y ambos
  son válidos. En el emulador de referencia (API 37) el sistema termina la Activity, y al reabrir
  aparece Acceso.

### Datos de ejemplo

Tres incidencias ficticias en Madrid, iguales en cada arranque. Cada una tiene un identificador
estable (`INC-001`…`INC-003`), que es lo único que viaja en la navegación. El detalle vuelve a
consultar el catálogo con ese identificador, así que los datos no se duplican.

| Identificador | Título | Categoría | Estado |
| --- | --- | --- | --- |
| INC-001 | Tramo de farolas apagado en la acera impar | Alumbrado | Abierta |
| INC-002 | Baldosas levantadas junto al paso de peatones | Acera y pavimento | En gestión |
| INC-003 | Banco roto en la zona infantil | Mobiliario urbano | Resuelta |

Las categorías y los estados siguen los catálogos del prototipo del ciudadano.

## Decisiones

| ID | Decisión |
| --- | --- |
| D01 | Tras entrar, Inicio es la raíz y Acceso desaparece del historial. En Inicio y en Acceso, Atrás lo gestiona el sistema; no se exige terminar el proceso |
| D02 | «Arranque desde cero» es iniciar una tarea nueva y muestra Acceso. Reanudar una tarea existente muestra la última pantalla. No hay persistencia de negocio |
| D03 | Solo tema claro en esta iteración, también con el modo oscuro del sistema. No se usa el color dinámico del fondo de pantalla |
| D04 | Identidad provisional: azul `#1D4ED8`, camel `#E6D3B8` y marfil `#FAF6EF`; neutros tinta `#1F2328` (texto principal) y gris `#4B5563` (texto secundario y bordes); tipografía Inter. El camel se usa solo en superficies, nunca como texto ni como borde |
| D05 | Acceso de demostración sin campos de credenciales |

### Decisiones técnicas

- **Navigation 3 1.1.1**:
  - La pila de navegación es una lista de claves serializables (`Access`, `Home`, `MyIncidents`
    e `IncidentDetail(incidentId)`), guardada con `rememberNavBackStack`.
  - Se descartaron la 1.2.0 y las 1.1.2–1.1.7: dependen de NavigationEvent 1.1.x, que pide
    Compose 1.11 y subiría Compose por encima del BOM del proyecto (la 1.2.0 a la candidata
    1.11.0-rc01).
  - Se descartó Navigation Compose 2.10.2 porque también sube Compose (a 1.10.5).
- **Sin ViewModel**: todo el estado es de interfaz (pantalla, selección y desplazamiento) y se
  conserva con estado guardado. Los datos son fijos y no hay carga asíncrona.
- **Estado de cada pantalla**: se declara explícitamente el decorador de estado guardable de
  Navigation 3, que conserva, por ejemplo, la posición del listado mientras se ve un detalle.
- **Acciones de navegación**: son funciones sobre la lista de claves, con una guarda que
  comprueba la pantalla de origen. Se prueban sin emulador.
- **Tema**:
  - Esquema claro con todos los roles de color asignados, para que ningún componente use la
    paleta por defecto de Material.
  - Barras del sistema siempre con iconos oscuros, porque la app es clara también con el modo
    oscuro del sistema.
- **Inter 4.1**:
  - Tres pesos estáticos (400, 500 y 600) incluidos en la app, para que funcione sin conexión.
    Se descartó la fuente variable porque necesita API 26 y el SDK mínimo es 24.
  - Licencia SIL OFL 1.1, incluida en `android/app/src/main/assets/licenses/inter-OFL.txt`.
- **Fecha**: se guarda en ISO (`aaaa-mm-dd`) y se muestra en español, por ejemplo «20 de octubre
  de 2026». Se usa `java.text`, porque `java.time` necesita API 26 o una dependencia adicional.
- **Tamaño mínimo pulsable**: los botones y la flecha miden al menos 48 dp también de forma
  visible. En Material 3 1.4, `Button` e `IconButton` miden 40 dp y solo amplían su zona táctil.

## Dependencias añadidas

| Dependencia | Versión | Finalidad |
| --- | --- | --- |
| `androidx.navigation3:navigation3-runtime` | 1.1.1 | Claves, pila guardable y entradas |
| `androidx.navigation3:navigation3-ui` | 1.1.1 | `NavDisplay`: pantalla visible y gestión de Atrás |
| Plugin `org.jetbrains.kotlin.plugin.serialization` | 2.2.10 (el Kotlin de AGP 9.4.1) | Serializadores de las claves |
| `org.jetbrains.kotlinx:kotlinx-serialization-core` | 1.9.0 | Anotación `@Serializable` |

Versiones resueltas tras el cambio (`debugRuntimeClasspath`):

- Compose 1.10.4 y Material 3 1.4.0, sin cambios.
- Suben `lifecycle-runtime` (de 2.9.4 a 2.10.0), `savedstate` (de 1.3.2 a 1.4.0) y
  `navigationevent` (de 1.0.0 a 1.0.2).
- `kotlinx-serialization-core` pasa de 1.7.3 a 1.9.0.

No se modificaron AGP, Kotlin, el BOM, los SDK, Java ni Gradle, ni se fuerzan versiones
transitivas.

## Criterios de aceptación

- [x] CA01. Al arrancar desde cero aparece Acceso, sin campos de credenciales, con su aviso y el
  botón de demostración.
- [x] CA02. Entrar en la demostración lleva a Inicio, y Acceso no vuelve a aparecer ni con Atrás
  ni con la flecha.
- [x] CA03. Mis incidencias muestra al menos dos incidencias distinguibles por título, categoría
  y estado, con el aviso «Datos de ejemplo».
- [x] CA04. Cada incidencia abre un detalle con sus propios datos y ninguno de otra.
- [x] CA05. La flecha y Atrás llevan de Detalle al listado y del listado a Inicio.
- [x] CA06. Atrás en Acceso y en Inicio no lo consume la app: la deja el sistema.
- [x] CA07. Dos pulsaciones sobre una incidencia antes de que cambie la pantalla abren un único
  detalle.
- [x] CA08. Dos Atrás rápidos desde Detalle llegan a Inicio sin error.
- [x] CA09. Al volver de Detalle, el listado conserva su posición de desplazamiento.
- [x] CA10. La recreación de la Activity y el giro real conservan la pantalla y la incidencia
  seleccionada.
- [x] CA11. Tras la muerte del proceso en segundo plano, reabrir la tarea muestra el mismo
  detalle.
- [x] CA12. Los pares de color de texto y borde cumplen 4,5:1 (texto) y 3:1 (bordes), y el camel
  no se usa como texto ni como borde.
- [x] CA13. La flecha, los botones y las tarjetas miden al menos 48 × 48 dp.
- [ ] CA14. Las cuatro pantallas usan la paleta, la tipografía y el estilo comunes, también con
  el modo oscuro del sistema y con otro fondo de pantalla. Pendiente de confirmación visual.
- [ ] CA15. Con la letra al máximo no hay solapamientos y todo se puede leer, desplazándose si
  hace falta. Pendiente de confirmación visual.
- [ ] CA16. Verificación manual completa en el emulador de referencia (pasos M1–M10).

## Evidencias de validación

Entorno: macOS con Oracle JDK 26.0.1 como lanzador y criterio Java 25 para el daemon. Emulador
Medium Phone API 37.0 (arm64, 1080 × 2400, 420 dpi). Fecha: 27-10-2026.

**Compatibilidad**:

- `./gradlew buildEnvironment`: AGP 9.4.1 incorpora `kotlin-gradle-plugin` 2.2.10.
- `kotlinCompilerClasspath`: `kotlin-compiler-embeddable` 2.2.10.
- Plugins del compilador: Compose y serialización, ambos en 2.2.10.
- Con Navigation 3 1.1.1, Compose se resuelve a 1.10.4 en las configuraciones de compilación,
  ejecución, pruebas unitarias e instrumentadas, sin ninguna versión rc, alfa o beta.

**Compilación, pruebas unitarias y Lint**:
`./gradlew clean :app:assembleDebug :app:testDebugUnitTest :app:lintDebug`: `BUILD SUCCESSFUL`.

| Prueba unitaria | Pruebas | Cubre |
| --- | --- | --- |
| `SampleIncidentsTest` | 6 | Catálogo: tamaño, identificadores y títulos únicos, búsqueda, fechas ISO |
| `BackStackActionsTest` | 8 | Entrada con Acceso retirado, recorrido, pulsaciones repetidas, Atrás, Atrás en la raíz, flecha |
| `AppDestinationsTest` | 2 | Serializadores de las claves; la de detalle solo guarda `incidentId` |
| `ContrastTest` | 3 | Contraste WCAG de los roles usados; camel fuera de texto y bordes |
| `ReportedOnFormatTest` | 2 | Fecha en español y entrada no válida |
| `ExampleUnitTest` | 1 | Plantilla |

Total: 22 pruebas sin fallos. Lint: 0 errores y 10 advertencias. Son 9 avisos de versiones más
recientes (esperados, porque las versiones están fijadas a propósito) y una etiqueta redundante
en el Manifest heredada de la plantilla.

**Pruebas instrumentadas**: `./gradlew :app:connectedDebugAndroidTest`, 14 pruebas sin fallos.

| Prueba | Cubre |
| --- | --- |
| `NavigationFlowTest` (8) | CA01–CA08: arranque, entrada, Atrás en Acceso y en Inicio (la Activity deja de estar en primer plano), detalle de cada incidencia, flecha y Atrás, doble pulsación y dos Atrás rápidos con 0, 16, 50, 100 y 200 ms entre ellos |
| `EntryStateTest` (1) | CA09: posición del listado al volver de Detalle, sin recreación |
| `ActivityRecreationTest` (2) | CA10: recreación de la Activity en cada pantalla y en Detalle |
| `ProcessDeathRestorationTest` (1) | CA11 (aproximación): guardado y restauración del estado con `StateRestorationTester`. No termina un proceso real |
| `TouchTargetTest` (1) | CA13 |
| `ExampleInstrumentedTest` (1) | Plantilla |

La prueba de los dos Atrás rápidos se repitió 5 veces más sin fallos, y no hubo fallos de la app
en el registro del sistema. Esto no demuestra que el fallo conocido de Navigation 3 1.1.1 sea
imposible (ver «Riesgos»), pero no se ha reproducido.

**Comprobaciones con `adb` en el emulador**:

- **Muerte real del proceso** (CA11). Abrir el detalle de INC-002, pulsar Inicio del dispositivo
  y ejecutar `am kill`:
  - El proceso termina y la tarea sigue en Recientes.
  - Al reabrir la tarea, la app arranca en frío con un proceso nuevo y muestra el detalle de
    INC-002, sin pasar por Acceso.
  - La flecha lleva después al listado y a Inicio.
- **Giro real** (CA10) en Detalle de INC-003: el proceso es el mismo, la Activity se recrea y se
  mantiene el detalle en horizontal y al volver a vertical.
- **Atrás en Inicio** (CA06): el foco pasa al launcher.
- **Capturas** de las cuatro pantallas en modo normal, con el modo oscuro del sistema y con el
  tamaño de letra al máximo (2,0). Están pendientes de revisión (CA14, CA15).

La recreación de la Activity y la muerte del proceso se han comprobado por separado; superar una
no demuestra la otra.

## Riesgos conocidos

- **Navigation 3 1.1.1**: no incluye la corrección de la 1.1.6 para una
  `IllegalArgumentException` de `SaveableStateHolder` al pulsar Atrás muy rápido con varias
  transiciones en curso. No se ha reproducido (CA08), pero depende del momento exacto. Al
  actualizar el BOM a uno con Compose 1.11 estable conviene pasar a la 1.1.7 o posterior y
  repetir las pruebas.
- **Material 3**: `TopAppBar` todavía se marca como API experimental, así que su uso requiere
  `@OptIn`.

## Pendientes

- Verificación manual de Álvaro en el emulador de referencia: arranque desde cero tras cerrar la
  app desde Recientes, Atrás en la raíz, recorrido completo, giro, muerte del proceso con
  `am kill`, capturas frente a la identidad, letra al máximo, modo oscuro y cambio de fondo de
  pantalla (CA14–CA16).
- Revisión de la identidad provisional por el equipo (nombre, símbolo, paleta y tipografía).
- Commit, PR hacia `develop` y revisión del equipo.
- Cuando se integre la rama del prototipo del ciudadano, revisar las rutas de
  `docs/specs/` que cambian con ella.

## Referencias

- [Base Android](../android-projecto-setup.md) y [README de Android](../../../android/README.md).
- [Notas de versión de Navigation 3](https://developer.android.com/jetpack/androidx/releases/navigation3).
- [Inter](https://github.com/rsms/inter/releases), versión 4.1, con licencia SIL OFL 1.1.
