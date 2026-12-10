# 🥗 NutriVida - Backend Service (Spring Boot)

Este repositorio contiene la API REST y los servicios backend desarrollados con **Spring Boot** para la plataforma de la **Clínica Nutricional NutriVida**.

---

## 📌 Checklist de Entrega / Control de Avance

- [x] Creamos un repositorio nuevo para el backend y conservamos separado el frontend.
- [x] El README identifica proyecto, caso, alcance e integrantes.
- [x] El README del backend enlaza al frontend y el del frontend enlaza al backend.
- [x] Justificamos la tecnología elegida (Spring Boot) y su ejecución en EC2 o Lambda, según corresponda.
- [ ] Definimos la base de datos y mantenemos su diagrama actualizado, sin diccionario de datos.
- [x] Los diagramas en Drive tienen enlaces directos y acceso de lectura para el docente.
- [x] Explicamos las responsabilidades del backend y de los integrantes.
- [x] Iniciamos la estructura del proyecto, la conexión a datos y los primeros endpoints; indicamos el estado real de cada avance.
- [x] Documentamos la API con OpenAPI/Swagger y explicamos cómo consultarla y probar las rutas disponibles.
- [ ] Relacionamos las operaciones de la API con las funcionalidades del frontend.
- [x] Investigamos y justificamos la protección de contraseñas sin incluir credenciales reales.
- [x] Diseñamos el flujo JWT y los permisos, y distinguimos qué controles están implementados y cuáles pendientes.
- [x] Incluimos el diagrama de secuencia propio y consideramos los casos de rechazo.
- [x] Registramos pruebas reales.
- [x] El README explica cómo ejecutar o desplegar y comprobar lo que ya está construido.
- [ ] Organizamos el trabajo para dos semanas y dejamos claros los siguientes pasos.
- [ ] Todos pueden explicar las decisiones, el código inicial y el avance del equipo.

---

## ℹ️ Identificación del Proyecto y Equipo

* **Proyecto:** NutriVida
* **Equipo:** Grupo N°3
* **Integrantes:**
  * Maximiliano Andrés Valenzuela Barrera - `max.valenzuelab@duocuc.cl`
  * Génesis Cerda - `gene.cerda@duocuc.cl`
  * Yoximar Ruiz - `yox.ruiz@duocuc.cl`
* **Caso:** Clínica Nutricional NutriVida
* **Alcance:** Proveer una API REST en **Java / Spring Boot** para la gestión persistente de contenidos, citas nutricionales, catálogo de servicios y autenticación de usuarios/pacientes, conectada a una base de datos PostgreSQL en AWS RDS y desplegada sobre infraestructura AWS (EC2 / Lambda).

---

## 🔗 Enlace al Repositorio Frontend

