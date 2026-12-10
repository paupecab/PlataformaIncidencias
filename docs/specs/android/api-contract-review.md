# Revisión del contrato de la API desde Android

## Objetivo

Definir cómo la app ciudadana usará la API para crear una cuenta, iniciar sesión, recuperar la contraseña y consultar el perfil. Esta revisión nos sirve para preparar las pantallas de Android y acordar con el equipo los cambios del contrato que necesitamos para integrarlas.

## Alcance

He revisado las cinco operaciones de autenticación y perfil de [OpenAPI](../../openapi.yaml), versión `0.1.0`. En el MVP, Android admite cuentas `CITIZEN` y el panel web queda reservado al personal autorizado. El correo sigue siendo único en todo el sistema.

La recuperación ciudadana empieza en Android y se propone completar el cambio en un formulario web que se abre desde el correo. El alta de cuentas administrativas y el acceso al panel corresponden a web y backend.

## Comportamiento esperado

| Operación | Qué hará el cliente |
| --- | --- |
| **Registro** · `POST /api/v1/auth/register` | Desde **Acceso**, el ciudadano pulsa **Crear cuenta** y abre el formulario en Android. Envía nombre de usuario, correo y contraseña, con alias opcional. Si el `201` deja la cuenta lista para iniciar sesión, Android muestra «Cuenta creada» y vuelve a **Acceso** con el nombre de usuario rellenado para que el ciudadano pueda iniciar sesión. Con `400`, muestra el error de validación. Con `409`, conserva el formulario y marca **Nombre de usuario** o **Correo** si la respuesta identifica el duplicado. Si el campo falta o es desconocido, muestra un aviso general. |
| **Login** · `POST /api/v1/auth/login` | Comprueba que ambos campos estén rellenados antes de enviar. Con `200` y rol `CITIZEN`, guarda el token y abre **Inicio**. Si recibe otro rol, se queda en **Acceso** y descarta el token. Con `400`, muestra el error de validación. Con `401`, muestra «Usuario, correo o contraseña incorrectos». |
| **Perfil y reapertura** · `GET /api/v1/users/me` | Si hay un token guardado, Android lo envía como Bearer. Con `200` y perfil ciudadano, abre **Inicio**. Con `401` o un rol distinto, descarta la sesión y vuelve a **Acceso**. Si falla la conexión, conserva el token y permite reintentar. Sin token, abre **Acceso** directamente. |
| **Solicitar recuperación** · `POST /api/v1/auth/password-reset/request` | Desde **Acceso**, el ciudadano pulsa **He olvidado mi contraseña**. Android valida el correo y solicita el enlace. Con `202`, muestra «Si hay una cuenta asociada a ese correo, recibirás un enlace», exista o no la cuenta. Con `400`, muestra el error de validación. |
| **Confirmar recuperación** · `POST /api/v1/auth/password-reset/confirm` | El enlace del correo abre el formulario web, que confirma el cambio con `204`. Para el `400`, el apartado **Propuesta de recuperación en la web** detalla cómo se mostraría cada aviso. |

Para los `400`, el cliente usa `errors[].field` cuando identifica un campo del formulario. En los demás casos, muestra un aviso general. Android recorta los espacios de los extremos del usuario o correo antes de validar y enviar. Si el valor queda vacío, avisa en el formulario. La contraseña se envía tal como se escribió.

Si pulsa **Atrás** desde **Crear cuenta** o **He olvidado mi contraseña** antes de enviar, Android vuelve a **Acceso** y descarta el borrador. Al volver a abrir el formulario, empieza vacío.

Al pulsar **Cerrar sesión**, Android borra el token guardado y vuelve a **Acceso**. La pantalla **Inicio** se elimina del historial de navegación y, al reabrir la app, se muestra **Acceso**. El cierre es local y se realiza sin llamar a la API.

## Plan de trabajo

### Acceso ciudadano y administrativo

El registro público crea cuentas `CITIZEN` para Android, mientras que el panel está reservado al personal autorizado, cuyas cuentas se darían de alta por una vía controlada. Como el correo es único en todo el sistema, un empleado que quiera usar la app como ciudadano tendrá que registrarse con otro correo.

OpenAPI documenta un único login que devuelve el rol, y el panel del ZIP aún usa credenciales de demostración. Paula y Adrián deben decidir quién da de alta al personal y cómo se conecta el panel a la API. Una opción es darle un endpoint propio, como `POST /api/v1/admin/auth/login`, que reutilice la comprobación de credenciales del backend. Android comprueba el rol para decidir si abre **Inicio**, y el backend aplica los permisos en cada operación protegida.

**Cuenta lista tras el alta.** Para el flujo de Android partimos de que, después del `201`, el ciudadano puede iniciar sesión con su usuario y contraseña. Paula debe confirmar si el MVP funciona así o si hay un paso previo de verificación del correo o de identificación. OpenAPI todavía carece de una operación de verificación y el [prototipo ciudadano](citizen-prototype.md) deja pendiente cómo encaja Cl@ve simulada. Si hace falta un paso previo, habrá que definir qué muestra Android al terminar el registro.

### Propuesta de recuperación en la web

