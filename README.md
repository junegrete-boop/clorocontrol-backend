# CloroControl – Backend Microservicios (DSY1105)

Backend compuesto por 4 microservicios desarrollados en Java 17 y Spring Boot 3, conectados a MySQL (XAMPP).

## Arquitectura de Microservicios
| Microservicio | Puerto | Base de Datos | Endpoint Base |
| :--- | :--- | :--- | :--- |
| ms-usuarios | 8081 | cloro_usuarios_db | `/api/usuarios` |
| ms-puntos | 8082 | cloro_puntos_db | `/api/puntos` |
| ms-mediciones | 8083 | cloro_mediciones_db | `/api/mediciones` |
| ms-alertas | 8084 | cloro_alertas_db | `/api/alertas` |

## Endpoints
| Microservicio | Método | Endpoint | Descripción |
| :--- | :--- | :--- | :--- |
| ms-usuarios | GET | `/api/usuarios` | Listar usuarios |
| ms-usuarios | POST | `/api/usuarios` | Registrar usuario |
| ms-usuarios | POST | `/api/usuarios/login` | Iniciar sesión |
| ms-usuarios | PUT | `/api/usuarios/recuperar-password` | Recuperar contraseña |
| ms-usuarios | PUT | `/api/usuarios/{id}` | Modificar perfil |
| ms-usuarios | DELETE | `/api/usuarios/{id}` | Eliminar usuario |
| ms-puntos | GET | `/api/puntos` | Listar puntos de medición |
| ms-puntos | GET | `/api/puntos/{id}` | Obtener un punto |
| ms-puntos | POST | `/api/puntos` | Crear punto |
| ms-puntos | PUT | `/api/puntos/{id}` | Actualizar punto |
| ms-puntos | DELETE | `/api/puntos/{id}` | Eliminar punto |
| ms-mediciones | GET | `/api/mediciones` | Listar mediciones |
| ms-mediciones | GET | `/api/mediciones/punto/{puntoId}` | Historial de lecturas por punto |
| ms-mediciones | POST | `/api/mediciones` | Registrar medición |
| ms-mediciones | PUT | `/api/mediciones/{id}` | Actualizar medición |
| ms-mediciones | DELETE | `/api/mediciones/{id}` | Eliminar medición |
| ms-alertas | GET | `/api/alertas` | Listar alertas |
| ms-alertas | POST | `/api/alertas` | Crear alerta |
| ms-alertas | PUT | `/api/alertas/{id}/accion` | Registrar acción correctiva |
| ms-alertas | PUT | `/api/alertas/{id}/cerrar` | Cerrar alerta |
| ms-alertas | DELETE | `/api/alertas/{id}` | Eliminar alerta |

## Roles de Usuario
| Rol | Descripción |
| :--- | :--- |
| OPERARIO | Registra mediciones y acciones correctivas |
| SUPERVISOR | Revisa y cierra alertas |
| JEFATURA | Consulta el estado general de la planta |
| ADMINISTRADOR | Gestión completa del sistema |

## Pasos para ejecutar
| Paso | Acción |
| :--- | :--- |
| 1 | Iniciar Apache y MySQL en XAMPP Control Panel. |
| 2 | Ejecutar en phpMyAdmin el archivo `schema.sql` (crea las 4 bases de datos). |
| 3 | Abrir la carpeta `clorocontrol-backend` en IntelliJ IDEA (JDK 17) y ejecutar las 4 clases `*Application.java`. |
| 4 | Ejecutar en phpMyAdmin el archivo `seed.sql` (después de levantar los servicios). |
| 5 | Probar en el navegador: `http://localhost:8081/api/usuarios`. |

## Usuarios de Prueba
| Correo | Contraseña | Rol |
| :--- | :--- | :--- |
| operario@demo.cl | operario123 | OPERARIO |
| supervisor@demo.cl | super123 | SUPERVISOR |
| jefatura@demo.cl | jefe123 | JEFATURA |
| admin@demo.cl | admin123 | ADMINISTRADOR |