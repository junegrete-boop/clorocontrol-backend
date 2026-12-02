# CloroControl – Backend Microservicios (DSY1105)

Backend compuesto por 4 microservicios desarrollados en Java 17 y Spring Boot 3, conectados a MySQL (XAMPP).

## Arquitectura de Microservicios
| Microservicio | Puerto | Base de Datos | Endpoint Base |
| :--- | :--- | :--- | :--- |
| ms-usuarios | 8081 | cloro_usuarios_db | `/api/usuarios` |
| ms-puntos | 8082 | cloro_puntos_db | `/api/puntos` |
| ms-mediciones | 8083 | cloro_mediciones_db | `/api/mediciones` |
| ms-alertas | 8084 | cloro_alertas_db | `/api/alertas` |

## Pasos para ejecutar
1. Iniciar Apache y MySQL en XAMPP Control Panel.
2. Ejecutar en phpMyAdmin las 4 bases de datos y el archivo `seed.sql`.
3. Abrir la carpeta `clorocontrol-backend` en IntelliJ IDEA y ejecutar las 4 clases `*Application.java`.