Paula y Adrián deben decidir si el formulario se aloja en una ruta pública del frontend o si Spring Boot sirve la página. En ambos casos, el enlace del correo abre el mismo recorrido desde el móvil o el ordenador. Al guardar, la página envía el token del enlace y la contraseña nueva a `POST /api/v1/auth/password-reset/confirm`. Si recibe un `204`, confirma el cambio e indica al usuario que vuelva a **Acceso** en Android.

Si la confirmación devuelve `400`, la página necesita distinguir qué debe hacer el usuario. El contrato permite que la respuesta incluya `errors[].field` y la propuesta para Paula es que lo devuelva en estos dos casos:

| Campo en la respuesta | Qué hará el formulario web |
| --- | --- |
| `newPassword` | Coloca el aviso debajo de **Nueva contraseña** para que el usuario pueda corregirla. |
| `token` | Muestra «Este enlace ya no es válido» y ofrece **Solicitar otro enlace** si ha caducado, es inválido o ya se ha usado. |

Quien implemente la página se encargará de mostrar esos avisos y de que el botón **Solicitar otro enlace** abra un formulario que pida el correo. La web reutilizará `POST /api/v1/auth/password-reset/request` y, con `202`, mostrará el mismo mensaje que Android, exista o no la cuenta. Así, quien abrió el enlace en un ordenador puede pedir otro desde ahí.

### Propuestas de cambio en la API y duración del token

- **Identificar el campo duplicado en el `409`.** Hoy Android puede mostrar como aviso general el mensaje de `detail`. Si la API devuelve también `field: email` o `field: username`, la app puede colocar el aviso debajo de **Correo** o **Nombre de usuario**. Prepararemos ambos casos con respuestas simuladas mientras Paula confirma el formato y qué campo devolverá si ambos están duplicados.
- **Documentar el límite real de la contraseña.** Si Paula confirma BCrypt, el máximo debe expresarse como 72 bytes en UTF-8. Por ejemplo, 40 letras `ñ` cumplen el máximo de 72 caracteres del YAML y ocupan 80 bytes. Los formularios aplicarán el límite confirmado y el backend devolverá `400` al superarlo en registro o recuperación.
- **Confirmar la duración del token.** Paula debe indicar cuánto durará el token de acceso en el backend, ya que los `3600` segundos de `expiresIn` son un ejemplo del YAML.

### Sugerencias y mejoras futuras

- **Ejemplo de validación en registro.** Añadir un ejemplo de `400` con `email` para que se vea cómo marcar **Correo**. El ejemplo compartido usa `title`, que corresponde a una incidencia.
- **Validaciones adicionales en el backend.** Documentar con `minLength: 1` el rechazo de cadenas vacías en login y aplicar el mismo recorte de usuario y correo que en Android. Los formularios ya pueden resolver ambos casos antes de enviar.
- **Vuelta a la app y renovación de sesión.** Valorar un botón **Volver a la app** tras el cambio de contraseña y un *refresh token* para renovar la sesión sin pedir las credenciales cada vez que caduque el token de acceso.

## Comprobaciones

La revisión de las cinco operaciones del YAML está hecha y las pruebas de integración quedan pendientes.

- **Android.** Comprobaremos la vuelta a **Acceso** tras el registro, los avisos por duplicado y el descarte del borrador al salir de un formulario con **Atrás**. También probaremos la reapertura con sesión válida, el reintento si falla la conexión y que al cerrar sesión se elimina **Inicio** del historial.
- **Web y backend.** Probaremos en móvil y ordenador el cambio de contraseña, el aviso debajo de **Nueva contraseña** y la solicitud de otro enlace cuando caduque. Comprobaremos el mensaje genérico del `202` y que cada tipo de cuenta solo pueda acceder a su espacio.

### Seguimiento del MVP

En **Decisión** anotaremos lo acordado. En **Implementación** podremos enlazar la PR y en **Comprobación** dejaremos constancia de la prueba, con respuestas simuladas o contra el backend.

| Punto | Decisión | Implementación | Comprobación |
| --- | --- | --- | --- |
| `409` de registro | `username` y `email` son la base provisional de Android. Paula debe confirmar el formato y el caso de doble duplicado. | Pendiente | Pendiente |
| Cuenta lista tras el alta | Paula debe confirmar si el `201` permite iniciar sesión directamente o si hay un paso previo. | Pendiente | Probar el primer acceso tras registrarse. |
| Duración del token de acceso | Paula debe confirmar la duración real. | Pendiente | Pendiente |
| Acceso ciudadano y administrativo | Espacios separados y correo único. Paula y Adrián deben definir el login del panel y el alta del personal. | Pendiente | Pendiente |
| Recuperación desde la web | Paula y Adrián deben decidir dónde se aloja el formulario. La propuesta incluye cambiar la contraseña y pedir otro enlace desde la misma web. | Pendiente | Probar ambos recorridos en móvil y ordenador. |
| `400` del formulario web | Paula confirma si la API identificará `newPassword` o `token`. Quien implemente la página usa ese dato para mostrar el aviso y la acción correspondiente. | Pendiente | Comprobar los dos casos. |
| Límite de la contraseña | Documentar y aplicar el límite real. Pendiente de confirmar la tecnología con Paula. | Pendiente | Pendiente |
