SET NAMES utf8mb4;
CREATE TABLE IF NOT EXISTS `TipoAlimento` (
  `codigo` varchar(10) NOT NULL,
  `nombre` varchar(120) NOT NULL,
  `categoria` varchar(100) NOT NULL,
  `unidadMedida` varchar(50) NOT NULL,
  `proveedor` varchar(120) NOT NULL,
  `precio` decimal(10,2) NOT NULL DEFAULT '0.00',
  `stockDisponible` int NOT NULL DEFAULT '0',
  `requiereRefrigeracion` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
INSERT IGNORE INTO `TipoAlimento` (codigo,nombre,categoria,unidadMedida,proveedor,precio,stockDisponible,requiereRefrigeracion) VALUES
('ALM-001','Leche pasteurizada entera','Lácteos','Litro','Lácteos Andinos',1.15,320,1),
('ALM-002','Queso fresco artesanal','Lácteos','Kilogramo','Lácteos Andinos',5.4,95,1),
('ALM-003','Pechuga de pollo refrigerada','Cárnicos','Kilogramo','Avícola del Valle',4.25,180,1),
('ALM-004','Carne de res molida','Cárnicos','Kilogramo','Frigorífico Sierra',6.8,110,1),
('ALM-005','Filete de tilapia fresca','Pescados y mariscos','Kilogramo','Pesquera Pacífico',5.9,140,1),
('ALM-006','Arroz blanco de grano largo','Granos y cereales','Quintal','AgroSur',42.0,75,0),
('ALM-007','Fréjol rojo seco','Granos y cereales','Quintal','AgroSur',68.5,45,0),
('ALM-008','Aceite vegetal refinado','Aceites y grasas','Bidón 20L','Oleícolas del Norte',28.0,60,0),
('ALM-009','Azúcar blanca refinada','Abarrotes','Quintal','Ingenio San Carlos',39.2,90,0),
('ALM-010','Pulpa de mora congelada','Frutas procesadas','Kilogramo','Frutas del Trópico',3.6,210,1);
CREATE TABLE IF NOT EXISTS `supervisorlogistica` (
  `codigo` varchar(20) NOT NULL,
  `nombre` varchar(120) NOT NULL,
  `cedula` varchar(20) NOT NULL,
  `telefono` varchar(25) DEFAULT NULL,
  `correo` varchar(120) DEFAULT NULL,
  `zonaAsignada` varchar(80) DEFAULT NULL,
  `turno` varchar(30) DEFAULT NULL,
  `activo` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `cedula` (`cedula`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
INSERT IGNORE INTO `supervisorlogistica` (codigo,nombre,cedula,telefono,correo,zonaAsignada,turno,activo) VALUES
('SUP-001','Carlos Andrade Mena','1700000011','0991000001','c.andrade@transalim.ec','Quito Norte','Matutino',1),
('SUP-002','Lucía Paredes Vaca','1700000022','0991000002','l.paredes@transalim.ec','Quito Sur','Vespertino',1),
('SUP-003','Marco Villacís Toapanta','1700000033','0991000003','m.villacis@transalim.ec','Valle de los Chillos','Matutino',1),
('SUP-004','Daniela Salazar Cevallos','1700000044','0991000004','d.salazar@transalim.ec','Guayaquil','Nocturno',0);
CREATE TABLE IF NOT EXISTS `cliente` (
  `codigo` varchar(20) NOT NULL,
  `razonsocial` varchar(150) NOT NULL,
  `ruc` varchar(20) NOT NULL,
  `tipocliente` varchar(40) DEFAULT NULL,
  `telefono` varchar(25) DEFAULT NULL,
  `correo` varchar(120) DEFAULT NULL,
  `ciudad` varchar(80) DEFAULT NULL,
  `activo` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `ruc` (`ruc`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
INSERT IGNORE INTO `cliente` (codigo,razonSocial,ruc,tipoCliente,telefono,correo,ciudad,activo) VALUES
('CLI-001','Supermercados La Despensa Cía. Ltda.','1790000001001','Empresa','022000001','compras@ladespensa.ec','Quito',1),
('CLI-002','Restaurante El Fogón','1790000002001','Empresa','022000002','gerencia@elfogon.ec','Quito',1),
('CLI-003','María Fernanda Torres','1710000003001','Persona natural','0997000003','mf.torres@correo.ec','Cumbayá',1),
('CLI-004','Distribuidora Andina S.A.','1790000004001','Empresa','032000004','pedidos@distandina.ec','Ambato',1),
('CLI-005','Hotel Mirador del Valle','1790000005001','Empresa','062000005','compras@miradorvalle.ec','Otavalo',0);
CREATE TABLE IF NOT EXISTS `local` (
  `codigo` varchar(20) NOT NULL,
  `nombre` varchar(120) NOT NULL,
  `tipo` varchar(40) DEFAULT NULL,
  `direccion` varchar(180) NOT NULL,
  `ciudad` varchar(80) NOT NULL,
  `horarioatencion` varchar(80) DEFAULT NULL,
  `capacidadkg` decimal(12,2) NOT NULL DEFAULT '0.00',
  `tienecamarafria` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`codigo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
INSERT IGNORE INTO `local` (codigo,nombre,tipo,direccion,ciudad,horarioAtencion,capacidadKg,tieneCamaraFria) VALUES
('LOC-001','Bodega Central Carcelén','Bodega','Av. Eloy Alfaro N45-120','Quito','06:00-18:00',50000,1),
('LOC-002','Fábrica Lácteos Andinos','Fábrica','Panamericana Sur Km 12','Machachi','05:00-17:00',20000,1),
('LOC-003','Tienda La Despensa Cumbayá','Tienda','Av. Interoceánica Km 14','Cumbayá','08:00-20:00',3000,1),
('LOC-004','Bodega AgroSur','Bodega','Vía a Ambato Km 5','Latacunga','07:00-16:00',80000,0),
('LOC-005','Frigorífico Sierra','Fábrica','Calle Industrial 45','Santo Domingo','06:00-18:00',30000,1),
('LOC-006','Local El Fogón La Floresta','Tienda','Calle Andalucía N24-150','Quito','10:00-22:00',800,1);
CREATE TABLE IF NOT EXISTS `conductor` (
  `codigo` varchar(20) NOT NULL,
  `nombre` varchar(120) NOT NULL,
  `cedula` varchar(20) NOT NULL,
  `telefono` varchar(25) DEFAULT NULL,
  `tipolicencia` varchar(20) NOT NULL,
  `aniosexperiencia` int NOT NULL DEFAULT '0',
  `codigosupervisor` varchar(20) DEFAULT NULL,
  `disponible` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `cedula` (`cedula`),
  KEY `fk_conductor_supervisor` (`codigosupervisor`),
  CONSTRAINT `fk_conductor_supervisor` FOREIGN KEY (`codigosupervisor`) REFERENCES `supervisorlogistica` (`codigo`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
INSERT IGNORE INTO `conductor` (codigo,nombre,cedula,telefono,tipoLicencia,aniosExperiencia,codigoSupervisor,disponible) VALUES
('CON-001','Juan Pérez Loor','1710000101','0981000001','E',12,'SUP-001',1),
('CON-002','Pedro Guamán Tipán','1710000202','0981000002','C',8,'SUP-001',1),
('CON-003','Luis Chicaiza Anrango','1710000303','0981000003','E',15,'SUP-002',0),
('CON-004','Mario Quishpe Yánez','1710000404','0981000004','D',6,'SUP-002',1),
('CON-005','Santiago Ruiz Cabezas','1710000505','0981000005','E',5,'SUP-003',1),
('CON-006','Diego Narváez Pozo','1710000606','0981000006','C',3,'SUP-002',1);
CREATE TABLE IF NOT EXISTS `transporte` (
  `codigo` varchar(20) NOT NULL,
  `placa` varchar(20) NOT NULL,
  `marca` varchar(60) DEFAULT NULL,
  `modelo` varchar(60) DEFAULT NULL,
  `tipovehiculo` varchar(50) DEFAULT NULL,
  `capacidadkg` decimal(12,2) NOT NULL DEFAULT '0.00',
  `tienefrio` tinyint(1) NOT NULL DEFAULT '0',
  `estado` varchar(30) NOT NULL DEFAULT 'DISPONIBLE',
  PRIMARY KEY (`codigo`),
  UNIQUE KEY `placa` (`placa`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
INSERT IGNORE INTO `transporte` (codigo,placa,marca,modelo,tipoVehiculo,capacidadKg,tieneFrio,estado) VALUES
('TRA-001','PBA-1234','Hino','500','Camión refrigerado',6000.0,1,'Disponible'),
('TRA-002','PCD-5678','Chevrolet','NPR','Camión refrigerado',4500.0,1,'En ruta'),
('TRA-003','PBX-9012','Hino','300','Camión furgón',3500.0,0,'Disponible'),
('TRA-004','PDE-3456','Isuzu','FTR','Camión furgón',8000.0,0,'Mantenimiento'),
('TRA-005','PAB-7788','Mercedes-Benz','Atego','Camión refrigerado',9000.0,1,'Disponible');
CREATE TABLE IF NOT EXISTS `envio` (
  `codigo` varchar(20) NOT NULL,
  `fecha` varchar(40) NOT NULL,
  `codigocliente` varchar(20) NOT NULL,
  `codigoalimento` varchar(20) NOT NULL,
  `cantidadkg` decimal(12,2) NOT NULL,
  `codigoorigen` varchar(20) NOT NULL,
  `codigodestino` varchar(20) NOT NULL,
  `codigoconductor` varchar(20) DEFAULT NULL,
  `codigosupervisor` varchar(20) DEFAULT NULL,
  `codigotransporte` varchar(20) DEFAULT NULL,
  `estado` varchar(30) NOT NULL DEFAULT 'PROGRAMADO',
  `cadenafriook` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`codigo`),
  KEY `fk_envio_cliente` (`codigocliente`),
  KEY `fk_envio_alimento` (`codigoalimento`),
  KEY `fk_envio_origen` (`codigoorigen`),
  KEY `fk_envio_destino` (`codigodestino`),
  KEY `fk_envio_conductor` (`codigoconductor`),
  KEY `fk_envio_supervisor` (`codigosupervisor`),
  KEY `fk_envio_transporte` (`codigotransporte`),
  CONSTRAINT `fk_envio_alimento` FOREIGN KEY (`codigoalimento`) REFERENCES `TipoAlimento` (`codigo`) ON UPDATE CASCADE,
  CONSTRAINT `fk_envio_cliente` FOREIGN KEY (`codigocliente`) REFERENCES `cliente` (`codigo`) ON UPDATE CASCADE,
  CONSTRAINT `fk_envio_conductor` FOREIGN KEY (`codigoconductor`) REFERENCES `conductor` (`codigo`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_envio_destino` FOREIGN KEY (`codigodestino`) REFERENCES `local` (`codigo`) ON UPDATE CASCADE,
  CONSTRAINT `fk_envio_origen` FOREIGN KEY (`codigoorigen`) REFERENCES `local` (`codigo`) ON UPDATE CASCADE,
  CONSTRAINT `fk_envio_supervisor` FOREIGN KEY (`codigosupervisor`) REFERENCES `supervisorlogistica` (`codigo`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_envio_transporte` FOREIGN KEY (`codigotransporte`) REFERENCES `transporte` (`codigo`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
INSERT IGNORE INTO `envio` (codigo,fecha,codigoCliente,codigoConductor,codigoSupervisor,codigoTransporte,codigoAlimento,codigoOrigen,codigoDestino,cantidadKg,estado) VALUES
('ENV-001','2026-12-01','CLI-001','CON-001','SUP-001','TRA-001','ALM-001','LOC-002','LOC-003',1200.0,'Entregado'),
('ENV-002','2026-12-02','CLI-002','CON-002','SUP-001','TRA-002','ALM-003','LOC-005','LOC-006',800.0,'Entregado'),
('ENV-003','2026-12-05','CLI-001','CON-005','SUP-003','TRA-003','ALM-006','LOC-004','LOC-001',3000.0,'Entregado'),
('ENV-004','2026-12-09','CLI-004','CON-006','SUP-002','TRA-005','ALM-004','LOC-005','LOC-001',5000.0,'En ruta'),
('ENV-005','2026-12-12','CLI-003','CON-001','SUP-001','TRA-001','ALM-010','LOC-001','LOC-003',400.0,'Aprobado'),
('ENV-006','2026-12-15','CLI-001','CON-002','SUP-001','TRA-003','ALM-002','LOC-002','LOC-003',300.0,'Pendiente'),
('ENV-007','2026-12-17','CLI-004','CON-005','SUP-003','TRA-003','ALM-008','LOC-004','LOC-001',2000.0,'Pendiente');
INSERT IGNORE INTO `supervisorlogistica` VALUES ('SUP-005','Andrés Viteri León','1700000055','0991000005','a.viteri@transalim.ec','Santo Domingo','Matutino',1);
