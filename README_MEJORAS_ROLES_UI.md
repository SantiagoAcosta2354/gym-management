# Mejoras aplicadas al proyecto Gym Management

## 1. Roles agregados

El proyecto ahora trabaja con roles desde la tabla `app_users` de MySQL:

- `ADMIN`: acceso total al sistema.
- `ENCARGADO`: gestión administrativa diaria del gimnasio.
- `ENTRENADOR`: gestión deportiva de rutinas y ejercicios.
- `RECEPCION`: se conserva como alias compatible con encargado si ya existía en tu base anterior.

## 2. Usuarios de prueba

Si ejecutas `database/gymdb_complete.sql` desde cero, quedan estos usuarios:

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | admin123 | ADMIN |
| encargado | encargado123 | ENCARGADO |
| entrenador | entrenador123 | ENTRENADOR |

Si ya tienes la base creada y no quieres borrar datos, ejecuta solo:

```sql
source database/add_roles_users.sql;
```

O abre `database/add_roles_users.sql` en MySQL Workbench y ejecútalo.

## 3. Permisos por rol

| Módulo | ADMIN | ENCARGADO | ENTRENADOR |
|---|---|---|---|
| Dashboard | Sí | Sí | Sí |
| Miembros | Completo | Crear/editar/consultar | Consultar |
| Planes | Completo | Consultar | No |
| Membresías | Completo | Completo | No |
| Pagos | Completo | Completo | No |
| Asistencias | Completo | Completo | Consultar |
| Entrenadores | Completo | No | No |
| Ejercicios | Completo | No | Completo |
| Rutinas | Completo | No | Completo |
| Ejercicios por rutina | Completo | No | Completo |
| Usuarios y roles | Completo | No | No |

## 4. Interfaz mejorada

Se agregó un diseño moderno con:

- Menú lateral por rol.
- Dashboard con tarjetas de resumen.
- Tablas más limpias.
- Formularios organizados por columnas.
- Página de acceso denegado.
- CSS centralizado en `src/main/resources/static/css/app.css`.

## 5. Archivos principales modificados/agregados

- `SecurityConfig.java`
- `DatabaseUserDetailsService.java`
- `AppUserRepository.java`
- `AppUserController.java`
- `DashboardController.java`
- `HomeController.java`
- `templates/fragments/layout.html`
- `templates/users/list.html`
- `templates/users/form.html`
- `templates/error/403.html`
- Todas las vistas `list.html` y `form.html`
- `static/css/app.css`
- `database/add_roles_users.sql`
- `database/gymdb_complete.sql`

## 6. Nota importante

No pude compilar con Maven dentro del entorno porque Maven Wrapper intenta descargar Maven desde internet y el entorno no tiene acceso a internet. El código fue revisado estructuralmente y preparado para integrarse con tu proyecto actual.
