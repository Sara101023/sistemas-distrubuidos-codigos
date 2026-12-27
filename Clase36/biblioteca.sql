-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS Biblioteca;
USE Biblioteca;

-- Tabla Usuarios
CREATE TABLE Usuarios (
    id_usuario INT PRIMARY KEY,
    nombre VARCHAR(100),
    correo VARCHAR(100),
    fecha_registro DATE
);

INSERT INTO Usuarios VALUES
(1, 'Ana Torres', 'ana.torres@gmail.com', '2024-01-12'),
(2, 'Luis Pérez', 'luis.p@gmail.com', '2024-03-02'),
(3, 'María Gómez', 'm.gomez@hotmail.com', '2024-04-20'),
(4, 'Carlos Ramírez', 'c.ramirez@yahoo.com', '2024-05-10'),
(5, 'Lucía Herrera', 'lucia_herrera@gmail.com', '2024-05-15');

-- Tabla Libros
CREATE TABLE Libros (
    id_libro INT PRIMARY KEY,
    titulo VARCHAR(150),
    autor VARCHAR(100),
    anio_publicacion INT
);

INSERT INTO Libros VALUES
(1, 'Cien años de soledad', 'Gabriel García Márquez', 1967),
(2, '1984', 'George Orwell', 1949),
(3, 'El Principito', 'Antoine de Saint-Exupéry', 1943),
(4, 'Rayuela', 'Julio Cortázar', 1963),
(5, 'Fahrenheit 451', 'Ray Bradbury', 1953);

-- Tabla Prestamos
CREATE TABLE Prestamos (
    id_prestamo INT PRIMARY KEY,
    id_usuario INT,
    id_libro INT,
    fecha_prestamo DATE,
    fecha_devolucion DATE,
    FOREIGN KEY (id_usuario) REFERENCES Usuarios(id_usuario),
    FOREIGN KEY (id_libro) REFERENCES Libros(id_libro)
);

INSERT INTO Prestamos VALUES
(1, 1, 2, '2025-05-01', '2025-05-15'),
(2, 2, 1, '2025-05-03', NULL),
(3, 3, 4, '2025-05-10', NULL);

-- Tabla Categorias
CREATE TABLE Categorias (
    id_categoria INT PRIMARY KEY,
    nombre_categoria VARCHAR(50)
);

INSERT INTO Categorias VALUES
(1, 'Ficción'),
(2, 'Ciencia Ficción'),
(3, 'Infantil'),
(4, 'Clásicos'),
(5, 'Filosofía');

-- Tabla Libro_Categoria
CREATE TABLE Libro_Categoria (
    id_libro INT,
    id_categoria INT,
    PRIMARY KEY (id_libro, id_categoria),
    FOREIGN KEY (id_libro) REFERENCES Libros(id_libro),
    FOREIGN KEY (id_categoria) REFERENCES Categorias(id_categoria)
);

INSERT INTO Libro_Categoria VALUES
(1, 1),
(1, 4),
(2, 2),
(2, 4),
(3, 3),
(4, 1),
(4, 5),
(5, 2);
