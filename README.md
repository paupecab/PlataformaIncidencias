# Proyecto Intermodular del ciclo superior de Desarrollo de Aplicaciones Multiplataforma (UNIR FP)
 
Aplicación Android con API REST para que los ciudadanos comuniquen incidencias en el espacio público (alumbrado, aceras, limpieza, mobiliario urbano) y las presenten como escrito oficial con justificante de registro, en lugar de como un simple aviso. Las incidencias son públicas, otros ciudadanos pueden unirse a ellas y la administración dispone de un panel web para tramitarlas y controlar los plazos legales de respuesta. Si no hay respuesta, un asistente de IA informa al ciudadano del siguiente trámite disponible según la normativa.
 
## Equipo y roles
 
- **Paula Pérez Cabañas:** backend, arquitectura, portavoz y moderación de Git.
- **Álvaro Peña Castro:** aplicación Android, desarrollo y diseño de la app del ciudadano con Kotlin y Jetpack Compose, prototipos en Figma.
- **Adrián Parras Gurich:** diseño, desarrollo y panel web de administración (React o Angular), prototipos en Figma.
## Estructura del proyecto
 
```
.
├── backend/      # API REST con Spring Boot en Java
├── android/      # App del ciudadano con Kotlin y Jetpack Compose
├── web/          # Panel de administración con React o Angular
├── infra/        # Docker Compose, Keycloak, scripts de inicialización de BD
├── docs/         # Contrato OpenAPI, diagrama ER, actas, decisiones (ADR), borradores de la memoria
├── .github/      # Plantillas de PR e issues, CODEOWNERS
├── .gitignore
└── README.md
```
 
## Tecnologías
 
| Componente | Tecnología |
| --- | --- |
| App ciudadano | Kotlin con Jetpack Compose |
| Panel de administración | React o Angular (pendiente de decidir) |
| Backend | Java con Spring Boot, Spring Security y JWT |
| Base de datos | PostgreSQL con PostGIS |
| Mapas | OpenStreetMap |
| Notificaciones | Firebase Cloud Messaging |
| PDF | OpenPDF |
| Identificación simulada | Keycloak (SAML 2.0) como Cl@ve simulado |
| Despliegue | Docker Compose |
 
## Control de versiones: Gitflow
 
Los nombres de ramas se escriben en inglés, en minúsculas y con guiones.
 
| Rama | Uso |
| --- | --- |
| `main` | Versiones estables, coincidentes con las entregas. Solo se actualiza desde `develop` |
| `develop` | Rama de integración. Todo se une aquí mediante Pull Request |
| `feature/<module>-<description>` | Nueva funcionalidad. Por ejemplo, `feature/backend-jwt-auth`, `feature/android-incident-feed` |
| `fix/<module>-<description>` | Corrección de errores sobre `develop`. Por ejemplo, `fix/web-login-redirect` |
| `hotfix/<description>` | Urgencias sobre `main`, de uso excepcional |
| `docs/<description>` | Documentación y memoria. Por ejemplo, `docs/openapi-contract` |
 
Módulos: `backend`, `android`, `web`, `infra`, `docs`.

### Reglas
 
- No se hace push directo a `main` ni a `develop`: solo mediante Pull Request.
- Cada PR necesita al menos 1 aprobación del moderador.
- Se usa squash merge hacia `develop` y se borra la rama tras fusionar.
- Mientras tu rama esté abierta, actualízala de vez en cuando con `develop`. Así evitas que, al terminar, haya muchos conflictos acumulados.
- Cada entrega desde main se marca con un tag con las fases: `v0.1`, `v0.2`, `v1.0`.
- Los cambios en el contrato OpenAPI los revisan los tres integrantes.

## Formato de commits: Conventional Commits
 
Formato: `<type>(<module>): <description>`, en inglés, en modo imperativo y sin punto final.
 
| Tipo | Cuándo usarlo |
| --- | --- |
| `feat` | Nueva funcionalidad |
| `fix` | Corrección de un error |
| `docs` | Documentación |
| `test` | Añadir o modificar pruebas |
| `chore` | Tareas de mantenimiento, configuración, dependencias |
 
Móddulos: `backend`, `android`, `web`, `infra`, `docs`.
 
Ejemplos:
 
```
feat(backend): add nearby incidents endpoint with PostGIS
fix(android): prevent crash when location permission is denied
docs: update OpenAPI contract to v0.2
chore(infra): add Keycloak service to docker compose
```
 
## Flujo de trabajo diario
 
```bash
# 1. Actualizar develop
git checkout develop
git pull
 
# 2. Crear la rama de trabajo
git checkout -b mi-rama
 
# 3. Subir la rama
git push -u origin mi-rama
 
# 4. Trabajar y hacer commits pequeños y push frecuentes
git add <files>
git commit -m "feat(android): add incident form screen"
git push
```
 
