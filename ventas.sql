-- Script de creación de la base de datos "ventas" y la tabla "clientes",
-- más los stored procedures usados por el DAO para agregar, actualizar y eliminar.
-- Ejecutar completo en phpMyAdmin (pestaña SQL) o con: mysql -u root -p < ventas.sql

CREATE DATABASE IF NOT EXISTS ventas;
USE ventas;

CREATE TABLE IF NOT EXISTS clientes (
    codigo          VARCHAR(15)  NOT NULL PRIMARY KEY,
    nombre          VARCHAR(60)  NOT NULL,
    apellido        VARCHAR(60)  NOT NULL,
    email           VARCHAR(100),
    telefono        VARCHAR(20),
    fecha_registro  DATE         NOT NULL
);

DELIMITER $$

CREATE PROCEDURE sp_insertar_cliente(
    IN p_codigo   VARCHAR(15),
    IN p_nombre   VARCHAR(60),
    IN p_apellido VARCHAR(60),
    IN p_email    VARCHAR(100),
    IN p_telefono VARCHAR(20)
)
BEGIN
    INSERT INTO clientes (codigo, nombre, apellido, email, telefono, fecha_registro)
    VALUES (p_codigo, p_nombre, p_apellido, p_email, p_telefono, CURDATE());
END$$

CREATE PROCEDURE sp_actualizar_cliente(
    IN p_codigo   VARCHAR(15),
    IN p_nombre   VARCHAR(60),
    IN p_apellido VARCHAR(60),
    IN p_email    VARCHAR(100),
    IN p_telefono VARCHAR(20)
)
BEGIN
    UPDATE clientes
       SET nombre = p_nombre,
           apellido = p_apellido,
           email = p_email,
           telefono = p_telefono
     WHERE codigo = p_codigo;
END$$

CREATE PROCEDURE sp_eliminar_cliente(
    IN p_codigo VARCHAR(15)
)
BEGIN
    DELETE FROM clientes WHERE codigo = p_codigo;
END$$

DELIMITER ;
