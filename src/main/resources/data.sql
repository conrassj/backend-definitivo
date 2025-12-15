-- =========================================
-- 1) USUARIOS
-- =========================================
INSERT INTO usuario (
  username, password, email, nombre, apellido, telefono,
  fecha_nacimiento, pais, provincia, localidad, tipo_usuario, fecha_creacion
) VALUES
('anfitrion1','123456','host1@openlodge.test','Ana','Garcia','351-555-0001', DATE '1990-05-10','Argentina','Cordoba','Cordoba','Anfitrion', NOW()),
('anfitrion2','123456','host2@openlodge.test','Luis','Perez','351-555-0002', DATE '1995-08-20','Argentina','Cordoba','Cordoba','Anfitrion', NOW()),
('huesped2','123456','guest2@openlodge.test','Maria','Lopez','351-555-0003', DATE '1992-03-15','Argentina','Cordoba','Cordoba','Huesped', NOW());
-- =========================================
-- 2) HOSPEDAJES
-- (campos según tu entity actual)
-- nombre, descripcion, capacidad_maxima, direccion, imagen,
-- precio_por_noche, tipo_hospedaje, admite_mascotas, ciudad, pais
-- =========================================
INSERT INTO hospedaje (
  nombre, descripcion, capacidad_maxima, direccion, imagen,
  precio_por_noche, tipo_hospedaje, admite_mascotas, ciudad, pais,
  fecha_creacion, id_usuario
) VALUES
('Depto Centro','Monoambiente centrico',2,'Av. Siempre Viva 123','https://img/1.jpg',25000.00,'Departamento',0,'Cordoba','Argentina',NOW(), 1),
('Casa Serrana','Casa con patio y parrilla',5,'Belgrano 450','https://img/2.jpg',40000.00,'Casa',1,'La Falda','Argentina',NOW(), 2),

('Cabania del Lago','Cabania acogedora con vista al lago y chimenea. Ideal para escapadas romanticas.',3,'Ruta 5 km 12, Los Molinos','https://picsum.photos/id/1018/400/300',38000.00,'Cabania',1,'Villa General Belgrano','Argentina',NOW(), 1),
('Hostel Urbano','Habitaciones compartidas y privadas, ubicacion centrica y desayuno incluido.',10,'San Martin 560','https://picsum.photos/id/1025/400/300',12000.00,'Hostel',0,'Mendoza','Argentina',NOW(), 2),

('Casa del Mar','Casa frente al mar con terraza y parrilla. Ideal para familias.',6,'Calle 8 Nro 234','https://picsum.photos/id/1016/400/300',60000.00,'Casa',1,'Mar del Plata','Argentina',NOW(), 1),
('Estancia San Javier','Casa rural con piscina y desayuno casero incluido.',8,'Ruta Provincial 228, km 6','https://picsum.photos/id/1020/400/300',70000.00,'Estancia',1,'San Javier','Argentina',NOW(), 2),

('Loft Palermo','Loft moderno y luminoso, cerca de bares y parques.',2,'Cabrera 4200','https://picsum.photos/id/1003/400/300',45000.00,'Departamento',0,'Buenos Aires','Argentina',NOW(), 1),
('Cabanias del Bosque','Conjunto de cabanias rusticas rodeadas de arboles. Con asador.',4,'Camino al Dique, km 3','https://picsum.photos/id/1011/400/300',30000.00,'Cabania',1,'La Cumbrecita','Argentina',NOW(), 2),

('Posada del Valle','Posada con pileta y restaurante propio. Habitaciones con vista.',5,'Av. Las Sierras 999','https://picsum.photos/id/1019/400/300',50000.00,'Posada',1,'Villa Carlos Paz','Argentina',NOW(), 1),
('Casa Colonial','Casa antigua restaurada en centro historico, con patio interno.',4,'9 de Julio 215','https://picsum.photos/id/1008/400/300',42000.00,'Casa',0,'Salta','Argentina',NOW(), 2);

-- =========================================
-- 3) RESERVAS
-- =========================================

INSERT INTO
    reserva (
        id_usuario,
        id_hospedaje,
        fecha_check_in,
        fecha_check_out,
        cant_ninos,
        cant_adultos,
        cant_bebes,
        cant_mascotas,
        importe_total,
        fecha_creacion
    )
VALUES (
        3,
        1,
        DATE '2025-11-05',
        DATE '2025-11-08',
        0,
        2,
        0,
        0,
        75000.00,
        NOW()
    );

