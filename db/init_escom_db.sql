CREATE DATABASE IF NOT EXISTS escom_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE escom_db;

-- ========================
-- TABLA CATEGORIA
-- ========================
CREATE TABLE IF NOT EXISTS categoria (
                                         id INT AUTO_INCREMENT PRIMARY KEY,
                                         nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

DELIMITER $$
CREATE PROCEDURE sp_insert_categoria(IN p_nombre VARCHAR(100), IN p_descripcion TEXT)
BEGIN
INSERT INTO categoria(nombre, descripcion) VALUES (p_nombre, p_descripcion);
SELECT LAST_INSERT_ID() AS nuevo_id;
END$$

CREATE PROCEDURE sp_update_categoria(IN p_id INT, IN p_nombre VARCHAR(100), IN p_descripcion TEXT)
BEGIN
UPDATE categoria SET nombre = p_nombre, descripcion = p_descripcion WHERE id = p_id;
SELECT ROW_COUNT() AS filas_afectadas;
END$$

CREATE PROCEDURE sp_delete_categoria(IN p_id INT)
BEGIN
DELETE FROM categoria WHERE id = p_id;
SELECT ROW_COUNT() AS filas_afectadas;
END$$

CREATE PROCEDURE sp_get_categoria_by_id(IN p_id INT)
BEGIN
SELECT * FROM categoria WHERE id = p_id;
END$$

CREATE PROCEDURE sp_get_all_categorias()
BEGIN
SELECT * FROM categoria ORDER BY id;
END$$
DELIMITER ;

-- ========================
-- TABLA EVENTO
-- ========================
CREATE TABLE IF NOT EXISTS evento (
                                      id INT AUTO_INCREMENT PRIMARY KEY,
                                      nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    fecha DATE NOT NULL,
    categoria_id INT NOT NULL,
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
    );

DELIMITER $$
CREATE PROCEDURE sp_insert_evento(
    IN p_nombre VARCHAR(100),
    IN p_descripcion TEXT,
    IN p_fecha DATE,
    IN p_categoria_id INT
)
BEGIN
INSERT INTO evento(nombre, descripcion, fecha, categoria_id)
VALUES (p_nombre, p_descripcion, p_fecha, p_categoria_id);
SELECT LAST_INSERT_ID() AS nuevo_id;
END$$

CREATE PROCEDURE sp_update_evento(
    IN p_id INT,
    IN p_nombre VARCHAR(100),
    IN p_descripcion TEXT,
    IN p_fecha DATE,
    IN p_categoria_id INT
)
BEGIN
UPDATE evento
SET nombre = p_nombre, descripcion = p_descripcion, fecha = p_fecha, categoria_id = p_categoria_id
WHERE id = p_id;
SELECT ROW_COUNT() AS filas_afectadas;
END$$

CREATE PROCEDURE sp_delete_evento(IN p_id INT)
BEGIN
DELETE FROM evento WHERE id = p_id;
SELECT ROW_COUNT() AS filas_afectadas;
END$$

CREATE PROCEDURE sp_get_evento_by_id(IN p_id INT)
BEGIN
SELECT * FROM evento WHERE id = p_id;
END$$

CREATE PROCEDURE sp_get_all_eventos()
BEGIN
SELECT e.id, e.nombre, e.descripcion, e.fecha, e.categoria_id, c.nombre AS categoria_nombre
FROM evento e
         INNER JOIN categoria c ON e.categoria_id = c.id
ORDER BY e.id;
END$$
DELIMITER ;
