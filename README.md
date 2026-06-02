# Sistema de Gestión para Gimnasio - Gym Management

## Introducción

El presente proyecto consiste en el desarrollo de una aplicación web para la administración y gestión de un gimnasio. El sistema tiene como propósito facilitar el control de los procesos principales que se realizan dentro de este tipo de establecimiento, tales como el registro de miembros, administración de entrenadores, gestión de planes de membresía, control de pagos, asignación de rutinas, registro de asistencias y manejo de usuarios del sistema.

Actualmente, muchos gimnasios realizan sus procesos administrativos de forma manual o mediante herramientas poco organizadas, lo cual puede generar pérdida de información, errores en los pagos, dificultad para consultar el estado de las membresías y falta de control sobre las rutinas asignadas a los usuarios. Por esta razón, este proyecto busca ofrecer una solución web que permita centralizar la información y mejorar la organización interna del gimnasio.

La aplicación fue desarrollada utilizando Java con Spring Boot para el backend, Thymeleaf para la construcción de las vistas dinámicas, MySQL como sistema gestor de base de datos y Spring Security para el manejo de autenticación, autorización y protección de rutas. Además, se utiliza GitHub como herramienta de control de versiones y almacenamiento del proyecto.

## Descripción del proyecto

Gym Management es un sistema web orientado a la gestión administrativa y operativa de un gimnasio. A través de una interfaz sencilla y organizada, el sistema permite que diferentes usuarios accedan a las funcionalidades según su rol dentro de la organización.

El sistema cuenta con módulos para registrar miembros, crear planes de membresía, asignar membresías a los clientes, registrar pagos, administrar entrenadores, crear ejercicios, asignar rutinas de entrenamiento y controlar la asistencia de los miembros al gimnasio.

Además, el proyecto implementa un sistema de login mediante Spring Security, permitiendo proteger las rutas del sistema y controlar el acceso según el perfil del usuario.

## Objetivo general

Desarrollar una aplicación web para la administración y gestión de gimnasios utilizando Spring Boot, Thymeleaf, Spring Security y MySQL, permitiendo automatizar procesos administrativos y mejorar el control de la información.

## Objetivos específicos

* Gestionar la información de los miembros del gimnasio.
* Registrar, consultar, actualizar y eliminar miembros.
* Administrar entrenadores y sus especialidades.
* Crear y gestionar planes de membresía.
* Asignar membresías a los miembros del gimnasio.
* Registrar pagos realizados por los clientes.
* Controlar la asistencia de los miembros.
* Crear un catálogo de ejercicios.
* Asignar rutinas de entrenamiento a los miembros.
* Gestionar usuarios del sistema con diferentes roles.
* Proteger las rutas mediante autenticación y autorización con Spring Security.
* Utilizar MySQL para almacenar la información del sistema.
* Utilizar GitHub para el control de versiones del proyecto.

## Justificación

La administración manual de un gimnasio puede generar problemas como pérdida de información, errores en el registro de pagos, dificultad para conocer el estado de las membresías y poca organización en la asignación de rutinas.

Este sistema busca solucionar esas dificultades mediante una plataforma web que permita centralizar la información y automatizar los procesos más importantes del gimnasio. De esta manera, el personal administrativo puede consultar información de forma rápida, los entrenadores pueden gestionar rutinas y los administradores pueden tener un mayor control sobre el funcionamiento general del gimnasio.

Con esta solución se mejora la eficiencia administrativa, se reduce la posibilidad de errores y se facilita la toma de decisiones dentro del gimnasio.

## Tecnologías utilizadas

* Java
* Spring Boot
* Spring Security
* Thymeleaf
* MySQL
* Maven
* HTML
* CSS
* Git
* GitHub
* Spring Tool Suite / Eclipse
* MySQL Workbench

## Arquitectura del proyecto

El proyecto utiliza una arquitectura MVC, separando la lógica de la aplicación en diferentes capas:

* **Entidades:** representan las tablas de la base de datos.
* **Repositorios:** permiten la comunicación entre la aplicación y MySQL.
* **Controladores:** reciben las peticiones del usuario y retornan las vistas correspondientes.
* **Vistas Thymeleaf:** muestran la información al usuario mediante páginas HTML dinámicas.
* **Configuración de seguridad:** define el login, logout, permisos y protección de rutas.

## Módulos del sistema

### Dashboard

Es la página principal del sistema después de iniciar sesión. Desde esta pantalla el usuario puede acceder a los diferentes módulos según su rol.

### Miembros

Permite administrar la información de los clientes del gimnasio. Desde este módulo se pueden registrar, consultar, editar y eliminar miembros.

Información administrada:

* Nombre
* Apellido
* Documento
* Correo electrónico
* Teléfono
* Dirección
* Género
* Fecha de nacimiento
* Fecha de registro
* Estado

### Planes de membresía

Permite crear y administrar los planes que ofrece el gimnasio.

Ejemplos de planes:

* Mensual Básico
* Trimestral
* Premium Mensual

Información administrada:

* Nombre del plan
* Descripción
* Duración en días
* Precio
* Estado

### Membresías

Permite asignar un plan de membresía a un miembro específico. Este módulo relaciona los miembros con los planes disponibles.

Información administrada:

* Miembro
* Plan
* Fecha de inicio
* Fecha de finalización
* Estado de la membresía

### Pagos

Permite registrar los pagos realizados por los miembros del gimnasio.

Información administrada:

* Miembro
* Membresía
* Monto
* Fecha de pago
* Método de pago
* Estado
* Referencia

### Entrenadores

Permite administrar los entrenadores del gimnasio y sus especialidades.

Información administrada:

* Nombre
* Apellido
* Especialidad
* Correo electrónico
* Teléfono
* Estado

### Ejercicios

Funciona como un catálogo de ejercicios que posteriormente pueden ser agregados a las rutinas.

Información administrada:

* Nombre del ejercicio
* Grupo muscular
* Descripción

### Rutinas

Permite crear rutinas de entrenamiento para los miembros del gimnasio. Cada rutina puede estar asignada a un miembro y a un entrenador.

Información administrada:

* Miembro
* Entrenador
* Nombre de la rutina
* Objetivo
* Nivel
* Fecha de inicio
* Fecha de finalización
* Estado

### Ejercicios por rutina

Permite agregar ejercicios específicos dentro de una rutina.

Información administrada:

* Rutina
* Ejercicio
* Series
* Repeticiones
* Descanso
* Observación

### Asistencias

Permite registrar la entrada y salida de los miembros al gimnasio.

Información administrada:

* Miembro
* Fecha
* Hora de entrada
* Hora de salida
* Observación

### Usuarios del sistema

Permite administrar los usuarios que pueden iniciar sesión en la aplicación.

Información administrada:

* Usuario
* Contraseña
* Rol
* Estado

## Roles del sistema

El sistema maneja diferentes roles para separar responsabilidades y proteger las funcionalidades según el perfil del usuario.

### Administrador

Tiene acceso completo a todos los módulos del sistema.

Puede gestionar:

* Miembros
* Planes
* Membresías
* Pagos
* Entrenadores
* Ejercicios
* Rutinas
* Ejercicios por rutina
* Asistencias
* Usuarios del sistema

### Encargado del gimnasio

Es el usuario responsable de la operación diaria del gimnasio.

Puede gestionar:

* Miembros
* Membresías
* Pagos
* Asistencias

También puede consultar información relacionada con planes y miembros.

### Entrenador

Es el usuario responsable de la parte deportiva del gimnasio.

Puede gestionar:

* Ejercicios
* Rutinas
* Ejercicios por rutina

También puede consultar información de los miembros relacionados con las rutinas.

## Seguridad

La seguridad del sistema se implementa mediante Spring Security. El sistema cuenta con:

* Inicio de sesión.
* Cierre de sesión.
* Protección de rutas.
* Control de acceso por roles.
* Redirección a página de acceso denegado cuando un usuario no tiene permisos.
* Validación de usuarios activos.

## Base de datos

La base de datos utilizada es MySQL y se llama:

```sql
gymdb
```

