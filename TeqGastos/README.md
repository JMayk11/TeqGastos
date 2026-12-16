# TeqGastos — Sistema Móvil de Rendición de Gastos Operativos (TEQMED)

**Integrantes del Equipo:**
- Jhon Alfaro Flores
- Esteban Fernández Huerta

## Descripción y Funcionalidades
Aplicación móvil nativa desarrollada en Kotlin y Jetpack Compose bajo arquitectura **MVVM**, con almacenamiento local (**Room**) y sincronización en tiempo real mediante **Retrofit** hacia microservicios en **Spring Boot**.
- **Gestión de Roles (4 perfiles):** `TECNICO`, `JEFATURA`, `FINANZAS`, `ADMINISTRADOR` obtenidos dinámicamente desde el backend.
- **Catálogos Dinámicos y Validación de Topes:** Categorías de gasto, topes máximos y centros de costo cargados desde la API.
- **Recursos Nativos:** Captura fotográfica de comprobantes (`FileProvider`) y registro de ubicación GPS (`ACCESS_FINE_LOCATION`).
- **Consumo de API Externa:** Consulta del valor actualizado de la **UF del día** desde `https://mindicador.cl/api`.
- **Pruebas Unitarias:** 5 pruebas automatizadas con JUnit 4 en `ExampleUnitTest.kt`.

## Endpoints Utilizados
### Microservicios Propios (Spring Boot — `http://localhost:8080/api/`)
- `GET /api/catalogos/categorias` — Obtiene categorías de gasto y topes máximos.
- `GET /api/catalogos/centros-costo` — Obtiene centros de costo operativos.
- `GET /api/catalogos/roles` — Obtiene los 4 roles del sistema.
- `POST /api/usuarios/login` — Autenticación de usuarios.
- `POST /api/usuarios/registro` — Registro de nuevos usuarios.
- `GET /api/gastos` — Lista todas las rendiciones registradas.
- `POST /api/gastos` — Registra y persiste una nueva rendición de gastos.
- `PUT /api/gastos/{id}/estado` — Aprueba o rechaza una rendición (`Aprobado` / `Rechazado`).

### API Externa Pública
- `GET https://mindicador.cl/api` — Obtiene el valor de la UF del día.

## APK Firmado y Firma Digital (`.jks`)
- **Ubicación del APK firmado:** `release/app-release.apk` (compilado desde `app/release/app-release.apk`).
- **Ubicación del Keystore:** `teqgastos-key.jks` (raíz del repositorio).
- **Alias / Contraseña:** `teqgastos` / `teqmed123`

## Instrucciones de Ejecución
1. **Levantar el Backend (Spring Boot):**
   ```bash
   cd backend
   .\mvnw.cmd spring-boot:run
El servidor quedará activo en http://localhost:8080.

Ejecutar la App Móvil:

Abrir la carpeta raíz TeqGastos en Android Studio.

Ejecutar el módulo app en un emulador Android (API 24+, conectado automáticamente a http://10.0.2.2:8080/api/).

Credenciales de prueba: tecnico@teqmed.cl / 12345678 o jefatura@teqmed.cl / 12345678.