# Pantallas de registro y login en Android

## Objetivo

Permitir que un ciudadano cree una cuenta desde la app y acceda a Inicio con
su nombre de usuario o correo y su contraseña.

## Alcance

Esta tarea incluye los formularios de Acceso y Crear cuenta, la navegación
entre ambos y los estados de envío, éxito y error. Las pantallas reutilizarán
el tema y la navegación de la PR #8 cuando se integren en `develop`.

Para la primera implementación usaremos respuestas simuladas basadas en el
contrato. La conexión con el backend, la recuperación de contraseña y la
reapertura de la sesión se trabajarán en sus respectivos flujos. La PR #9
recoge el comportamiento previsto y las decisiones pendientes de la API.

## Comportamiento esperado

### Crear cuenta

Desde Acceso, el ciudadano pulsa **Crear cuenta** e introduce su nombre de
usuario, correo y contraseña. El alias es opcional. La app quita los espacios
de los extremos del usuario y del correo, comprueba los campos obligatorios
y valida el formato del correo. La contraseña conserva los espacios que
escribió el usuario. Si pulsa **Atrás** antes de enviar, vuelve a Acceso y el
formulario se abre vacío la próxima vez.

Mientras se procesa el alta, el botón queda desactivado para evitar dos envíos.
Si Paula confirma que el `201` deja la cuenta lista para entrar, la app muestra
«Cuenta creada» y vuelve a Acceso con el nombre de usuario rellenado. El
ciudadano introduce de nuevo la contraseña. Si el alta requiere una verificación
previa, definiremos qué indicación mostrar después del registro.

Si la respuesta identifica un campo con un error de validación (`400`), la app
coloca el aviso debajo de ese campo. Para un duplicado (`409`), probaremos los
dos casos provisionales de la PR #9. Si la respuesta indica `username`, el aviso
aparece debajo de **Nombre de usuario**. Si indica `email`, aparece debajo de
**Correo**. Si el campo falta o no se reconoce, se muestra un aviso general.
En todos estos casos el ciudadano conserva el formulario y puede corregirlo.

### Acceso

El ciudadano introduce su nombre de usuario o correo y su contraseña. Si falta
algún dato, la app lo indica antes de enviar. Mientras espera la respuesta,
desactiva el botón de acceso.

Con un `200` y rol `CITIZEN`, la app abre **Inicio**. Con un `401`, permanece en
Acceso y muestra «Usuario, correo o contraseña incorrectos». Si recibe otro rol,
permanece en Acceso y muestra que esa cuenta no puede entrar en la app
ciudadana. Ante un fallo de conexión, el formulario permanece disponible para
reintentar.

## Plan de trabajo

1. Revisar Acceso y la navegación de la PR #8 una vez integrados en `develop`.
2. Completar Acceso y añadir Crear cuenta en Compose reutilizando el tema.
3. Conectar ambos formularios a respuestas simuladas y revisar los avisos.
4. Ajustar los casos provisionales según lo que se confirme en la PR #9.

## Comprobaciones

Pendientes de ejecutar con respuestas simuladas.

- Los campos obligatorios y el correo inválido muestran el aviso correspondiente.
- Atrás vuelve a Acceso y al reabrir Crear cuenta el formulario está vacío.
- El alta correcta vuelve a Acceso con el usuario rellenado y la contraseña vacía,
  según el comportamiento pendiente de confirmar.
- Cada `409` simulado marca su campo. Un `409` sin campo muestra un aviso general.
- El acceso ciudadano abre Inicio. Las credenciales incorrectas y un rol distinto
  mantienen al usuario en Acceso.
- Durante el envío se evita pulsar dos veces. Tras un fallo se puede reintentar.