* **Repositorio Frontend:** [NutriVidaProyecto (React + Vite)](https://github.com/maxijrr20/NutriVidaProyecto.git)
* **Documentación ERS en Google Drive:** [Enlace a carpeta ERS en Drive](https://drive.google.com/drive/folders/1ncapMCk5xU48v4hHfm7bWwrtKheoQHpF?usp=drive_link)

---

## 🛠️ Tecnologías y Arquitectura Backend

* **Lenguaje:** Java 21
* **Framework:** Spring Boot 4.1 (Spring Web MVC, Spring Data JPA, Spring Security, Validation, driver PostgreSQL)
* **Gestor de dependencias:** Maven (wrapper `mvnw`)
* **Base de Datos:** PostgreSQL (AWS RDS - Subred Privada, Puerto 5432 aislado)
* **Servicios AWS:** EC2

* **Migraciones de base de datos:** Flyway (`src/main/resources/db/migration`)
* **Seguridad:** Spring Security + OAuth2 Resource Server (JWT HS256) + BCrypt
* **Documentación de la API:** springdoc-openapi (Swagger UI)

---

## ✅ Estado del trabajo (avance lunes 23 de noviembre)

| Operación | Ruta | Estado | Diseñado | Implementado | Probado (Swagger/Postman) |
| :--- | :--- | :--- | :---: | :---: | :---: |
| Tabla de usuarios (y roles) | Migración `V1__crear_tablas_rol_y_usuario.sql` | **Listo** | ✔ | ✔ | ✔ |
| Registro (crear usuario) | `POST /api/v1/auth/register` | **Listo** | ✔ | ✔ | ✔ |
| Inicio de sesión con JWT | `POST /api/v1/auth/login` | **Listo** | ✔ | ✔ | ✔ |
| Usuario actual | `GET /api/v1/auth/me` | **Listo** | ✔ | ✔ | ✔ |
| Listar usuarios | `GET /api/v1/usuarios` | **Listo** | ✔ | ✔ | ✔ |
| Ver un usuario | `GET /api/v1/usuarios/{id}` | **Listo** | ✔ | ✔ | ✔ |
| Modificar usuario | `PUT /api/v1/usuarios/{id}` | **Listo** | ✔ | ✔ | ✔ |
| Eliminar (desactivar) usuario | `DELETE /api/v1/usuarios/{id}` | **Listo** | ✔ | ✔ | ✔ |
| Crear usuario con rol (ADMIN) | `POST /api/v1/usuarios` | **Listo** | ✔ | ✔ | ✔ |
| Cambiar rol (ADMIN) | `PATCH /api/v1/usuarios/{id}/rol` | **Listo** | ✔ | ✔ | ✔ |
| Tablas de catálogo y citas | Migración `V2__crear_catalogo_y_citas.sql` | **Listo** | ✔ | ✔ | ✔ |
| Categorías (listar, crear, renombrar, eliminar) | `/api/v1/categorias` | **Listo** | ✔ | ✔ | ✔ |
| Catálogo de servicios (CRUD, borrado lógico) | `/api/v1/servicios` | **Listo** | ✔ | ✔ | ✔ |
| Nutricionistas (lectura) | `GET /api/v1/nutricionistas` | **Listo** | ✔ | ✔ | ✔ |
| Solicitar cita con regla de horario ocupado (409) | `POST /api/v1/citas` | **Listo** | ✔ | ✔ | ✔ |
| Listar / ver citas (el paciente solo las suyas) | `GET /api/v1/citas`, `GET /api/v1/citas/{id}` | **Listo** | ✔ | ✔ | ✔ |
| Cancelar y reprogramar cita (dueño o ADMIN) | `PATCH /api/v1/citas/{id}/cancelar`, `PATCH /api/v1/citas/{id}/reprogramar` | **Listo** | ✔ | ✔ | ✔ |
| Cambiar estado de una cita (ADMIN) | `PATCH /api/v1/citas/{id}/estado` | **Listo** | ✔ | ✔ | ✔ |
| Integración con el frontend React (registro e inicio de sesión) | `/api/v1/auth/*` | **Listo** | ✔ | ✔ | ✔ |
| Integración con el frontend React (catálogo, agendar, mis solicitudes, panel admin) | `/api/v1/servicios`, `/api/v1/categorias`, `/api/v1/nutricionistas`, `/api/v1/citas` | **Listo** | ✔ | ✔ | ✔ |
| **EFT:** vincular la cuenta del nutricionista con su profesional (ADMIN) | `PATCH /api/v1/nutricionistas/{id}/cuenta` · migración `V3__agenda_nutricionista.sql` | **Listo** | ✔ | ✔ | ✔ |
| **EFT:** agenda propia del nutricionista (solo sus citas, 403 con las de otro profesional) | `GET /api/v1/citas`, `GET /api/v1/citas/{id}` | **Listo** | ✔ | ✔ | ✔ |
| **EFT:** el nutricionista confirma o rechaza sus citas y registra la asistencia (`Atendida` / `No asistió`) | `PATCH /api/v1/citas/{id}/estado` | **Listo** | ✔ | ✔ | ✔ |
| **EFT:** recordatorio automático 24 h antes de la cita | Tarea programada + `GET /api/v1/citas/recordatorios` · migración `V4__recordatorio_cita.sql` | **Listo** | ✔ | ✔ | ✔ |
| **EFT:** reporte de atenciones por período: estados, meses, tasa de inasistencia y distribución por nutricionista (ADMIN, sin datos de pacientes) | `GET /api/v1/reportes/atenciones?desde=&hasta=` | **Listo** | ✔ | ✔ | ✔ (JUnit) |
| **EFT:** ítems críticos con disponibilidad real (bloques libres de cada nutricionista en los próximos días) | `GET /api/v1/reportes/criticos?dias=` | **Listo** | ✔ | ✔ | ✔ (JUnit) |
| **EFT:** ficha clínica del paciente (solo el paciente y su nutricionista; 403 para otras cuentas) | `GET/PUT /api/v1/pacientes/{id}/ficha` · migración `V5__fichas_mediciones_y_planes.sql` | **Listo** | ✔ | ✔ | ✔ |
| **EFT:** mediciones con IMC calculado por el servidor y variación respecto de la sesión anterior | `GET/POST /api/v1/pacientes/{id}/mediciones` | **Listo** | ✔ | ✔ | ✔ |
| **EFT:** plan alimenticio (el más reciente queda vigente) | `GET/POST /api/v1/pacientes/{id}/planes` | **Listo** | ✔ | ✔ | ✔ |

> **Listo:** se probó en Swagger o Postman y el resultado quedó guardado en la base de datos. **En avance:** la ruta y su lógica están implementadas y con commits, pero falta registrar sus pruebas.

---

## 🗂️ Organización del backend (capas)

```mermaid
flowchart LR
    R["React (NutriVidaProyecto)"] -- "HTTP + JSON<br/>Authorization: Bearer" --> C
    subgraph API["Spring Boot (EC2)"]
        F["Filtro JWT<br/>(Spring Security)"] --> C["Controladores<br/>AuthController · UsuarioController<br/>CatalogoController · CitaController"]
        C --> S["Servicios<br/>AuthService · UsuarioService · CatalogoService<br/>CitaService · RecordatorioService"]
        T["Tarea programada<br/>(recordatorios)"] --> S
        S --> D["Repositorios JPA<br/>Usuario · Rol · Categoria · Servicio<br/>Nutricionista · Cita"]
    end
    D -- "JDBC :5432" --> DB[("PostgreSQL<br/>AWS RDS")]
```

| Capa | Paquete | Qué hace |
| :--- | :--- | :--- |
| Controladores | `controller` | Reciben la solicitud HTTP, validan el cuerpo con `@Valid`, aplican `@PreAuthorize` y devuelven el estado HTTP. |
| Servicios | `service` | Reglas del negocio: correo y RUT únicos, rol asignado por el servidor, propietario o ADMIN, desactivación lógica. |
| Acceso a datos | `repository` | Consultas a PostgreSQL con Spring Data JPA. |
| Modelos y DTO | `model`, `dto` | Entidades de las tablas y datos de entrada y salida de la API (nunca se devuelve el hash). |
| Seguridad | `config/SecurityConfig`, `security` | BCrypt, emisión y verificación del JWT, CORS y respuestas 401/403. |
| Errores | `exception` | Convierte los errores en JSON con el estado correcto (400, 401, 403, 404, 409). |
| Validaciones | `validation` | `@RutValido`: formato y dígito verificador del RUT (módulo 11). |

---

## 🗃️ Modelo de datos (PostgreSQL)

Las tablas las crea Flyway con `V1__crear_tablas_rol_y_usuario.sql` y `V2__crear_catalogo_y_citas.sql`. Los servicios y nutricionistas iniciales son los mismos que usaba el frontend. Para el EFT, `V3__agenda_nutricionista.sql` vincula cada profesional con su cuenta de usuario (`nutricionista.usuario_id`, único) y `V4__recordatorio_cita.sql` agrega `cita.recordatorio_en`. `V5__fichas_mediciones_y_planes.sql` crea los datos clínicos del paciente: `ficha_clinica` (una por paciente), `medicion` (peso, talla, cintura e IMC calculado por el servidor) y `plan_alimenticio` (el vigente es el de fecha más reciente).

```mermaid
erDiagram
    ROL ||--o{ USUARIO : "tiene"
    USUARIO ||--o{ CITA : "solicita"
    USUARIO |o--o| NUTRICIONISTA : "es la cuenta de"
    CATEGORIA ||--o{ SERVICIO : "agrupa"
    SERVICIO ||--o{ CITA : "se agenda en"
    NUTRICIONISTA ||--o{ CITA : "atiende"
    USUARIO ||--o| FICHA_CLINICA : "tiene"
    USUARIO ||--o{ MEDICION : "registra su progreso en"
    USUARIO ||--o{ PLAN_ALIMENTICIO : "recibe"

    ROL { int id PK
          varchar nombre UK }
    USUARIO { int id PK
              varchar rut UK
              varchar nombre
              varchar email UK
              varchar telefono
              varchar password_hash
              int rol_id FK
              boolean activo
              timestamp creado_en }
    CATEGORIA { int id PK
                varchar nombre UK }
    SERVICIO { int id PK
               varchar codigo UK
               varchar nombre
               varchar tipo
               int categoria_id FK
               varchar duracion
               varchar modalidad
               int precio
               text descripcion
               boolean activo }
    NUTRICIONISTA { int id PK
                    varchar codigo UK
                    varchar nombre
                    varchar especialidad
                    varchar dias
                    varchar horario
                    int usuario_id FK "UK, opcional" }
    CITA { int id PK
           int paciente_id FK
           int servicio_id FK
           int nutricionista_id FK
           varchar nombre
           varchar rut
           varchar email
           varchar telefono
           date fecha
           time hora
           varchar motivo
           varchar estado
           timestamp creado_en
           timestamp recordatorio_en }
    FICHA_CLINICA { int id PK
                    int paciente_id FK "UK"
                    text antecedentes
                    varchar objetivo
                    int actualizado_por FK
                    timestamp actualizado_en }
    MEDICION { int id PK
               int paciente_id FK
               int registrado_por FK
               date fecha
               numeric peso "kg"
               numeric talla "cm"
               numeric cintura "cm, opcional"
               numeric imc "lo calcula el servidor"
               varchar notas
               timestamp creado_en }
    PLAN_ALIMENTICIO { int id PK
                       int paciente_id FK
                       int registrado_por FK
                       date fecha
                       text indicaciones
                       timestamp creado_en }
```

**Datos clínicos:** solo los ve el propio paciente y el nutricionista que lo atiende (el que tiene o tuvo una cita con él); solo ese nutricionista los registra. Cualquier otra cuenta, incluido el ADMIN, recibe `403`: son datos de salud y los reportes del panel no los usan. El IMC se calcula en el servidor como peso (kg) / talla (m)², con un decimal, y se clasifica según la OMS (Bajo peso < 18,5 · Normal < 25 · Sobrepeso < 30 · Obesidad ≥ 30).

**Regla de horario ocupado:** un índice único parcial (`cita_horario_ocupado`) impide dos citas activas del mismo nutricionista en la misma fecha y hora; el servicio lo revisa antes y responde `409`. Una cita `Cancelada` o `Rechazada` libera el horario.

**Estados de una cita:** `Pendiente` → `Confirmada` o `Rechazada` (también `Reprogramada` o `Cancelada` por el paciente). Después de la hora de la cita se registra la asistencia: `Atendida` o `No asistió`. Una cita atendida o con inasistencia ya no se cancela ni se reprograma; estos dos estados sirven para los reportes de atenciones e inasistencia.

---

## 🔌 Endpoints implementados

Todas las rutas usan el prefijo versionado `/api/v1`. El detalle (cuerpos, ejemplos y errores) está en Swagger UI.

| Método y ruta | Quién puede usarla | Entrada | Éxito | Errores | Pantalla del frontend |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `POST /api/v1/auth/register` | Público | `rut`, `nombre`, `email`, `telefono` (opcional), `password` | `201` usuario creado con rol `PACIENTE` | `400` datos inválidos · `409` correo o RUT ya registrados | `RegistroPage` |
| `POST /api/v1/auth/login` | Público | `email`, `password` | `200` `accessToken`, `tokenType: "Bearer"`, `expiresIn`, `usuario` | `400` campos vacíos · `401` "Correo o contraseña incorrectos." | `LoginPage` |
| `GET /api/v1/auth/me` | Con token | — | `200` datos del dueño del token | `401` | Navbar / sesión |
| `POST /api/v1/usuarios` | ADMIN | `rut`, `nombre`, `email`, `telefono` (opcional), `password`, `rol` | `201` usuario creado con el rol elegido | `400` · `401` · `403` · `409` correo o RUT ya registrados | `AdminUsuarios` |
| `GET /api/v1/usuarios` | ADMIN | — | `200` lista | `401` · `403` | `AdminDashboardPage` |
| `GET /api/v1/usuarios/{id}` | ADMIN o el mismo usuario | `id` | `200` | `401` · `403` cuenta ajena · `404` | Perfil / administración |
| `PUT /api/v1/usuarios/{id}` | ADMIN o el mismo usuario | `nombre`, `email`, `telefono`, `password` (opcional) | `200` | `400` · `401` · `403` · `404` · `409` correo de otra cuenta | Perfil / administración |
| `PATCH /api/v1/usuarios/{id}/rol` | ADMIN | `rol`: `ADMIN`, `NUTRICIONISTA` o `PACIENTE` | `200` usuario con el rol nuevo | `400` rol inválido · `401` · `403` · `404` · `409` el admin intenta quitarse su propio rol | `AdminUsuarios` |
| `DELETE /api/v1/usuarios/{id}` | ADMIN | `id` | `204` (desactivación lógica) | `401` · `403` · `404` · `409` el admin intenta desactivarse | `AdminDashboardPage` |
| `GET /api/v1/categorias` | Público | — | `200` categorías con `totalServicios` | — | `CategoriasPage`, `AdminCategorias` |
| `POST /api/v1/categorias` | ADMIN | `nombre` | `201` | `400` · `401` · `403` · `409` nombre repetido | `AdminCategorias` |
| `PUT /api/v1/categorias/{id}` | ADMIN | `nombre` | `200` (los servicios quedan con el nombre nuevo) | `400` · `401` · `403` · `404` · `409` | `AdminCategorias` |
| `DELETE /api/v1/categorias/{id}` | ADMIN | `id` | `204` | `401` · `403` · `404` · `409` tiene servicios | — |
| `GET /api/v1/servicios` | Público | `?categoria=` (opcional) | `200` servicios activos | — | `ServiciosPage`, `HomePage`, `CategoriaDetallePage` |
| `GET /api/v1/servicios/{id}` | Público | `id` | `200` | `404` | `DetalleServicioPage` |
| `POST /api/v1/servicios` | ADMIN | `nombre`, `categoria`, `precio`, `tipo`, `duracion`, `modalidad`, `descripcion` | `201` con código `SV0xx` asignado por el servidor | `400` datos inválidos o categoría inexistente · `401` · `403` | `AdminServicios` |
| `PUT /api/v1/servicios/{id}` | ADMIN | mismos campos | `200` | `400` · `401` · `403` · `404` | `AdminServicios` |
| `DELETE /api/v1/servicios/{id}` | ADMIN | `id` | `204` (borrado lógico: las citas antiguas lo conservan) | `401` · `403` · `404` | `AdminServicios` |
| `GET /api/v1/nutricionistas` | Público | — | `200` con días, jornada y `usuarioId` (cuenta vinculada o `null`) | — | `ContactoPage`, `ServiciosPage`, `AdminCriticos` |
| `PATCH /api/v1/nutricionistas/{id}/cuenta` | ADMIN | `usuarioId` (cuenta activa con rol `NUTRICIONISTA`, o `null` para desvincular) | `200` profesional con la cuenta vinculada | `400` la cuenta no es NUTRICIONISTA o está desactivada · `401` · `403` · `404` · `409` la cuenta ya es de otro profesional | Panel Admin |
| `POST /api/v1/citas` | Con token (cualquier rol) | `nombre`, `rut`, `email`, `telefono`, `servicioId`, `nutricionistaCodigo`, `fecha` (AAAA-MM-DD), `hora` (HH:MM), `motivo` | `201` en estado `Pendiente` | `400` fecha pasada, hora fuera de la jornada o fuera de bloques de 30 min · `401` · `404` servicio · `409` horario tomado | `ContactoPage` |
| `GET /api/v1/citas` | Con token | — | `200`: el PACIENTE recibe solo las suyas; el NUTRICIONISTA, su agenda (citas del profesional vinculado a su cuenta); el ADMIN, todas | `401` | `SolicitudEnCursoPage`, Agenda, `AdminSolicitudes` |
| `GET /api/v1/citas/recordatorios` | Con token | — | `200` citas por atender que ya tienen su recordatorio (24 h antes): el paciente, las suyas; el nutricionista, las de su agenda; el ADMIN, todas | `401` | Aviso de próxima cita |
| `GET /api/v1/citas/{id}` | Dueño, ADMIN o el nutricionista de esa cita | `id` | `200` | `401` · `403` cita ajena o de otra agenda · `404` | — |
| `PATCH /api/v1/citas/{id}/cancelar` | Dueño o ADMIN | — | `200` estado `Cancelada` (libera el horario) | `401` · `403` · `404` · `409` la cita ya no está vigente | `SolicitudEnCursoPage` |
| `PATCH /api/v1/citas/{id}/reprogramar` | Dueño o ADMIN | `fecha`, `hora` | `200` estado `Reprogramada` | `400` · `401` · `403` · `404` · `409` horario tomado o cita no vigente | `SolicitudEnCursoPage` |
| `PATCH /api/v1/citas/{id}/estado` | ADMIN o el nutricionista de esa cita | `estado`: `Pendiente`, `Confirmada`, `Reprogramada`, `Cancelada`, `Rechazada`, `Atendida` o `No asistió` (el nutricionista solo `Confirmada`, `Rechazada`, `Atendida` o `No asistió`) | `200` | `400` estado inválido · `401` · `403` rol, agenda o estado no permitido · `404` · `409` cita no vigente, la asistencia antes de la hora de la cita, o al reactivar el horario ya está tomado | `AdminSolicitudes`, Agenda |
| `GET /api/v1/reportes/atenciones` | ADMIN | `?desde=AAAA-MM-DD&hasta=AAAA-MM-DD` (opcionales: por defecto 30 días hacia atrás y 30 hacia adelante) | `200` total del período, conteo por estado, por mes (`AAAA-MM`) y por nutricionista, y `tasaInasistencia` = No asistió / (Atendida + No asistió) en %, `null` si no hay asistencias registradas. Sin nombres, RUT ni datos clínicos de pacientes | `400` fecha inválida, `hasta` anterior a `desde` o período de más de 366 días · `401` · `403` | Panel › Reportes |
| `GET /api/v1/reportes/criticos` | ADMIN | `?dias=14` (1 a 60, opcional) | `200` por nutricionista: bloques de 30 min ofertados según sus días y jornada desde ahora, bloques ocupados por citas activas, bloques libres, % de ocupación y `critico` (10 bloques libres o menos, u 80 % de ocupación o más) con su `motivo`; primero los críticos | `400` `dias` fuera de rango · `401` · `403` | Panel › Ítems críticos |
| `GET /api/v1/pacientes/{id}/ficha` | El paciente o su nutricionista | `id` del paciente | `200` antecedentes y objetivo (vacíos si aún no tiene ficha) | `401` · `403` otra cuenta · `404` | Ficha del paciente (Mi Agenda) |
| `PUT /api/v1/pacientes/{id}/ficha` | Su nutricionista | `antecedentes` (hasta 2000), `objetivo` (hasta 300) | `200` ficha creada o actualizada | `400` · `401` · `403` · `404` | Ficha del paciente |
| `GET /api/v1/pacientes/{id}/mediciones` | El paciente o su nutricionista | `id` del paciente | `200` historial de la más antigua a la más reciente, con IMC, clasificación y variación respecto de la sesión anterior | `401` · `403` · `404` | Ficha del paciente, Mi Progreso |
| `POST /api/v1/pacientes/{id}/mediciones` | Su nutricionista | `fecha`, `peso` (kg), `talla` (cm), `cintura` (cm, opcional), `notas` | `201` con el IMC calculado por el servidor | `400` fecha futura, valores fuera de rango o IMC no realista · `401` · `403` · `404` | Ficha del paciente |
| `GET /api/v1/pacientes/{id}/planes` | El paciente o su nutricionista | `id` del paciente | `200` del más reciente al más antiguo; el primero con `vigente: true` | `401` · `403` · `404` | Ficha del paciente, Mi Progreso |
| `POST /api/v1/pacientes/{id}/planes` | Su nutricionista | `fecha`, `indicaciones` | `201` | `400` fecha futura o indicaciones vacías · `401` · `403` · `404` | Ficha del paciente |

**Ejemplo de login (datos ficticios)**

```json
// Solicitud (cliente)
{ "email": "camila.rojas@correo.cl", "password": "Clave-segura-2026" }

// Respuesta 200 (servidor)
{
  "accessToken": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer",
  "expiresIn": 3600,
  "usuario": { "id": 2, "rut": "12345678-5", "nombre": "Camila Rojas", "email": "camila.rojas@correo.cl",
               "telefono": "+56912345678", "rol": "PACIENTE", "activo": true, "creadoEn": "2026-11-16T09:23:50" }
}
```

Campos que **genera el servidor**: `id`, `rol` (en el registro siempre `PACIENTE`), `activo`, `creadoEn`, `accessToken` y `expiresIn`. Si el cliente envía un `rol` en el registro, se ignora.

---

## 📘 Swagger UI (documentación viva)

* Local: `http://localhost:8080/swagger-ui.html`
* EC2: `http://34.224.151.181:8080/swagger-ui.html`
* Especificación OpenAPI en JSON: `/v3/api-docs`

Para probar una ruta protegida: ejecutar `POST /api/v1/auth/login`, copiar el `accessToken`, presionar **Authorize** y pegarlo (sin escribir "Bearer").

---

## 🔐 Seguridad

### Contraseñas: BCrypt

* Se guardan con **BCrypt** (`BCryptPasswordEncoder` de Spring Security) con **costo 12**. Nunca se guarda la contraseña en texto plano ni se devuelve el hash en la API.
* **Por qué BCrypt:** es un algoritmo hecho para contraseñas. Agrega una **sal aleatoria** a cada hash (dos usuarios con la misma clave tienen hashes distintos) y es **lento a propósito**: el costo 12 hace que probar millones de claves sea muy caro. Un hash rápido como SHA-256 no sirve para contraseñas. OWASP recomienda Argon2id como primera opción y acepta BCrypt con costo 10 o más cuando Argon2id no está disponible. Elegimos BCrypt porque viene incluido en Spring Security, sin dependencias extra.
* **Configuración:** costo 12 y contraseñas de 8 a 72 caracteres (BCrypt solo considera los primeros 72 bytes).
* **Fuentes:** [OWASP Password Storage Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html) · [Spring Security: Password Storage](https://docs.spring.io/spring-security/reference/features/authentication/password-storage.html)

### JWT

| Decisión | Valor |
| :--- | :--- |
| Quién emite y verifica | El mismo backend (`JwtService` emite; `SecurityConfig.jwtDecoder` verifica). |
| Algoritmo | HS256 (HMAC-SHA256). El verificador **solo acepta HS256**. |
| Clave de firma | Variable de entorno `JWT_SECRET` (mínimo 32 caracteres). No está en el repositorio ni en React. |
| Claims | `sub` (id del usuario), `rol`, `iss` = `nutrivida-backend`, `aud` = `nutrivida-frontend`, `iat`, `exp`. Sin contraseñas ni datos sensibles. |
| Vigencia | 60 minutos (`JWT_DURACION_MINUTOS`). Alcanza para agendar una cita sin exponer un token por días. |
| Qué se comprueba | Firma, algoritmo, `exp` (con 60 s de tolerancia de reloj), `iss` y `aud`. Además, en cada solicitud se comprueba que la cuenta siga activa. |
| Cierre de sesión y renovación | Primera versión sin refresh token: al vencer el token se vuelve a iniciar sesión. Cerrar sesión borra el token en el frontend; un token copiado sigue sirviendo hasta su `exp`, **salvo que la cuenta se desactive** (desde ese momento responde 401). |
| Token en el frontend | Se guarda en `localStorage` (clave `nutrivida_session`) para que la sesión sobreviva a la recarga (IE3.3.2); al recargar se revalida con `GET /api/v1/auth/me`. Riesgo: un ataque XSS podría leer el token. Se mitiga con una vigencia de 60 minutos, borrando la sesión ante un 401 y sin insertar HTML sin escapar (React escapa por defecto). |
| CORS | Solo `http://localhost:5173` y `https://maxijrr20.github.io` (`CORS_ORIGENES`). CORS no reemplaza la autorización. |

**Roles y permisos (usuarios):** el registro público siempre asigna `PACIENTE`; solo el `ADMIN` puede crear usuarios con otro rol (`POST /api/v1/usuarios`) o cambiar el rol de una cuenta (`PATCH /api/v1/usuarios/{id}/rol`). Listar y desactivar son solo para `ADMIN` (`@PreAuthorize`, 403 para otros roles). Ver y modificar una cuenta lo pueden hacer el `ADMIN` o el mismo usuario: el id se compara con el `sub` del token, así que cambiar el id en la URL responde 403. El primer administrador se crea al iniciar con `ADMIN_EMAIL` y `ADMIN_PASSWORD`.

**Roles y permisos (agenda del nutricionista):** el `ADMIN` vincula cada profesional con una cuenta activa de rol `NUTRICIONISTA` (`PATCH /api/v1/nutricionistas/{id}/cuenta`). Con esa cuenta, el nutricionista solo ve las citas de su agenda: si pide una cita de otro profesional responde `403`, y si su cuenta aún no está vinculada su lista sale vacía. En sus citas puede confirmar, rechazar y registrar la asistencia; no puede cancelar ni reprogramar (eso lo hacen el paciente dueño o el `ADMIN`). La regla queda en `CitaService`, así que cambiar el id en la URL no da acceso a citas ajenas. `CitaService.esSuNutricionista(pacienteId, usuario)` permite que otros módulos (por ejemplo, fichas clínicas) den acceso a los datos de un paciente solo a su nutricionista.

**Recordatorio automático:** `RecordatorioService` corre cada 5 minutos (`@Scheduled`) y marca `recordatorio_en` en las citas por atender que empiezan dentro de las próximas 24 horas. El frontend consulta `GET /api/v1/citas/recordatorios` y muestra el aviso al paciente y a su nutricionista. No se envían correos: el aviso aparece en la aplicación.

### Diagrama de secuencia: login y ruta protegida

```mermaid
sequenceDiagram
    participant R as React
    participant F as Filtro JWT (Spring Security)
    participant C as AuthController / UsuarioController
    participant S as AuthService / UsuarioService
    participant DB as PostgreSQL (RDS)

    R->>C: POST /api/v1/auth/login (HTTPS: email y password)
    C->>S: login(datos)
    S->>DB: SELECT usuario por email
    DB-->>S: usuario + password_hash
    alt correo no existe, clave incorrecta o cuenta desactivada
        S-->>R: 401 "Correo o contraseña incorrectos." (mensaje genérico)
    else credenciales correctas
        S->>S: BCrypt.matches() y firma JWT HS256 (sub, rol, iss, aud, exp)
        S-->>R: 200 accessToken, tokenType Bearer, expiresIn
    end

    R->>F: GET /api/v1/usuarios (Authorization: Bearer token)
    alt sin token, firma alterada, vencido o iss/aud incorrectos
        F-->>R: 401
    else token válido
        F->>C: rol del token -> ROLE_ADMIN / ROLE_PACIENTE
        alt @PreAuthorize: el rol no es ADMIN
            C-->>R: 403
        else rol permitido
            C->>S: listar()
            S->>DB: SELECT usuarios
            DB-->>S: filas
            S-->>R: 200 lista (sin password_hash)
        end
    end
```

---

## 🧪 Pruebas registradas

### Usuarios, roles y JWT (21/11/2026)

| # | Caso | Resultado esperado | Resultado obtenido |
| :--- | :--- | :--- | :--- |
| 1 | Registro con datos válidos | 201, rol `PACIENTE`, fila nueva en `usuario` con hash BCrypt |  201, rol `PACIENTE` ✔ |
| 2 | Registro con correo o RUT repetido | 409, sin usuario duplicado |  409 por correo y 409 por RUT ✔ |
| 3 | Registro con RUT inválido o contraseña corta | 400 con el error por campo |  400 con errores por campo ✔ |
| 4 | Registro enviando `"rol": "ADMIN"` | 201 con rol `PACIENTE` (el servidor ignora el rol) |  201 con rol `PACIENTE` ✔ |
| 5 | Login correcto | 200 con `accessToken`, `tokenType` y `expiresIn` |  200, `expiresIn` 3600 ✔ |
| 6 | Login con clave incorrecta o correo inexistente | 401 con el mismo mensaje genérico |  401 con el mismo mensaje en ambos casos ✔ |
| 7 | `GET /api/v1/auth/me` sin token / con token alterado | 401 |  401 sin token y 401 con token alterado ✔ |
| 8 | `GET /api/v1/usuarios` con token de PACIENTE | 403 |  403 (con token de ADMIN: 200 con la lista) ✔ |
| 9 | PACIENTE consulta `GET /api/v1/usuarios/{id}` de otra persona | 403 |  403 al ver y 403 al modificar otra cuenta; 200 al modificar la propia ✔ |
| 10 | Reiniciar el backend y volver a iniciar sesión | Los usuarios siguen en la base de datos | Tras reiniciar, el ADMIN no se vuelve a crear (ya existe) y los usuarios de prueba siguen en PostgreSQL ✔ |
| 11 | ADMIN cambia el rol de un paciente a `NUTRICIONISTA` | 200 y el rol queda guardado |  200, rol `NUTRICIONISTA` ✔ |
| 12 | PACIENTE intenta `PATCH /api/v1/usuarios/{id}/rol` | 403 |  403 ✔ |
| 13 | ADMIN intenta quitarse su propio rol | 409 |  409 ✔ |
| 14 | Frontend: registro e inicio de sesión llaman a la API (carga, éxito y error) | Mensajes visibles en pantalla | Registro exitoso, "Correo o contraseña incorrectos." con clave mala, login de PACIENTE y de ADMIN (redirige a `/admin`), sesión con token tras recargar y se borra al cerrar sesión ✔ |
| 15 | ADMIN crea un usuario `NUTRICIONISTA` (`POST /api/v1/usuarios`) | 201 con el rol elegido | 201 ✔ |
| 16 | ADMIN desactiva un usuario | 204 | 204 ✔ |
| 17 | Usuario desactivado intenta iniciar sesión | 401 | 401 ✔ |

> Pruebas 1 a 13 y 15 a 17 ejecutadas el 21/11/2026 con `pruebas/probar-api.ps1` contra PostgreSQL local (detalle en `pruebas/resultados.md`). La 10 se comprobó reiniciando el backend y la 14 desde el navegador con React (`npm run dev`).

### Catálogo y citas (23/11/2026)

Ejecutadas con `pruebas/probar-catalogo-citas.ps1` contra PostgreSQL local: **31 de 31 OK** (detalle en `pruebas/resultados-catalogo-citas.md`).

| # | Caso | Resultado esperado | Resultado obtenido |
| :--- | :--- | :--- | :--- |
| C1–C3 | `GET /api/v1/servicios`, `/api/v1/categorias` y `/api/v1/nutricionistas` sin iniciar sesión | 200 (lectura pública) | 200: 18 servicios, 4 categorías, 4 nutricionistas ✔ |
| C4–C5 | `POST /api/v1/servicios` sin token / con token de PACIENTE | 401 / 403 | 401 / 403 ✔ |
| C6–C10 | ADMIN crea, modifica y elimina un servicio; luego se pide el eliminado | 201 (código SV0xx), 200, 204, 404 | 201 `SV019`, 200, 204, 404 ✔ |
| C7 | Servicio con precio 0 | 400 | 400 ✔ |
| C11–C15 | Categoría repetida, nueva, renombrar, eliminar con servicios, eliminar vacía | 409, 201, 200, 409, 204 | 409, 201, 200, 409, 204 ✔ |
| A1 | `POST /api/v1/citas` sin token | 401 | 401 ✔ |
| A2–A3 | Paciente 1 pide una hora; paciente 2 pide la misma | 201 `Pendiente` / 409 | 201 / 409 ✔ |
| A4–A6 | Fecha pasada, hora fuera de la jornada, hora 09:15 | 400 | 400 ✔ |
| A7–A8 | Paciente 2 lista sus citas / ADMIN lista todas | sin la cita ajena / con todas | 0 citas / incluye la del paciente 1 ✔ |
| A9–A10 | Paciente 2 abre o cancela la cita del paciente 1 | 403 | 403 ✔ |
| A11–A13 | Paciente reprograma; paciente intenta cambiar el estado; ADMIN confirma | 200 `Reprogramada`, 403, 200 `Confirmada` | 200, 403, 200 ✔ |
| A14–A16 | Paciente cancela; cancela otra vez; otro paciente toma el horario liberado | 200, 409, 201 | 200, 409, 201 ✔ |
| Web | Desde React (`npm run dev`): agendar, horario tomado, reprogramar, cancelar, confirmar en el panel y crear un servicio que aparece en el catálogo público | Mensajes visibles y datos guardados | Solicitud #3 creada, 409 mostrado en pantalla, reprogramada, confirmada y cancelada; servicio `SV020` visible en `/api/v1/servicios/20` ✔ |

### EFT: agenda del nutricionista, asistencia y recordatorios (07/12/2026)

Ejecutadas contra PostgreSQL local con usuarios ficticios (un ADMIN, dos cuentas NUTRICIONISTA y un PACIENTE).

| # | Caso | Resultado esperado | Resultado obtenido |
| :--- | :--- | :--- | :--- |
| N1 | ADMIN vincula una cuenta NUTRICIONISTA a `NUT001` | 200 y `usuarioId` en `GET /api/v1/nutricionistas` | 200, `NUT001 → 2` ✔ |
| N2 | La misma cuenta a otro profesional / una cuenta PACIENTE | 409 / 400 | 409 / 400 ✔ |
| N3 | Vincular sin token / con token de PACIENTE / profesional inexistente | 401 / 403 / 404 | 401 / 403 / 404 ✔ |
| N4 | Nutricionista de `NUT001` lista sus citas; nutricionista sin vincular; ADMIN | Solo las de `NUT001` / vacía / todas | Solo la cita de `NUT001` / 0 / todas ✔ |
| N5 | Nutricionista de `NUT001` abre su cita y una de `NUT002` | 200 / 403 | 200 / 403 "Esa cita no es de tu agenda." ✔ |
| N6 | Nutricionista confirma su cita / una de otra agenda / pone `Cancelada` | 200 / 403 / 403 | 200 / 403 / 403 ✔ |
| N7 | Nutricionista marca `Atendida` una cita futura | 409 | 409 "Todavía no llega la hora de la cita" ✔ |
| N8 | Marca `No asistió` una cita que ya pasó; luego intenta confirmarla | 200 / 409 | 200 / 409 ✔ |
| N9 | ADMIN corrige a `Atendida`; el paciente intenta cancelarla | 200 / 409 | 200 / 409 ✔ |
| N10 | ADMIN marca `Atendida` una cita cancelada; estado inexistente | 409 / 400 | 409 / 400 ✔ |
| N11 | Paciente intenta cambiar el estado de su cita | 403 | 403 ✔ |
| R1 | Cita para mañana: la tarea programada genera el recordatorio | Aparece en `GET /api/v1/citas/recordatorios` | Log "Recordatorios generados para 1 cita(s)"; lo ven el paciente, su nutricionista y el ADMIN ✔ |
| R2 | Cita en 3 días, cita cancelada y nutricionista de otra agenda | Sin recordatorio / no la ve | Sin recordatorio / no aparece ✔ |
| R3 | `GET /api/v1/citas/recordatorios` sin token | 401 | 401 ✔ |

### EFT: reportes e ítems críticos (pruebas unitarias JUnit)

La lógica de los reportes está separada de la base de datos (`util/Jornada.java` y las reglas de `ReporteService`), así que se prueba con JUnit sin levantar PostgreSQL:

```bash
./mvnw test -Dtest=JornadaTest,ReporteServiceTest
```

Resultado (10/12/2026): `JornadaTest` 4 pruebas y `ReporteServiceTest` 5 pruebas, 0 fallas y 0 errores. Las dos rutas también se probaron con un ADMIN contra PostgreSQL local con datos ficticios: el reporte de noviembre y diciembre dio 8 atendidas, 3 inasistencias y una tasa de 27,3 %, y con 7 días un nutricionista quedó crítico con 9 bloques libres.

| Prueba | Qué verifica |
| :--- | :--- |
| `JornadaTest.leeDiasSeparadosPorComaConTildes` | "Martes, Jueves, Sábado" → martes, jueves y sábado |
| `JornadaTest.leeRangosDeDias` | "Lunes a Viernes" y "Martes a Viernes" como rangos |
| `JornadaTest.calculaHorasYBloquesDeTreintaMinutos` | Jornada 08:00 – 13:00 = 5 h; vista un lunes a las 10:15 ofrece 45 bloques en la semana (los que ya pasaron no cuentan) |
| `JornadaTest.sinHorarioNoOfreceBloques` | Un profesional sin horario no tiene bloques |
| `ReporteServiceTest.tasaDeInasistenciaEsNoAsistioSobreAsistenciasRegistradas` | 3 atendidas y 1 inasistencia = 25 %; 2 y 1 = 33,3 % |
| `ReporteServiceTest.sinAsistenciasRegistradasLaTasaEsNula` | Sin asistencias registradas la tasa es `null`, no 0 % |
| `ReporteServiceTest.esCriticoConPocosBloquesLibres` | 8 bloques libres → crítico |
| `ReporteServiceTest.esCriticoConOcupacionAlta` | 85 % de ocupación → crítico |
| `ReporteServiceTest.noEsCriticoConDisponibilidadHolgada` | 80 bloques libres y 20 % de ocupación → no crítico |

### EFT: ficha clínica, mediciones y plan alimenticio

Casos ejecutados en Swagger contra el backend desplegado en EC2, con usuarios ficticios: un PACIENTE con una cita en `NUT001`, la cuenta NUTRICIONISTA vinculada a `NUT001` y la vinculada a `NUT002`.

| # | Caso | Resultado esperado | Resultado obtenido |
| :--- | :--- | :--- | :--- |
| F1 | Nutricionista de `NUT001` ve la ficha de su paciente sin ficha | 200 con antecedentes y objetivo vacíos | ✅ 200, campos en `null` |
| F2 | Nutricionista de `NUT001` guarda la ficha; la vuelve a guardar | 200 / 200 (misma ficha actualizada) | ✅ 200 / 200, `actualizadoPor` "Carolina Fuentes" |
| F3 | Nutricionista de `NUT002` ve o guarda la ficha del paciente | 403 / 403 | ✅ 403 / 403 |
| F4 | El paciente ve su ficha; intenta guardarla | 200 / 403 | ✅ 200 / 403 |
| F5 | Ficha de un paciente inexistente / sin token | 404 / 401 | ✅ 404 "No existe el paciente 999." / 401 |
| M1 | Registrar medición 72,5 kg y 165 cm | 201, IMC 26,6, "Sobrepeso" | ✅ 201, IMC 26,6, "Sobrepeso" |
| M2 | Segunda medición 70,0 kg y 165 cm | 201, IMC 25,7, variación de peso −2,5 | ✅ 201, IMC 25,7, peso −2,5, IMC −0,9, cintura −2 |
| M3 | Fecha futura / peso 0 / talla 40 cm con 400 kg | 400 / 400 / 400 | ✅ 400 / 400 / 400 ("IMC 2500.0 no es realista") |
| M4 | Nutricionista de `NUT002` registra una medición | 403 | ✅ 403 |
| M5 | El paciente lista sus mediciones | 200, de la más antigua a la más reciente | ✅ 200, 01-12 y luego 08-12 |
| P1 | Registrar un plan con fecha de hoy | 201, `vigente: true` | ✅ 201, `vigente: true` |
| P2 | Registrar un plan con fecha anterior al vigente | 201, `vigente: false` | ✅ 201, `vigente: false` |
| P3 | Plan sin indicaciones / con fecha futura | 400 / 400 | ✅ 400 / 400 |
| P4 | El paciente lista sus planes | 200, el vigente primero | ✅ 200, vigente primero |

---

## ▶️ Cómo ejecutar

**Requisitos:** Java 21 y una base PostgreSQL (RDS o local). No hace falta instalar Maven: se usa `./mvnw`.

Variables de entorno (no se suben al repositorio):

| Variable | Ejemplo | Para qué |
| :--- | :--- | :--- |
| `DB_URL` | `jdbc:postgresql://<endpoint-rds>:5432/nutrivida` | Conexión a PostgreSQL |
| `DB_USER` / `DB_PASSWORD` | `postgres` / *(la del equipo)* | Credenciales de la base |
| `JWT_SECRET` | *(texto aleatorio de 32+ caracteres)* | Clave de firma del JWT |
| `ADMIN_EMAIL` / `ADMIN_PASSWORD` | `admin@nutrivida.cl` / *(la del equipo)* | Crea el primer ADMIN si no existe |
| `JWT_DURACION_MINUTOS` | `60` | Vigencia del token (opcional) |
| `CORS_ORIGENES` | `http://localhost:5173,https://maxijrr20.github.io` | Orígenes permitidos (opcional) |
| `RECORDATORIO_HORAS_ANTES` | `24` | Con cuántas horas de anticipación se genera el recordatorio (opcional) |
| `RECORDATORIO_INTERVALO_MS` | `300000` | Cada cuánto revisa la tarea programada, en milisegundos (opcional) |

```bash
# Linux / EC2
export DB_URL="jdbc:postgresql://<endpoint-rds>:5432/nutrivida"
export DB_USER="postgres"
export DB_PASSWORD="<clave>"
export JWT_SECRET="$(openssl rand -base64 48)"
export ADMIN_EMAIL="admin@nutrivida.cl"
export ADMIN_PASSWORD="<clave-admin>"
chmod +x mvnw
./mvnw spring-boot:run
```

Al iniciar, Flyway crea las tablas `rol` y `usuario` (solo la primera vez) y carga los roles. Luego se abre Swagger UI en el puerto 8080.

> La base `nutrivida` debe existir antes de iniciar: `CREATE DATABASE nutrivida;`
