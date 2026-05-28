CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

DROP TABLE IF EXISTS prestamos;
DROP TABLE IF EXISTS libros;
DROP TABLE IF EXISTS socios;

CREATE TABLE socios (
                        id_socio INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        telefono VARCHAR(20),
                        correo VARCHAR(100),
                        direccion VARCHAR(150)
);

CREATE TABLE libros (
                        id_libro INT AUTO_INCREMENT PRIMARY KEY,
                        titulo VARCHAR(150) NOT NULL,
                        autor VARCHAR(100) NOT NULL,
                        precio DECIMAL(10,2) NOT NULL,
                        stock INT NOT NULL
);

CREATE TABLE prestamos (
                           id_prestamo INT AUTO_INCREMENT PRIMARY KEY,
                           fecha DATE NOT NULL,
                           id_socio INT NOT NULL,
                           id_libro INT NOT NULL,
                           dias INT NOT NULL,
                           estado VARCHAR(50) NOT NULL,
                           CONSTRAINT fk_prestamos_socios
                               FOREIGN KEY (id_socio) REFERENCES socios(id_socio),
                           CONSTRAINT fk_prestamos_libros
                               FOREIGN KEY (id_libro) REFERENCES libros(id_libro)
);

INSERT INTO socios (nombre, telefono, correo, direccion) VALUES
    ('Carlos Martin', '600111111', 'carlos@email.com', 'Calle Norte 1'),
    ('Laura Sanchez', '600222222', 'laura@email.com', 'Calle Sur 2'),
    ('Marta Gomez', '600333333', 'marta@email.com', 'Calle Este 3');

INSERT INTO libros (titulo, autor, precio, stock) VALUES
    ('El Quijote', 'Miguel de Cervantes', 18.50, 10),
    ('La sombra del viento', 'Carlos Ruiz Zafon', 22.90, 8),
    ('1984', 'George Orwell', 15.00, 12),
    ('El Hobbit', 'J. R. R. Tolkien', 19.95, 6);

INSERT INTO prestamos (fecha, id_socio, id_libro, dias, estado) VALUES
    ('2025-02-01', 1, 1, 15, 'Activo'),
    ('2025-02-03', 1, 2, 10, 'Devuelto'),
    ('2025-02-05', 2, 3, 20, 'Activo'),
    ('2025-02-07', 3, 4, 12, 'Retrasado'),
    ('2025-02-10', 2, 1, 7, 'Devuelto');