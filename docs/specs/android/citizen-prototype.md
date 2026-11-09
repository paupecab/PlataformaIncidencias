# Prototipo de la aplicación del ciudadano

## Objetivo

Validar en Figma cómo una persona identificada comunica una incidencia en Madrid, descubre posibles duplicados, presenta una adhesión formal y consulta después sus incidencias y novedades.

El entregable es un prototipo navegable de baja fidelidad con las pantallas, conexiones y estados necesarios para comprobar esos recorridos.

## Alcance

Se representan acceso, inicio, creación, consulta, adhesión formal y novedades.

Todos los datos y resultados son ficticios. Figma simula identidad, ubicación, búsqueda, firma, presentación y justificante. Esta tarea no implementa Android, API ni servicios administrativos reales.

Quedan fuera de esta iteración: verificación de residencia, filtros por distrito o barrio, vídeo, retirada formal de adhesiones, avisos generales de zona, notificaciones push y gestión de plazos.

## Comportamiento esperado

### Reglas de partida

- **Acceso identificado:** se completa el acceso y el alta necesaria antes de entrar en Inicio. Este prototipo utiliza acceso por usuario o correo y contraseña y el registro definido en el contrato actual. El encaje de Cl@ve simulado y los datos de alta completa se acordarán con Paula (P01).
- **Territorio:** el prototipo cubre Madrid municipio, sin filtros por distrito o barrio. Este alcance se confirmará con el equipo (P06). Se puede colaborar sin exigir empadronamiento por defecto. La ubicación de una incidencia no tiene que coincidir con la ubicación actual ni con la residencia del ciudadano.
- **Descubrimiento:** Inicio recomienda incidencias públicas y abiertas cercanas a un punto de referencia elegido. Excluye las propias y las adhesiones confirmadas del usuario.
- **Participación formal:** «Adherirme a la petición» inicia la revisión y presentación de un escrito propio vinculado a la incidencia. Conserva la autoría original.
- **Resultado:** una adhesión se completa tras firma y presentación confirmadas. Un envío de resultado desconocido permanece pendiente; el cliente no incrementa anticipadamente el contador.
- **Visibilidad:** «Mis incidencias» reúne creadas y adheridas confirmadas. El listado público de Madrid puede mostrar las mismas incidencias, sin duplicarlas.
- **Datos personales:** el detalle público no muestra datos de identidad ni contacto del solicitante. Los escritos y justificantes propios tienen acceso personal.
- **Novedades:** se leen por usuario y por novedad. Entrar en una lista no marca todas como consultadas. La primera iteración representa cambios de estado en incidencias propias o adheridas.

### Pantallas y estados

Las vistas pueden representarse como pantallas, variantes o ventanas superpuestas.

| ID | Vista y propósito | Acciones y destinos | Estados a representar |
| --- | --- | --- | --- |
| S00 | Arranque de la aplicación | Sin sesión simulada → S01; con sesión válida simulada → S02 | Sin sesión; con sesión activa |
| S01 | Acceso y primera alta | Identificarse, completar el perfil necesario y entrar en S02 | Correcto; cancelación o error |
| S02 | Inicio con recomendaciones | Crear → S03; consultar → S10; abrir tarjeta → S06 | Con recomendaciones; vacío; confirmación de nueva incidencia |
| S03 | Ubicación y categoría | Usar ubicación o situar marcador; confirmar → S04 | Permiso denegado con selección manual; punto fuera de Madrid |
| S04 | Posibles coincidencias | Abrir detalle → S06; continuar nueva → S05 | Con coincidencias; sin coincidencias |
| S05 | Formulario de incidencia | Completar datos; revisar → S07; volver sin perder datos del recorrido | Completo; título obligatorio sin completar |
| S06 | Detalle y seguimiento | Adherirse → S07; consultar documento propio → S09 | Ajena sin adhesión; propia; adherida; con novedad |
| S07 | Revisión del escrito y datos | Corregir o volver; continuar a firma → S08 | Escrito inicial; escrito de adhesión |
| S08 | Firma y presentación simuladas | Firmar y presentar; comprobar estado pendiente | Correcta; pendiente de confirmar; error conocido; cancelación previa |
| S09 | Resultado documental | Consultar justificante; volver a detalle o listado | Documento de ejemplo identificado como simulación |
| S10 | Ver incidencias | Mis incidencias / Incidencias de Madrid; abrir → S06; consultar gestión pendiente → S08 | Creadas / adheridas; lista / mapa público; vacío; novedades |

### Recorridos principales

