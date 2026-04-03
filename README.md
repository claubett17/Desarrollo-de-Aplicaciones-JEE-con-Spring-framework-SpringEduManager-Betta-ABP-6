# 🎓 Betta Académico — Plataforma de Gestión de Capacitación

MVP web para la gestión académica del centro de formación **Betta**, desarrollado como proyecto final para el Módulo 6 del bootcamp Java Full Stack. La plataforma optimiza la interacción entre la administración y los estudiantes mediante un entorno seguro y dinámico.

---

## Descripción

**Betta** centraliza la administración de cursos, relatores y estudiantes. Permite a los administradores gestionar la oferta educativa técnica (códigos SENCE, modalidades), mientras que los estudiantes acceden a un portal privado para consultar su progreso, inscribirse en cursos y gestionar su perfil personal en tiempo real.


---

## Demostración Técnica
Recorrido funcional de la aplicación, arquitectura del código y flujo de datos.

**[Ver Presentación en YouTube](https://youtu.be/YmcWdWYmjFk)**

**[Acceso al repositorio en GitHub](https://github.com/claubett17/Desarrollo-de-Aplicaciones-JEE-con-Spring-framework-SpringEduManager-Betta-ABP-6.git)**

https://github.com/claubett17/Desarrollo-de-Aplicaciones-JEE-con-Spring-framework-SpringEduManager-Betta-ABP-6.git

---

## Stack Tecnológico

* **Java 17:** Lenguaje base para la lógica de negocio robusta.
* **Spring Boot 3.x:** Framework principal para la construcción de la aplicación.
* **Spring Security:** Gestión de autenticación y control de acceso por roles (ADMIN/ESTUDIANTE).
* **Spring Data JPA:** Persistencia de datos y consultas mediante Hibernate.
* **Thymeleaf:** Motor de plantillas para la generación de vistas dinámicas.
* **MySQL 8.x:** Base de datos relacional para almacenamiento persistente.
* **Bootstrap 5.3:** Framework de estilos para diseño responsivo y *Glassmorphism*.
* **Maven:** Gestión de dependencias y ciclo de vida del proyecto.

---

## Entorno de Desarrollo:

* **Eclipse IDE:** Entorno de desarrollo integrado utilizado para la codificación, depuración y gestión del proyecto mediante el ecosistema Spring Tool Suite (STS).

---

## Arquitectura del Proyecto

El sistema está estructurado bajo un patrón de capas desacopladas, facilitando el mantenimiento y la escalabilidad de cada módulo:

Código Fuente (src/main/java)

📂 com.untec.SpringEduManager

🛡️ **config/:** Configuraciones críticas de Security (BCrypt, roles) y Web.

🎮 **controller/:** Controladores MVC y Endpoints REST (Admin, Estudiante, Login).

📦 **model/:** Entidades JPA de persistencia (Curso, Estudiante, Evaluación, Mensaje).

📂 **repository/:** Interfaces DAO para comunicación directa con MySQL.

⚙️ **service/:** Lógica de negocio y servicios de carga de usuarios.

Recursos y Vistas (src/main/resources)

📄 **application.properties:** Parámetros de conexión a la base de datos y JPA.

🎨 **templates/:** Motor de vistas Thymeleaf.

🏛️ **admin/:** Gestión de cursos, relatores, estudiantes y evaluaciones.

🎓 **estudiante/**: Dashboard personal, catálogo de cursos y edición de perfil.

🏠 **Raíz:** Index, Login y Navbar fragmentado.


---

## Requisitos para Ejecución
1. Clonar el repositorio: 
2. Configurar la base de datos **`betta_db`** en el archivo **`application.properties`**.
3. Ejecutar mediante Maven: **`mvn spring-boot:run`**.
4. La aplicación estará disponible en: http://localhost:8080

---

## Roles y Accesos

* **ADMIN (Claudia):** Gestión completa de programas, módulos, estudiantes, matrículas e hitos. Control total de la base de datos y seguridad.
* **ESTUDIANTE (alumno):** Consulta de su propia matrícula, visualización de progreso académico y edición de perfil personal.

---

## Funcionalidades

### Administración
* **Dashboard:** Resumen de programas, estudiantes, relatores, evaluaciones y matrículas activas.
* **CRUD de Programas:** Gestión técnica (modalidad, nivel y estado).
* **Seguridad:** Registro de usuarios con contraseñas encriptadas mediante **BCrypt**.



### Estudiante
* **Portal Personal:** Dashboard con resumen de cursos activos, inscripciones a cursos y perfil.
* **Inscripción Online:** Catálogo dinámico para seleccionar y matricularse en nuevos programas.
* **Resultado Académico:** Tabla con resultados de evaluaciones.
* **Edición de Datos:** Formulario operativo para actualizar RUT y nombres con persistencia en DB.

---

## Instalación y Configuración

### 1. Prerrequisitos
* **Java 17** instalado.
* **Maven** para gestión de dependencias.
* **MySQL 8.x** para la base de datos.



### 2. Configuración de Base de Datos
*  La base de datos fue creada en su entorno local:
**sql CREATE DATABASE betta_db;**



### 3. Credenciales

** Credenciales configuradas en src/main/resources/application.properties**

* spring.datasource.url= **jdbc:mysql://localhost:3306/betta_db**
* spring.datasource.username= **root**
* spring.datasource.password= **contraseña**
* spring.jpa.hibernate.ddl-auto= **update**


---

### Endpoints y Navegación

* **GET /estudiante/dashboard:** Panel principal del alumno logueado.

* **GET /portal/perfil:** Formulario de edición de datos personales.

* **POST /portal/perfil/actualizar:** Persistencia de los cambios de perfil.

* **GET /portal/catalogo:** Despliegue de la oferta académica.

* **POST /portal/inscribir/{id}:** Lógica de inscripción a curso mediante ID.

---

### Autora del Desarrollo

##**Claudia Bettancourt**

**Desarrolladora Java Full Stack**

**Especialista en Traducción Técnica y Educación Avanzada**



