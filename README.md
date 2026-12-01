# Demo Fullstack — Purchase Management

Aplicación fullstack de demostración para la gestión de órdenes de compra (purchase orders). Incluye autenticación con JWT, administración de usuarios y operaciones CRUD sobre órdenes de compra.

## Stack tecnológico

| Capa | Tecnología |
|------|------------|
| **Frontend** | React 19, TypeScript 5, Vite 8, React Router 7, React Hook Form, Zod, TanStack Query, Axios |
| **Backend** | Spring Boot 4.2.0, Java 21, Spring Security (JWT + OAuth2 Resource Server), Spring Data JPA, Flyway, PostgreSQL |
| **Infraestructura** | Docker, Docker Compose, Gradle Kotlin DSL |

## Arquitectura

El proyecto se organiza en dos carpetas principales:

```
demo-fullstack/
├── backend/   # API REST con Spring Boot
└── frontend/  # SPA con React + Vite
```

### Backend

El backend sigue una arquitectura hexagonal/limpia organizada por dominios:

```
backend/src/main/java/com/demo/
├── auth/        # Autenticación y autorización
├── identity/    # Entidades de identidad (roles/permisos)
├── order/       # Dominio de órdenes de compra
├── user/        # Dominio de usuarios
└── adapter/     # Adaptadores de entrada/salida
```

Cada dominio contiene habitualmente:
- `application/` — casos de uso, puertos (interfaces) y modelos de aplicación.
- `domain/` — entidades y lógica de negocio.
- `infrastructure/` — persistencia JPA y adaptadores.

### Frontend

```
frontend/src/
├── app/              # Providers y configuración del router
├── components/       # Componentes compartidos (layout)
├── features/         # Módulos por funcionalidad
│   ├── auth/
│   └── purchase-orders/
├── lib/              # Utilidades y configuración de Axios
├── types/            # Tipos compartidos de TypeScript
└── assets/           # Recursos estáticos
```

## Requisitos previos

- **Java 21** o superior
- **Node.js 20** o superior
- **PostgreSQL 16** (o usar Docker Compose)
- **Docker** y **Docker Compose** (opcional, para levantar la base de datos)

## Configuración

### 1. Variables de entorno del backend

Copia el archivo de ejemplo y ajusta los valores:

```bash
cp backend/.env.example backend/.env
```

```env
JWT_SECRET=REPLACE_WITH_YOUR_OWN_SECRET
DB_PASSWORD=change_me
BOOTSTRAP_ADMIN_USERNAME=admin
BOOTSTRAP_ADMIN_EMAIL=admin@demo.local
BOOTSTRAP_ADMIN_PASSWORD=change_me
```

> **Importante:** `JWT_SECRET` debe ser una cadena larga y segura en producción.

### 2. Variables de entorno del frontend

```bash
cp frontend/.env.example frontend/.env
```

```env
VITE_API_URL=http://localhost:8080/api
```

## Ejecución local

### Opción A — Base de datos con Docker Compose

Levanta PostgreSQL:

```bash
docker compose -f backend/compose.yaml up -d
```

### Opción B — Base de datos propia

Asegúrate de tener una base de datos PostgreSQL llamada `procure_db` y actualiza `backend/src/main/resources/application.yaml` si es necesario.

### Iniciar el backend

```bash
cd backend
./gradlew bootRun
```

La API estará disponible en `http://localhost:8080`.

### Iniciar el frontend

```bash
cd frontend
npm install
npm run dev
```

La aplicación web estará disponible en la URL que muestre Vite (por defecto `http://localhost:5173`).

## Scripts útiles

### Backend

| Comando | Descripción |
|---------|-------------|
| `./gradlew bootRun` | Levanta la aplicación en desarrollo |
| `./gradlew bootJar` | Genera el JAR ejecutable |
| `./gradlew test` | Ejecuta los tests |
| `./gradlew bootJar -x test --no-daemon` | Genera el JAR sin tests (usado en Docker) |

### Frontend

| Comando | Descripción |
|---------|-------------|
| `npm run dev` | Servidor de desarrollo con HMR |
| `npm run build` | Compila TypeScript y genera el build de producción |
| `npm run preview` | Previsualiza el build de producción |
| `npm run lint` | Ejecuta ESLint |

## Despliegue con Docker

### Construir la imagen del backend

```bash
cd backend
docker build -t demo-backend .
```

### Ejecutar el contenedor del backend

```bash
docker run -p 8080:8080 \
  -e JWT_SECRET=tu_secreto_jwt \
  -e DB_PASSWORD=tu_password_db \
  -e BOOTSTRAP_ADMIN_PASSWORD=admin_password \
  demo-backend
```

> El frontend puede desplegarse en cualquier servicio de hosting estático (Vercel, Netlify, etc.). El proyecto incluye `vercel.json` como ejemplo de configuración para Vercel.

## Configuración de seguridad

- La API utiliza **JWT** firmado con HMAC256.
- El emisor (`issuer`) configurado es `procure-api`.
- Los tokens de acceso tienen una vigencia de **15 minutos**.
- Se crea automáticamente un usuario administrador al arrancar la aplicación si no existe (configurable mediante variables de entorno).

## Endpoints principales

Aunque la documentación OpenAPI no está incluida actualmente, los dominios principales exponen endpoints REST bajo `/api`:

- `/api/auth/**` — autenticación (login, refresh, etc.).
- `/api/users/**` — gestión de usuarios.
- `/api/orders/**` — gestión de órdenes de compra.

## Convenciones y buenas prácticas

- **Backend:** arquitectura hexagonal, validación con Bean Validation, migraciones de base de datos con Flyway y tests con JUnit 5 + Mockito.
- **Frontend:** componentes funcionales, hooks personalizados, formularios controlados con React Hook Form + Zod, peticiones HTTP con TanStack Query + Axios y React Compiler habilitado.

## Licencia

Este proyecto es una demostración sin licencia definida. Úsalo solo con fines de aprendizaje o referencia.
