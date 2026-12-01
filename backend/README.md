# Backend — Purchase Management API

API REST con Spring Boot para la gestión de órdenes de compra, usuarios y autenticación JWT. Sigue una arquitectura hexagonal (puertos y adaptadores) organizada por dominios.

## Stack

- **Java 21**
- **Spring Boot 4.2.0** (Web MVC, Data JPA, Validation)
- **Spring Security** con **OAuth2 Resource Server** (JWT firmado con HMAC256)
- **Flyway** para migraciones de base de datos
- **PostgreSQL 16**
- **Gradle** (Kotlin DSL) con wrapper incluido

## Requisitos previos

- **Java 21** o superior
- **PostgreSQL 16** o **Docker** con Docker Compose para levantar la base de datos

## Configuración

### Variables de entorno

Copia el archivo de ejemplo y ajusta los valores:

```bash
cp .env.example .env
```

```env
JWT_SECRET=REPLACE_WITH_YOUR_OWN_SECRET
DB_PASSWORD=change_me
BOOTSTRAP_ADMIN_USERNAME=admin
BOOTSTRAP_ADMIN_EMAIL=admin@demo.local
BOOTSTRAP_ADMIN_PASSWORD=change_me
```

| Variable | Obligatoria | Descripción |
|----------|-------------|-------------|
| `JWT_SECRET` | Sí | Clave para firmar los tokens JWT. Usa una cadena larga y aleatoria en producción. |
| `DB_PASSWORD` | No | Contraseña de la base de datos. Por defecto `dev_password`. |
| `BOOTSTRAP_ADMIN_PASSWORD` | Para crear el admin | Contraseña del administrador inicial. Si está vacía, el arranque omite la creación. |
| `BOOTSTRAP_ADMIN_USERNAME` | No | Ver nota: en `application.yaml` el usuario admin está fijado a `admin`. |
| `BOOTSTRAP_ADMIN_EMAIL` | No | Ver nota: en `application.yaml` el correo admin está fijado a `admin@demo.local`. |

> **Nota:** `application.yaml` define el usuario y el correo del administrador directamente (`admin` / `admin@demo.local`); solo la contraseña se toma de `BOOTSTRAP_ADMIN_PASSWORD`. Las variables `BOOTSTRAP_ADMIN_USERNAME` y `BOOTSTRAP_ADMIN_EMAIL` del `.env.example` no se leen en la configuración actual.

### Configuración de la aplicación

`src/main/resources/application.yaml` contiene:

- **Datasource:** `jdbc:postgresql://localhost:5432/procure_db`, usuario `carlos`.
- **JPA:** `open-in-view: false`, `ddl-auto: validate` (el esquema lo gestiona Flyway).
- **Puerto:** `8080`.
- **JWT:** emisor `procure-api`, vigencia de los access tokens de `15m`.

## Base de datos

### Opción A — Docker Compose (recomendada)

```bash
docker compose -f compose.yaml up -d
```

Levanta PostgreSQL 16 (Alpine) en el puerto `5432` con la base `procure_db`. Los datos persisten en el volumen `postgres_data`.

### Opción B — PostgreSQL propio

Crea una base de datos llamada `procure_db` y ajusta la URL, el usuario y la contraseña en `application.yaml` si difieren.

### Migraciones

Flyway aplica automáticamente los scripts de `src/main/resources/db/migration/` al arrancar. Crea las tablas de roles, usuarios y órdenes de compra, e inserta los roles iniciales.

## Ejecución

```bash
./gradlew bootRun        # Linux / macOS
gradlew.bat bootRun      # Windows
```

La API estará disponible en `http://localhost:8080`.

Al arrancar, si `BOOTSTRAP_ADMIN_PASSWORD` está definida y el usuario admin no existe, se crea un usuario con rol `ROLE_ADMIN`.

## Tests y build

| Comando | Descripción |
|---------|-------------|
| `./gradlew test` | Ejecuta los tests (JUnit 5 + Mockito) |
| `./gradlew bootJar` | Genera el JAR ejecutable en `build/libs/` |
| `./gradlew bootJar -x test --no-daemon` | Genera el JAR sin ejecutar tests (usado en Docker) |

## Docker

```bash
docker build -t demo-backend .
docker run -p 8080:8080 \
  -e JWT_SECRET=tu_secreto_jwt \
  -e DB_PASSWORD=tu_password_db \
  -e BOOTSTRAP_ADMIN_PASSWORD=admin_password \
  demo-backend
```

El `Dockerfile` usa una etapa de build con `eclipse-temurin:21-jdk` y una etapa de ejecución con `eclipse-temurin:21-jre`.

> Dentro de un contenedor, `localhost` no apunta a la base de datos del host. Si la base corre fuera del contenedor, ajusta la URL del datasource.

## Estructura del proyecto

```
backend/src/main/java/com/demo/
├── DemoApplication.java
├── auth/                    # Autenticación: login, JWT, configuración de seguridad
│   ├── application/         # Casos de uso y puertos
│   └── infrastructure/      # Controladores, adaptadores y configuración
├── order/                   # Órdenes de compra
│   ├── application/         # Casos de uso, puertos y servicios
│   ├── domain/model/        # PurchaseOrder, PurchaseOrderStatus
│   └── infrastructure/      # REST, persistencia JPA, configuración
└── user/                    # Usuarios y roles
    ├── application/
    ├── domain/model/        # User
    └── infrastructure/      # REST, persistencia, seguridad, bootstrap del admin
```

Cada dominio sigue el mismo patrón:

- `application/port/input` — casos de uso que expone el dominio.
- `application/port/output` — puertos hacia persistencia o servicios externos.
- `application/service` — implementación de los casos de uso.
- `domain/` — modelos y reglas de negocio.
- `infrastructure/adapter/input` — adaptadores de entrada (controladores REST, seguridad).
- `infrastructure/adapter/output` — adaptadores de salida (JPA, BCrypt, JWT).

## Endpoints

| Método | Ruta | Acceso | Descripción |
|--------|------|--------|-------------|
| `POST` | `/api/auth/login` | Público | Autentica y devuelve un token JWT |
| `GET` | `/api/auth/me` | Autenticado | Datos del usuario actual |
| `POST` | `/api/users` | `ROLE_ADMIN` | Crea un usuario |
| `POST` | `/api/purchase-order` | Autenticado | Crea una orden de compra |
| `GET` | `/api/purchase-orders` | Autenticado | Busca órdenes de compra (con filtros y paginación) |

Todas las demás rutas requieren autenticación. Envía el token en la cabecera:

```
Authorization: Bearer <token>
```

No hay documentación OpenAPI incluida actualmente.

## Seguridad

- Sesiones **stateless**; CSRF deshabilitado.
- Tokens JWT firmados con HMAC256, emisor `procure-api`, vigencia de 15 minutos.
- Contraseñas cifradas con BCrypt.
- CORS permitido para `http://localhost:5173` y `https://fullstack-vendors.vercel.app`.

## Convenciones

- Arquitectura hexagonal por dominios.
- Validación con Bean Validation.
- Migraciones versionadas con Flyway (`V1__…`, `V2__…`, etc.).
- Tests con JUnit 5 y Mockito.
