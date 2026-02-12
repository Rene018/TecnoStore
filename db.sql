DROP DATABASE IF EXISTS tienda_celulares;
CREATE DATABASE tienda_celulares;
USE tienda_celulares;

-- ============================
-- TABLA CLIENTE
-- ============================
CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    identificacion VARCHAR(50) NOT NULL UNIQUE,
    telefono VARCHAR(20) NOT NULL
);

-- ============================
-- TABLA CELULAR
-- ============================
CREATE TABLE celular (
    id INT AUTO_INCREMENT PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    sistema_operativo VARCHAR(50) NOT NULL,
    gama ENUM('BAJA','MEDIA','ALTA') NOT NULL,
    stock INT NOT NULL 
);

-- ============================
-- TABLA VENTA
-- ============================
CREATE TABLE venta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id INT NOT NULL,
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(10,2) DEFAULT 0,

    FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);

-- ============================
-- TABLA ITEM_VENTA
-- ============================
CREATE TABLE item_venta (
    id INT AUTO_INCREMENT PRIMARY KEY,
    venta_id INT NOT NULL,
    celular_id INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) DEFAULT 0,

    FOREIGN KEY (venta_id) REFERENCES venta(id),
    FOREIGN KEY (celular_id) REFERENCES celular(id)
);

-- ============================
-- ÍNDICES
-- ============================
CREATE INDEX idx_cliente_identificacion ON cliente(identificacion);
CREATE INDEX idx_venta_fecha ON venta(fecha);
CREATE INDEX idx_itemventa_venta ON item_venta(venta_id);
CREATE INDEX idx_itemventa_celular ON item_venta(celular_id);

-- ============================
-- TRIGGERS
-- ============================

DELIMITER $$

-- Calcular SUBTOTAL automáticamente
CREATE TRIGGER before_insert_itemventa
BEFORE INSERT ON item_venta
FOR EACH ROW
BEGIN
    SET NEW.subtotal = NEW.cantidad * NEW.precio_unitario;
END$$

-- Actualizar TOTAL después de insertar item
CREATE TRIGGER after_insert_itemventa
AFTER INSERT ON item_venta
FOR EACH ROW
BEGIN
    UPDATE venta
    SET total = (
        SELECT IFNULL(SUM(subtotal),0)
        FROM item_venta
        WHERE venta_id = NEW.venta_id
    )
    WHERE id = NEW.venta_id;
END$$

-- Actualizar TOTAL después de eliminar item
CREATE TRIGGER after_delete_itemventa
AFTER DELETE ON item_venta
FOR EACH ROW
BEGIN
    UPDATE venta
    SET total = (
        SELECT IFNULL(SUM(subtotal),0)
        FROM item_venta
        WHERE venta_id = OLD.venta_id
    )
    WHERE id = OLD.venta_id;
END$$

-- Descontar STOCK al vender
CREATE TRIGGER after_insert_itemventa_stock
AFTER INSERT ON item_venta
FOR EACH ROW
BEGIN
    UPDATE celular
    SET stock = stock - NEW.cantidad
    WHERE id = NEW.celular_id;
END$$

-- Devolver STOCK si se elimina item
CREATE TRIGGER after_delete_itemventa_stock
AFTER DELETE ON item_venta
FOR EACH ROW
BEGIN
    UPDATE celular
    SET stock = stock + OLD.cantidad
    WHERE id = OLD.celular_id;
END$$

DELIMITER ;
