INSERT INTO lib_categoria (nombre, descripcion) VALUES ('Novela', 'Obras narrativas de ficcion');
INSERT INTO lib_categoria (nombre, descripcion) VALUES ('Ciencia', 'Libros academicos y de divulgacion cientifica');

INSERT INTO lib_autor (nombres, apellidos, nacionalidad) VALUES ('Gabriel', 'Garcia Marquez', 'Colombiana');
INSERT INTO lib_autor (nombres, apellidos, nacionalidad) VALUES ('Isaac', 'Asimov', 'Estadounidense');

INSERT INTO lib_libro (titulo, isbn, anio_publicacion, estado, stock_total, stock_disponible, id_categoria, id_autor)
VALUES ('Cien anos de soledad', '9780307474728', 1967, 'A', 5, 5, 1, 1);
INSERT INTO lib_libro (titulo, isbn, anio_publicacion, estado, stock_total, stock_disponible, id_categoria, id_autor)
VALUES ('Fundacion', '9780553293357', 1951, 'A', 4, 4, 2, 2);