1. **Acceder:** S01 → identificación simulada → primera alta o perfil existente → S02. Cancelar o fallar mantiene al usuario en S01.
2. **Crear:** S02 → S03 → S04 → S05 → S07 → S08. Tras confirmación satisfactoria vuelve a S02 con «Incidencia enviada correctamente» y acceso al detalle. La nueva incidencia aparece en S10.
3. **Encontrar una equivalente:** en S04 revisa una coincidencia en S06. Puede adherirse mediante el recorrido siguiente o volver y continuar la nueva incidencia.
4. **Adherirse:** S06 → S07 → S08 → confirmación y justificante S09. Aparece en S10 como adherida. Si el resultado es desconocido permanece localizable como gestión pendiente, diferenciada de las adhesiones completadas.
5. **Consultar y leer novedades:** S10 → S06. Consultar una novedad marca únicamente el contenido correspondiente como leído; el punto general desaparece cuando no quedan novedades pendientes.

La firma simulada del escrito inicial de creación se propone por coherencia con la finalidad formal del producto. El momento de publicación pública y su relación con el registro se validarán con Paula.

### Datos y ejemplos de diseño

- Formulario: título, descripción, categoría, ubicación confirmada y selección simulada de foto. El título es obligatorio y admite hasta 150 caracteres según el esquema revisado. Descripción, categoría y punto son obligatorios.
- La identidad se obtiene del perfil. La lista definitiva de datos del escrito se mantiene pendiente; se dibujarán datos ficticios claramente identificados.
- Categorías: Alumbrado, Acera y pavimento, Limpieza y Mobiliario urbano.
- Estados de incidencia: Abierta, En gestión, Pendiente de arreglo y Resuelta. «Presentación pendiente» pertenece al envío del escrito, no a este catálogo.
- Para la foto se representa un ejemplo seleccionado. Su obligatoriedad, formatos, cantidad y tamaño no se dan por acordados.
- Se preparan una farola con 12 adhesiones, una incidencia propia y otra adherida con novedades. Una adhesión confirmada a la farola muestra 13, con un único justificante de ejemplo.

Si una lista está vacía se ofrece crear o explorar, según el contexto. Ante un error conocido se explica el problema y se conservan los datos del recorrido. Ante un resultado desconocido se comprueba el estado antes de iniciar otra presentación.

## Criterios de aceptación

- [x] CA01. Desde S01 se llega a Inicio tras completar el acceso; cancelar o fallar no permite entrar.
- [x] CA02. Con el permiso de ubicación denegado se selecciona un punto manualmente y se continúa.
- [x] CA03. Se puede abrir una coincidencia y empezar adhesión, o continuar con una incidencia nueva; existe también el caso sin coincidencias.
- [x] CA04. Con el título vacío aparece «Introduce un título» y se conserva el resto de datos del formulario.
- [x] CA05. Tras revisar y confirmar la creación se representa el resultado correcto, el mensaje de envío y la aparición en «Creadas por mí».
- [x] CA06. Desde una incidencia ajena se revisa el escrito, se completa la firma y la presentación simuladas, y se obtiene un justificante de ejemplo.
- [x] CA07. Cancelar antes de presentar no añade una adhesión ni incrementa su contador.
- [x] CA08. Firmar con resultado de envío desconocido muestra «Presentación pendiente de confirmar», sin anunciar una adhesión completada.
- [x] CA09. «Comprobar estado» permite representar la confirmación del mismo envío: una adhesión, un justificante y cambio de 12 a 13. No se representa una segunda presentación.
- [x] CA10. «Mis incidencias» distingue creadas y adheridas. El detalle público no permite consultar documentos personales de otro ciudadano.
- [x] CA11. Con novedades en dos incidencias, entrar en el listado conserva el punto. Consultar una deja la otra pendiente; consultar ambas elimina el punto.
- [ ] CA12. Se pueden recorrer los caminos anteriores, volver y consultar al menos un estado vacío. El equipo puede abrir el enlace de Figma y quedan anotados sus comentarios.

## Decisiones pendientes

