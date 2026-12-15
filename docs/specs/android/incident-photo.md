# Captura de foto en Nueva incidencia

## Objetivo
Permitir al ciudadano hacer una foto desde el formulario de Nueva
incidencia y comprobar qué imagen ha adjuntado.

## Alcance
Capturar, previsualizar y sustituir una foto. La subida al servidor
se incorporará cuando esté definido el contrato de la API.

## Comportamiento esperado
Al pulsar «Hacer foto», se abre la cámara. Si el ciudadano confirma
la captura, el formulario muestra la imagen. Si cancela, conserva
la descripción, la categoría y la foto anterior, si la había.

Para publicar una incidencia será obligatorio adjuntar una foto.

## Plan de trabajo
1. Añadir «Hacer foto» debajo del selector de categoría.
2. Abrir la cámara y recibir el resultado de la captura.
3. Mostrar la imagen y permitir sustituirla.

## Comprobaciones
- [ ] Al confirmar una captura, la foto aparece en el formulario.
- [ ] Al cancelar, se conservan los datos y la foto anterior.
- [ ] Al confirmar una segunda captura, se sustituye la primera.