INSERT INTO cloro_usuarios_db.usuarios (nombre, correo, password, rol) VALUES
                                                                           ('Operario Planta', 'operario@demo.cl', 'operario123', 'OPERARIO'),
                                                                           ('Supervisor Calidad', 'supervisor@demo.cl', 'super123', 'SUPERVISOR'),
                                                                           ('Jefatura Planta', 'jefatura@demo.cl', 'jefe123', 'JEFATURA'),
                                                                           ('Administrador Sistema', 'admin@demo.cl', 'admin123', 'ADMINISTRADOR');

INSERT INTO cloro_puntos_db.puntos_medicion (nombre, granja, ubicacion, activo) VALUES
                                                                                    ('Estanque Principal', 'Granja Melipilla 1', 'Sector Norte', 1),
                                                                                    ('Línea Bebederos A', 'Granja Melipilla 1', 'Pabellón 2', 1),
                                                                                    ('Entrada Planta', 'Granja Melipilla 2', 'Pozo 1', 1);