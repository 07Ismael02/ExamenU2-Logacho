INSERT INTO pre_prestamo (nombre_usuario, fecha_prestamo, fecha_vencimiento, fecha_devolucion, estado)
VALUES ('Juan Perez', CURRENT_DATE, DATE_ADD(CURRENT_DATE, INTERVAL 7 DAY), NULL, 'ACTIVO');

INSERT INTO pre_detalle_prestamo (id_prestamo, id_libro, cantidad)
VALUES (1, 1, 1);

INSERT INTO pre_devolucion (id_prestamo, fecha_devolucion, estado, observacion)
VALUES (1, NULL, 'PENDIENTE', 'Prestamo en curso');