Principales tablas del sistema:

* members
* membership_plans
* trainers
* memberships
* payments
* attendances
* exercises
* workout_routines
* routine_exercises
* app_users

La base de datos maneja relaciones mediante llaves foráneas para garantizar la integridad de la información.

Relaciones principales:

* Un miembro puede tener varias membresías.
* Un plan puede estar asociado a varias membresías.
* Un miembro puede realizar varios pagos.
* Una membresía puede tener pagos asociados.
* Un miembro puede tener varias asistencias.
* Un miembro puede tener varias rutinas.
* Un entrenador puede tener varias rutinas asignadas.
* Una rutina puede tener varios ejercicios.
* Un ejercicio puede pertenecer a varias rutinas.

## Usuarios de prueba

Usuarios disponibles para iniciar sesión:

| Usuario    | Contraseña    | Rol        |
| ---------- | ------------- | ---------- |
| admin      | admin123      | ADMIN      |
| encargado  | encargado123  | ENCARGADO  |
| entrenador | entrenador123 | ENTRENADOR |

## Requisitos para ejecutar el proyecto

Antes de ejecutar el proyecto, se debe tener instalado:

* Java
* Maven
* MySQL
* Spring Tool Suite, Eclipse o IntelliJ IDEA
* Git

## Configuración de la base de datos

En MySQL se debe crear la base de datos ejecutando el script ubicado en:

```text
database/gymdb_complete.sql
```

Si la base de datos ya existe y solo se desean agregar los usuarios con roles, se puede ejecutar:

```text
database/add_roles_users.sql
```

## Configuración de conexión

La conexión a MySQL se configura en el archivo:

```text
src/main/resources/application.properties
```

Ejemplo de configuración:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gymdb
spring.datasource.username=root
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Ejecución del proyecto

Para ejecutar el proyecto desde la terminal:

```bash
mvn spring-boot:run
```

O desde Spring Tool Suite/Eclipse:

1. Abrir el proyecto.
2. Ubicar la clase principal.
3. Ejecutar como Spring Boot App.

Luego ingresar en el navegador a:

```text
http://localhost:8080
```

O directamente al login:

```text
http://localhost:8080/login
```

## Funcionalidades principales

* Login con Spring Security.
* Control de acceso por roles.
* Dashboard principal.
* CRUD de miembros.
* CRUD de entrenadores.
* CRUD de planes de membresía.
* CRUD de membresías.
* CRUD de pagos.
* CRUD de asistencias.
* CRUD de ejercicios.
* CRUD de rutinas.
* CRUD de ejercicios por rutina.
* CRUD de usuarios del sistema.
* Interfaz web con Thymeleaf.
* Conexión con base de datos MySQL.

## Estructura general del proyecto

```text
gym-management/
├── database/
│   ├── gymdb_complete.sql
│   └── add_roles_users.sql
├── src/
│   └── main/
│       ├── java/
│       │   └── com/gym/gymmanagement/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── repository/
│       │       └── service/
│       └── resources/
│           ├── static/
│           │   └── css/
│           ├── templates/
│           │   ├── members/
│           │   ├── trainers/
│           │   ├── plans/
│           │   ├── memberships/
│           │   ├── payments/
│           │   ├── attendances/
│           │   ├── exercises/
│           │   ├── routines/
│           │   ├── routine-exercises/
│           │   ├── users/
│           │   ├── fragments/
│           │   ├── error/
│           │   ├── login.html
│           │   └── dashboard.html
├── pom.xml
└── README.md
```

## Estado del proyecto

El proyecto cuenta con login funcional, control de roles, dashboard, conexión a base de datos MySQL y módulos CRUD para la gestión del gimnasio. Además, se implementó una interfaz web con Thymeleaf para facilitar la interacción del usuario con el sistema.

## Repositorio

El proyecto se encuentra alojado en GitHub:

```text
https://github.com/SantiagoAcosta2354/gym-management
```

## Autor

Santiago Acosta Carrillo

## Institución

Unidades Tecnológicas de Santander

## Asignatura

Programación en Java

## Curso

B193

## Año

2026
