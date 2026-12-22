-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: trans_alimbd
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `trans_alimbd`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `trans_alimbd` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `trans_alimbd`;

--
-- Table structure for table `TipoAlimento`
--

DROP TABLE IF EXISTS `TipoAlimento`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `TipoAlimento` (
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
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `TipoAlimento`
--

LOCK TABLES `TipoAlimento` WRITE;
/*!40000 ALTER TABLE `TipoAlimento` DISABLE KEYS */;
INSERT INTO `TipoAlimento` VALUES ('ALM-001','Leche pasteurizada entera','Lcteos','Litro','Lcteos Andinos',1.15,320,1),('ALM-002','Queso fresco artesanal','Lcteos','Kilogramo','Lcteos Andinos',5.40,95,1),('ALM-003','Pechuga de pollo refrigerada','Crnicos','Kilogramo','Avcola del Valle',4.25,180,1),('ALM-004','Carne de res molida','Crnicos','Kilogramo','Frigorfico Sierra',6.80,110,1),('ALM-005','Filete de tilapia fresca','Pescados y mariscos','Kilogramo','Pesquera Pacfico',5.90,140,1),('ALM-006','Arroz blanco de grano largo','Granos y cereales','Quintal','AgroSur',42.00,75,0),('ALM-007','Frjol rojo seco','Granos y cereales','Quintal','AgroSur',68.50,45,0),('ALM-008','Aceite vegetal refinado','Aceites y grasas','Bidn 20L','Olecolas del Norte',28.00,60,0),('ALM-009','Azcar blanca refinada','Abarrotes','Quintal','Ingenio San Carlos',39.20,90,0),('ALM-010','Pulpa de mora congelada','Frutas procesadas','Kilogramo','Frutas del Trpico',3.60,210,1);
/*!40000 ALTER TABLE `TipoAlimento` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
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
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES ('CLI-001','Supermercados La Despensa Ca. Ltda.','1790000001001','Empresa','022000001','compras@ladespensa.ec','Quito',1),('CLI-002','Restaurante El Fogn','1790000002001','Empresa','022000002','gerencia@elfogon.ec','Quito',1),('CLI-003','Mara Fernanda Torres','1710000003001','Persona natural','0997000003','mf.torres@correo.ec','Cumbay',1),('CLI-004','Distribuidora Andina S.A.','1790000004001','Empresa','032000004','pedidos@distandina.ec','Ambato',1),('CLI-005','Hotel Mirador del Valle','1790000005001','Empresa','062000005','compras@miradorvalle.ec','Otavalo',0);
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `conductor`
--

DROP TABLE IF EXISTS `conductor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `conductor` (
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
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `conductor`
--

LOCK TABLES `conductor` WRITE;
/*!40000 ALTER TABLE `conductor` DISABLE KEYS */;
INSERT INTO `conductor` VALUES ('CON-001','Juan Prez Loor','1710000101','0981000001','E',12,'SUP-001',1),('CON-002','Pedro Guamn Tipn','1710000202','0981000002','C',8,'SUP-001',1),('CON-003','Luis Chicaiza Anrango','1710000303','0981000003','E',15,'SUP-002',0),('CON-004','Mario Quishpe Ynez','1710000404','0981000004','D',6,'SUP-002',1),('CON-005','Santiago Ruiz Cabezas','1710000505','0981000005','E',5,'SUP-003',1);
/*!40000 ALTER TABLE `conductor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `envio`
--

DROP TABLE IF EXISTS `envio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `envio` (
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
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `envio`
--

LOCK TABLES `envio` WRITE;
/*!40000 ALTER TABLE `envio` DISABLE KEYS */;
INSERT INTO `envio` VALUES ('ENV-001','2026-12-01','CLI-001','ALM-001',1200.00,'LOC-002','LOC-003','CON-001','SUP-001','TRA-001','Entregado',NULL),('ENV-002','2026-12-02','CLI-002','ALM-003',800.00,'LOC-005','LOC-001','CON-002','SUP-001','TRA-002','Entregado',NULL),('ENV-003','2026-12-05','CLI-001','ALM-006',3000.00,'LOC-004','LOC-001','CON-005','SUP-003','TRA-003','Entregado',NULL),('ENV-004','2026-12-09','CLI-004','ALM-004',5000.00,'LOC-005','LOC-001','CON-004','SUP-002','TRA-005','En ruta',NULL),('ENV-005','2026-12-12','CLI-003','ALM-010',400.00,'LOC-001','LOC-003','CON-001','SUP-001','TRA-001','Aprobado',NULL);
/*!40000 ALTER TABLE `envio` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `local`
--

DROP TABLE IF EXISTS `local`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `local` (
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
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `local`
--

LOCK TABLES `local` WRITE;
/*!40000 ALTER TABLE `local` DISABLE KEYS */;
INSERT INTO `local` VALUES ('LOC-001','Bodega Central Carceln','Bodega','Av. Eloy Alfaro N45-120','Quito','06:00-18:00',50000.00,1),('LOC-002','Fbrica Lcteos Andinos','Fbrica','Panamericana Sur Km 12','Machachi','05:00-17:00',20000.00,1),('LOC-003','Tienda La Despensa Cumbay','Tienda','Av. Interocenica Km 14','Cumbay','08:00-20:00',3000.00,1),('LOC-004','Bodega AgroSur','Bodega','Va a Ambato Km 5','Latacunga','07:00-16:00',80000.00,0),('LOC-005','Frigorfico Sierra','Fbrica','Calle Industrial 45','Santo Domingo','06:00-18:00',30000.00,1);
/*!40000 ALTER TABLE `local` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `supervisorlogistica`
--

DROP TABLE IF EXISTS `supervisorlogistica`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `supervisorlogistica` (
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
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `supervisorlogistica`
--

LOCK TABLES `supervisorlogistica` WRITE;
/*!40000 ALTER TABLE `supervisorlogistica` DISABLE KEYS */;
INSERT INTO `supervisorlogistica` VALUES ('SUP-001','Carlos Andrade Mena','1700000011','0991000001','c.andrade@transalim.ec','Quito Norte','Matutino',1),('SUP-002','Luca Paredes Vaca','1700000022','0991000002','l.paredes@transalim.ec','Quito Sur','Vespertino',1),('SUP-003','Marco Villacs Toapanta','1700000033','0991000003','m.villacis@transalim.ec','Valle de los Chillos','Matutino',1),('SUP-004','Daniela Salazar Cevallos','1700000044','0991000004','d.salazar@transalim.ec','Guayaquil','Nocturno',0),('SUP-005','Andrs Viteri Len','1700000055','0991000005','a.viteri@transalim.ec','Santo Domingo','Matutino',1);
/*!40000 ALTER TABLE `supervisorlogistica` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `transporte`
--

DROP TABLE IF EXISTS `transporte`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `transporte` (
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
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `transporte`
--

LOCK TABLES `transporte` WRITE;
/*!40000 ALTER TABLE `transporte` DISABLE KEYS */;
INSERT INTO `transporte` VALUES ('TRA-001','PBA-1234','Hino','500','Camin refrigerado',6000.00,1,'Disponible'),('TRA-002','PCD-5678','Chevrolet','NPR','Camin refrigerado',4500.00,1,'En ruta'),('TRA-003','PBX-9012','Hino','300','Camin furgn',3500.00,0,'Disponible'),('TRA-004','PDE-3456','Isuzu','FTR','Camin furgn',8000.00,0,'Mantenimiento'),('TRA-005','PAB-7788','Mercedes-Benz','Atego','Camin refrigerado',9000.00,1,'Disponible');
/*!40000 ALTER TABLE `transporte` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'trans_alimbd'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-22  1:50:52
