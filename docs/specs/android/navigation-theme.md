# Navegación y tema de la demo Android

## Objetivo

Permitir que el equipo pruebe el recorrido Acceso → Inicio → Mis incidencias
→ Detalle con datos de ejemplo y una apariencia común.

## Alcance

La tarea incluye las cuatro pantallas, la navegación de ida y vuelta,
los datos locales y el tema claro de Incidencias ciudadanas. El registro,
la autenticación y la conexión con la API corresponden a tareas posteriores.

## Comportamiento esperado

| Pantalla | Acción principal | Qué hace Atrás |
| --- | --- | --- |
| Acceso | Entrar en modo demostración | Android gestiona Atrás |
| Inicio | Abrir Mis incidencias | Android gestiona Atrás |
| Mis incidencias | Abrir una tarjeta | Vuelve a Inicio |
| Detalle | Consultar la incidencia elegida | Vuelve al listado |

Inicio reemplaza a Acceso al entrar en la demo. En Mis incidencias y en
Detalle, la flecha de la cabecera y Atrás del sistema llevan al mismo destino.

Navigation 3 guarda la pila de pantallas. Detalle recibe el ID de la
incidencia y recupera sus datos del catálogo. Las acciones comprueban la
pantalla de origen para evitar destinos duplicados. El listado conserva
su posición al volver de Detalle y una tarea restaurada recupera su pantalla.

La demo usa Inter y fondo pastel `#E6F4E4`. El emblema aparece en Acceso y
en Inicio. Inicio, Mis incidencias y Detalle comparten una cabecera verde
oscuro `#07583F` con título blanco. Las tarjetas del listado son blancas
con un borde suave.

## Plan de trabajo

1. Definir las rutas y las acciones de Atrás con Navigation 3.
2. Preparar un catálogo local y abrir el detalle por ID.
3. Aplicar el tema común, añadir el emblema y reutilizar la variante de
   cabecera de marca.
4. Añadir previews para revisar las pantallas y probar la navegación y
   el contraste.

Se mantiene Navigation 3 1.1.1 por compatibilidad con el Compose BOM de esta
rama. Al actualizar la dependencia conviene repetir los casos de Atrás rápido.

## Comprobaciones

La primera versión pasó 14 pruebas instrumentadas. En el emulador también se
comprobaron el giro en Detalle y la restauración de una tarea tras terminar
su proceso.

Con los cambios visuales actuales, la compilación debug, las pruebas unitarias
y Lint terminaron con `BUILD SUCCESSFUL`. Queda pendiente repetir las pruebas
instrumentadas y revisar en un dispositivo la barra de estado, la letra
grande y el aspecto con el modo oscuro del sistema.

[Comandos para compilar y probar](../../../android/README.md#comprobaciones)