Así la rama remota contiene el trabajo y se puede utilizar de salvaguarda.
 
### 5. Mantener la rama al día con develop: MUY IMPORTANTE
 
```bash
git checkout develop
git pull origin develop
git checkout mi-rama
git merge develop       # mergeamos lo que hay en develop del remoto con nuestra rama local y resolvemos conflictos
```
 
**Solución de conflictos, si los hay:** debe predominar `develop`, es decir, asegurarse de no borrar los cambios que trae `develop`, sino adaptar nuestro código a lo que nos traemos de `develop`. Una vez resueltos los conflictos, hacemos push a nuestra rama remota para guardar, aunque probablemente se haga de forma automática.
 
A medida que vayamos resolviendo conflictos en cada fichero, vamos añadiéndolos al staging area:
 
```bash
git add <file_with_solved_conflict>
```
 
Después se committean y se hace push:
 
```bash
git commit -m "merge: develop into mi-rama"
git push
```
 
## Qué hacer al terminar la funcionalidad
 
### 1. Resolver los posibles conflictos en `mi-rama`
 
```bash
git checkout develop                # cambiar a develop
git pull origin develop             # traer lo nuevo a mi repo local
git checkout mi-rama                # cambiar a mi-rama, donde está mi trabajo
git merge develop                   # traer develop a mi rama y resolver conflictos
```
 
Comprobaciones antes:
 
- [ ] El proyecto compila y arranca.
- [ ] No hay credenciales, `.env` ni archivos de IDE entre los cambios (haciendo `git status` se ve).
- [ ] Si tocaste la API, actualizaste el documento `docs/openapi.yaml`.
```bash
git add <file_with_resolved-conflicts>
git commit -m "<merge>"
git push                            # aquí subimos el merge a mi-rama remota
```
 
### 2. Abrir el PR
 
- **Base:** `develop`. **Compare:** `mi-rama`.
- **Título** en formato Conventional Commits, porque será el mensaje del commit final: `feat(android): add login screen`.
- **Descripción** breve: qué hace, cómo probarlo y, si resuelve una issue, añadir `Closes #<numero-de-issue>`.
- **Reviewer:** otra persona del equipo. Si el PR toca `docs/openapi.yaml`, las otras dos.
- El reviewer ee los cambios en la pestaña *Files changed* y comenta lo que no entienda.
- Si hay algo que corregir, usa *Request changes*; quien desarrolla lo arregla en la misma rama con commit y push, y el PR se actualiza solo.
- Si está bien, *Approve*.
### 3. Tras la aprobación, se hace merge y se borra la rama
 
```bash
gh pr merge --squash --delete-branch
```
 
Esto hace que `mi-rama` remota se borre. Para limpiar el repo local:
 
```bash
git checkout develop
git pull origin develop
git branch -D mi-rama
git fetch --prune
```
 
Cada persona actualiza su `develop` local antes de empezar la siguiente tarea y crea la siguiente rama desde `develop`.
 
## Merge de `develop` a `main`
 
### 1. PR
 
- **Base:** `main`. **Compare:** `develop`.
- **Título:** `release: delivery 1` (o el nombre que acordemos).
- **Descripción:** resumen de lo incluido en la entrega.
- Una aprobación de otra persona del equipo.
### 2. Merge
 
- **Método de fusión:** *Create a merge commit*.
- **No borrar `develop`:** NO USAR "delete branch" NI `--delete-branch`.
```bash
gh pr merge --merge
```
 
### 3. Tag
 
Después se añade el tag:
 
```bash
git checkout main
git pull origin main
git tag v0.1
git push origin v0.1
```
 
## Buenas prácticas
 
- Una rama, una tarea; PRs pequeños y fáciles de revisar.
- Todas las personas del equipo hacen commits con su propia identidad (`user.name` y `user.email` configurados).
- Nunca se suben credenciales, claves ni archivos `.env`.
- Se hace pull de `develop` antes de empezar a trabajar y push a la rama remota propia al terminar la jornada.
## Gestión de tareas
 
- Tablero Kanban en Notion: `Backlog → In progress → In review → Done`.
- Un milestone por fase del plan (Fase 1 a Fase 7).
- Etiquetas de issue: `backend`, `android`, `web`, `docs`, `bug`.
**Definition of Done:** compila, tiene pruebas mínimas, documenta los cambios de API si los hay, ha pasado revisión y está fusionado en `develop`.
 
## Calendario de entregas
 
| Hito | Fecha |
| --- | --- |
| 1ª entrega | 9 nov 2026 |
| 2ª entrega | 14 dic 2026 |
| 3ª entrega | 8 feb 2027 |
| Depósito | semana del 1 mar 2027 |
| Defensas | semana del 19 abr 2027 |
 
## Puesta en marcha
 
> Se completará cuando exista el primer `docker-compose.yml`.
 
El archivo `.env` real **nunca** se sube al repositorio.