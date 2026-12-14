# Formulario de nueva incidencia en Android

## Objetivo

Permitir que el ciudadano escriba qué ha ocurrido y elija una categoría
para la incidencia.

## Alcance

Esta tarea añade el formulario de descripción y categoría. En el modo
demostración se puede abrir desde Inicio para probarlo. La ubicación,
la foto, la búsqueda de coincidencias y el envío se incorporarán en sus
respectivas tareas del [flujo ciudadano](citizen-prototype.md).

## Comportamiento esperado

Desde Inicio, el ciudadano pulsa **Nueva incidencia**. El formulario
se abre con la descripción vacía y el aviso «Selecciona una categoría».

La descripción admite espacios y varias líneas. El selector muestra
las categorías disponibles en `IncidentCategory`. Al elegir una, el
selector se cierra y muestra el nombre elegido. Si el ciudadano cambia
de categoría, la descripción se conserva.

La flecha de la barra superior devuelve al ciudadano a Inicio.

## Plan de trabajo

1. Conectar Inicio con Nueva incidencia y comprobar la vuelta atrás.
2. Añadir la descripción y reutilizar las categorías de `IncidentCategory`.
3. Probar en la app que cambiar de categoría conserva la descripción.

## Comprobaciones

- [x] Desde Inicio se abre Nueva incidencia en el modo demostración.
- [x] La descripción admite texto con espacios en la app.
- [x] Se puede elegir y cambiar de categoría sin perder la descripción.
- [x] La flecha vuelve a Inicio.