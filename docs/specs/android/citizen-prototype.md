# Prototipo de la aplicación ciudadana

## Objetivo

Revisar en Figma cómo una persona comunica una incidencia en Madrid,
consulta posibles coincidencias y se adhiere a una incidencia existente.

## Alcance

El prototipo cubre acceso, registro, creación, consulta, adhesión y novedades.
Los recorridos simulan la ubicación, la identidad, la firma, la presentación
y el justificante.

## Comportamiento esperado

| Recorrido | Qué debe poder hacerse |
| --- | --- |
| Acceso y registro | Identificarse, crear una cuenta y ver los errores de acceso. |
| Creación | Elegir ubicación y categoría, revisar coincidencias y completar el formulario con una foto. |
| Consulta | Abrir el detalle desde Inicio o desde los listados. Mis incidencias distingue las creadas y las adheridas. |
| Adhesión | Revisar y presentar un escrito propio vinculado a la incidencia original. La adhesión y el justificante aparecen al confirmarse el envío. |
| Novedades | Al abrir una incidencia, su novedad se marca como consultada. El indicador sigue visible mientras haya otras pendientes. |

La ubicación se puede introducir manualmente si se deniega el permiso.
El equipo acordó que la foto fuera obligatoria. Si el resultado de un envío
es desconocido, se consulta el estado de ese mismo envío. El detalle público
protege los datos identificativos y de contacto.

## Plan de trabajo

1. Representar las pantallas y enlazar los recorridos principales.
2. Añadir estados de error, listados vacíos y presentaciones pendientes.
3. Revisar el prototipo con el equipo y registrar los acuerdos.
4. Concretar antes de implementar el encaje de Cl@ve simulada, los datos
   del alta y del escrito, el momento de publicación, los límites de los
   adjuntos y las preferencias de novedades.

## Comprobaciones

Se recorrieron en Figma el acceso, la ubicación manual, la creación,
la adhesión y las novedades. Algunas tarjetas son ejemplos visuales sin
detalle interactivo. Se detectaron diferencias entre el indicador y el
listado de novedades en un escenario y entre el título de una incidencia
y su detalle en algunos casos.

- [Prototipo navegable en Figma](https://www.figma.com/proto/7xQDhQg9Lx10FdbWCctjaS/PlataformaIncidencias-%C2%B7-Prototipo-ciudadano?node-id=13-30&starting-point-node-id=13%3A30&page-id=0%3A1&scaling=scale-down)
- [Acta de la reunión del equipo](https://app.notion.com/p/3fa87dd070178069a9aef47d1c12d4af)
- [Contrato OpenAPI](../../openapi.yaml)
