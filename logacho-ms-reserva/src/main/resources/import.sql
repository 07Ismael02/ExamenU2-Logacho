INSERT INTO res_reserva (nombre_usuario, id_libro, fecha_reserva, fecha_expiracion, estado)
VALUES ('Maria Lopez', 1, CURRENT_DATE, DATE_ADD(CURRENT_DATE, INTERVAL 2 DAY), 'ACTIVA');

INSERT INTO res_historial_reserva (id_reserva, estado_anterior, estado_nuevo, fecha_cambio, observacion)
VALUES (1, 'CREADA', 'ACTIVA', CURRENT_DATE, 'Reserva registrada');
