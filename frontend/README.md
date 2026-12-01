# Frontend — Purchase Management

SPA en React + TypeScript para la gestión de órdenes de compra (purchase orders), con autenticación JWT y administración de usuarios para el rol administrador.

## Stack

- **React 19** y **TypeScript 5**
- **Vite 8** como bundler y servidor de desarrollo
- **React Router 7** para el enrutado
- **TanStack Query** para el estado de servidor y peticiones
- **Axios** como cliente HTTP
- **React Hook Form** + **Zod** para formularios y validación
- **React Compiler** habilitado vía `@rolldown/plugin-babel`
- **ESLint** para el linting

## Requisitos previos

- **Node.js 20** o superior
- **npm** (incluido con Node.js)
- El **backend** en ejecución (por defecto en `http://localhost:8080`)

## Configuración

Copia el archivo de ejemplo y ajusta la URL de la API si es necesario:

```bash
cp .env.example .env
```

```env
VITE_API_URL=http://localhost:8080/api
```

| Variable | Descripción |
|----------|-------------|
| `VITE_API_URL` | URL base de la API REST. Se usa como `baseURL` de Axios en `src/lib/axios.ts`. |

> Las variables `VITE_*` se incrustan en el build en tiempo de compilación. Si cambias `.env`, reinicia `npm run dev` o vuelve a generar el build.

## Instalación y ejecución

```bash
cd frontend
npm install
npm run dev
```

La aplicación estará disponible en `http://localhost:5173` (puerto por defecto de Vite). Este origen está permitido por CORS en el backend.

## Scripts

| Comando | Descripción |
|---------|-------------|
| `npm run dev` | Servidor de desarrollo con HMR |
| `npm run build` | Comprueba tipos con `tsc -b` y genera el build de producción en `dist/` |
| `npm run preview` | Sirve localmente el build de producción |
| `npm run lint` | Ejecuta ESLint sobre el proyecto |

## Estructura del proyecto

```
frontend/
├── public/                  # Archivos estáticos sin procesar
├── src/
│   ├── main.tsx             # Punto de entrada
│   ├── App.tsx              # Componente raíz
│   ├── app/
│   │   ├── providers/       # QueryProvider (TanStack Query)
│   │   └── router/          # AppRouter, ProtectedRoute, RoleRoute
│   ├── components/
│   │   └── layout/          # AppLayout, Header, Sidebar
│   ├── features/
│   │   ├── auth/            # Login, sesión y usuario actual
│   │   └── purchase-orders/ # Listado, búsqueda y creación de órdenes
│   ├── lib/
│   │   └── axios.ts         # Instancia de Axios con baseURL
│   └── ...
├── .env.example
├── vercel.json              # Reescritura de rutas para SPA en Vercel
└── vite.config.ts
```

Cada feature sigue una organización interna similar:

- `api/` — funciones que llaman a los endpoints.
- `hooks/` — hooks personalizados (por ejemplo, `useAuth`, `usePurchaseOrders`).
- `components/` — componentes de la funcionalidad.
- `pages/` — páginas asociadas a las rutas.
- `types/` — tipos TypeScript.

## Rutas de la aplicación

| Ruta | Acceso | Descripción |
|------|--------|-------------|
| `/login` | Público | Inicio de sesión |
| `/unauthorized` | Público | Aviso de acceso no autorizado |
| `/dashboard` | Autenticado | Panel principal |
| `/purchase-orders` | Autenticado | Listado y creación de órdenes de compra |
| `/users` | Solo `ROLE_ADMIN` | Administración de usuarios |

Las rutas no existentes redirigen a `/`, que a su vez redirige a `/dashboard`.

## Integración con el backend

| Acción | Método y endpoint |
|--------|-------------------|
| Iniciar sesión | `POST /api/auth/login` |
| Usuario actual | `GET /api/auth/me` |
| Buscar órdenes | `GET /api/purchase-orders` |
| Crear orden | `POST /api/purchase-order` |
| Crear usuario | `POST /api/users` (solo ADMIN) |

Las peticiones protegidas envían el token JWT en la cabecera `Authorization`.

## Build y despliegue

```bash
npm run build
```

El resultado queda en `dist/`. Para desplegar en Vercel, el archivo `vercel.json` reescribe todas las rutas a `/` para que el enrutado del lado del cliente funcione al recargar. Recuerda configurar `VITE_API_URL` en el entorno de despliegue apuntando a la API pública.

Otros servicios de hosting estático (Netlify, Cloudflare Pages, etc.) requieren una regla equivalente de reescritura a `index.html`.

## Convenciones

- Componentes funcionales y hooks personalizados.
- Formularios controlados con React Hook Form + Zod.
- Peticiones HTTP mediante TanStack Query + Axios.
- Tipos compartidos en `types/` dentro de cada feature.
