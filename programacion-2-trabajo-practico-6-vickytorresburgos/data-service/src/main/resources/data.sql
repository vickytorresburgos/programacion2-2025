-- Los IDs explícitos son necesarios para garantizar las Claves Foráneas (FK)
-- sean correctas en un script de sembrado (seeding).

-- 1. Insertar Categorías
INSERT INTO categorias (id, nombre, descripcion) VALUES (1, 'Electronica', 'Dispositivos y accesorios electrónicos');
INSERT INTO categorias (id, nombre, descripcion) VALUES (2, 'Hogar', 'Artículos para el hogar');

-- 2. Insertar Productos
INSERT INTO productos (id, nombre, descripcion, precio, categoria_id) VALUES (1, 'Monitor Curvo', 'Monitor 4K OLED', 550.00, 1);
INSERT INTO productos (id, nombre, descripcion, precio, categoria_id) VALUES (2, 'Teclado Mecánico', 'Teclado RGB', 120.50, 1);

-- 3. Insertar Inventario
INSERT INTO inventario (id, producto_id, cantidad, stock_minimo, fecha_actualizacion)
VALUES (1, 1, 50, 5, NOW());
INSERT INTO inventario (id, producto_id, cantidad, stock_minimo, fecha_actualizacion)
VALUES (2, 2, 100, 10, NOW());

ALTER TABLE categorias ALTER COLUMN id RESTART WITH 3;
ALTER TABLE productos ALTER COLUMN id RESTART WITH 3;
ALTER TABLE inventario ALTER COLUMN id RESTART WITH 3;