| ID | Solución provisional representada | Debe acordar el grupo | Impacto en la implementación |
| --- | --- | --- | --- |
| P01 | Acceso y alta por usuario y contraseña, con los campos del contrato. Cl@ve simulado no aparece en ninguna pantalla | Si Cl@ve simulado sustituye al registro por contraseña, convive con él o se reserva a una fase posterior, y qué datos exige el alta completa | Pantallas de acceso y alta, almacenamiento de la sesión y orden de las fases de autenticación |
| P02 | Solicitud inicial y escrito de adhesión con destinatario y datos de ejemplo, firma simulada y justificante con número, fecha y huella, todo identificado como simulación | Procedimiento aplicable, datos identificativos exigibles, destinatario real, forma de la firma y contenido del justificante, así como el momento de publicación de la incidencia y su relación con la presentación del escrito inicial | Generación del PDF, registro del envío y momento de publicación de la incidencia |
| P03 | Fotografía opcional, con un único adjunto de ejemplo | Si la fotografía es obligatoria, cuántos adjuntos se admiten y con qué formatos y tamaños | Validación del formulario, captura y almacenamiento de adjuntos |
| P04 | Las novedades proceden de los cambios de estado y cada una se marca como consultada al abrir su detalle | Qué eventos generan novedad y en qué momento se considera consultado cada contenido | Modelo de novedades, marcas de lectura por usuario y origen de los indicadores |
| P05 | Nombre provisional «PlataformaIncidencias», símbolo «PI» y propuesta visual en azul y camel | Validar la dirección visual (paleta, tipografía y distribución general) y acordar el nombre visible y el logo definitivos | Tema y componentes de Android, recursos gráficos y textos de la interfaz |
| P06 | Madrid municipio, sin filtros por distrito o barrio en este prototipo | Confirmar el ámbito territorial inicial y decidir si los filtros por distrito o barrio entran en la primera versión o en una posterior | Navegación y filtros por zona, consultas del mapa y delimitación territorial en la API |

Las distancias de búsqueda, la puntuación exacta del feed, los ajustes necesarios al contrato API y la recuperación técnica de envíos se concretarán antes de implementar. Para el prototipo se utilizan resultados preparados, sin atribuirlos a una búsqueda real.

El comportamiento del indicador general de novedades no figura entre las decisiones pendientes: está definido en este documento y representado en el prototipo.

La identidad y el estilo visual de P05 son propuestas para revisión. El nombre y el logo pueden seguir siendo provisionales en la entrega de este prototipo; su definición final puede abordarse en una iteración posterior.

## Evidencias de validación

[Prototipo navegable en Figma](https://www.figma.com/proto/7xQDhQg9Lx10FdbWCctjaS/PlataformaIncidencias-%C2%B7-Prototipo-ciudadano?node-id=13-30&starting-point-node-id=13%3A30&page-id=0%3A1&scaling=scale-down), página «Flujos».

Recorridos comprobados en el reproductor el 27 de octubre de 2026, con datos simulados.

**Probado**

- Arranque, acceso correcto e incorrecto, registro, conflicto de usuario o correo y cancelación del alta.
- Ubicación con y sin permiso de GPS, punto fuera de Madrid y validación del título sin perder los demás datos.
- Consulta de coincidencias y regreso a sus resultados; mapa público, estados vacíos y cambio entre «Mis incidencias» vacío e «Incidencias de Madrid» conservando el contexto.
- Creación de una incidencia hasta el justificante, la confirmación en Inicio y su aparición en «Mis incidencias», sin generar una adhesión.
- Adhesión formal y cancelación previa: se conserva la autoría original y el contador solo pasa de 12 a 13 tras confirmar la presentación.
- Presentación pendiente: comprobar el resultado permite obtener una única adhesión y su justificante.
- Novedades: ambos órdenes de consulta avanzan de dos pendientes a una y a ninguna. Reabrir una incidencia consultada no reactiva el indicador. El recorrido de novedades conserva su estado al volver a Inicio y reabrir el listado.

**Limitaciones y ajustes conocidos**

- Los recorridos utilizan escenarios preparados; reiniciarlos restablece sus datos de ejemplo.
- Algunas tarjetas son ejemplos visuales sin detalle interactivo. En los listados públicos, solo la farola permite abrirlo.
- Desde un detalle con novedad, volver lleva a «Mis incidencias» con la lectura actualizada, aunque se haya abierto desde el listado público. Al iniciar directamente el flujo de adhesión en el detalle, la flecha de regreso no tiene una pantalla anterior.
- El Inicio del recorrido de creación muestra un indicador de novedades que no coincide con su listado sin novedades pendientes.
- El título de la incidencia propia en algunos detalles no coincide con «Tramo de farolas apagado en la acera impar», utilizado en el recorrido de creación.

Estas limitaciones se registran para la revisión del prototipo y no modifican el comportamiento esperado de la aplicación.

**Revisión del equipo**

Pendiente de recoger comentarios, revisar las limitaciones indicadas y resolver las decisiones P01–P06. CA12 sigue abierto hasta completar la revisión del equipo.

## Referencias

- [Alcance del producto en Notion](https://app.notion.com/3f087dd0701780e3a433c5cbbeaa7240).
- [Tarea del prototipo](https://app.notion.com/3fa87dd0701780ce9c93dfb19a11632f).
- [Contrato OpenAPI](../../openapi.yaml).
- [Modelo de incidencias](../../datamodel/incidents.mmd).
- [Esquema SQL](../../../infra/db/init/init_schema.sql).
- [Base Android](android-projecto-setup.md).
