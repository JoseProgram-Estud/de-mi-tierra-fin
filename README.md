\# 🍃 Sabores de mi Tierra - Sistema de Reservas Web



!\[Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge\&logo=java\&logoColor=white)

!\[Spring Boot](https://img.shields.io/badge/Spring\_Boot-3.x-6DB33F?style=for-the-badge\&logo=spring\&logoColor=white)

!\[MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)

!\[JWT](https://img.shields.io/badge/JWT-Security-000000?style=for-the-badge\&logo=JSON%20web%20tokens\&logoColor=white)

!\[Bootstrap](https://img.shields.io/badge/Bootstrap-5-7952B3?style=for-the-badge\&logo=bootstrap\&logoColor=white)



Un sistema web integral (Frontend + Backend) desarrollado para la transformación digital del Recreo Campestre "Sabores de mi Tierra", ubicado en Masma Chicche, Jauja. Este proyecto automatiza la gestión de reservas y digitaliza el menú y atractivos turísticos del negocio.



\## 🚀 Características Principales



\- \*\*Arquitectura Desacoplada:\*\* API RESTful en el Backend consumida asíncronamente vía Fetch API en el Frontend.

\- \*\*Autenticación Segura (Stateless):\*\* Inicio de sesión protegido y validación de rutas mediante \*\*JSON Web Tokens (JWT)\*\*. No se utilizan sesiones tradicionales.

\- \*\*Control de Acceso por Roles (RBAC):\*\* Diferenciación de vistas y permisos entre usuarios normales (`CLIENTE`) y administradores (`TRABAJADOR`).

\- \*\*Módulo de Reservas Online:\*\* Interfaz amigable para que los clientes soliciten mesas (fecha, hora, cantidad de personas, notas).

\- \*\*Panel Administrativo (Trabajador):\*\* Visualización en tiempo real de todas las reservas registradas en la base de datos.

\- \*\*Catálogo Interactivo:\*\* Menú digital categorizado (Truchas, Entradas, Bebidas) y sección de atractivos turísticos integrados con mapas.



\## 🛠️ Stack Tecnológico



\### Backend (API REST)

\- \*\*Lenguaje:\*\* Java 21

\- \*\*Framework:\*\* Spring Boot 

\- \*\*Persistencia (ORM):\*\* Spring Data JPA / Hibernate

\- \*\*Seguridad:\*\* Spring Security + JWT (jjwt)

\- \*\*Base de Datos:\*\* MySQL 8.0+

\- \*\*Utilidades:\*\* Lombok, Maven



\### Frontend (Vista)

\- HTML5, CSS3, JavaScript Vanilla

\- Bootstrap 5 (Diseño Responsivo)

\- Comunicación con servidor vía `fetch()`



\## ⚙️ Requisitos de Instalación



Para compilar y ejecutar este proyecto localmente, necesitas:

\- JDK 21 instalado.

\- Apache Maven.

\- Un servidor MySQL local corriendo en el puerto `3306`.



\## 📦 Configuración y Ejecución



1\. \*\*Base de Datos:\*\*

&#x20;  Abre tu gestor de MySQL (Workbench, phpMyAdmin) y crea la base de datos en blanco:

&#x20;  ```sql

&#x20;  CREATE DATABASE sabores\_tierra;

