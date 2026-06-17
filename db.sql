CREATE DATABASE IF NOT EXISTS `ufc_app` /*!40100 DEFAULT CHARACTER SET utf8mb3 COLLATE utf8mb3_unicode_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `ufc_app`;

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

DROP TABLE IF EXISTS `ticket`;
DROP TABLE IF EXISTS `ufc_event`;
DROP TABLE IF EXISTS `venue`;

CREATE TABLE `venue` (
  `venue_id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(120) COLLATE utf8mb3_unicode_ci NOT NULL,
  `city` varchar(80) COLLATE utf8mb3_unicode_ci NOT NULL,
  `country` varchar(80) COLLATE utf8mb3_unicode_ci NOT NULL,
  `address` varchar(180) COLLATE utf8mb3_unicode_ci NOT NULL,
  `capacity` int unsigned NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT NULL,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`venue_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_unicode_ci;

LOCK TABLES `venue` WRITE;
/*!40000 ALTER TABLE `venue` DISABLE KEYS */;
INSERT INTO `venue` VALUES
(1,'T-Mobile Arena','Las Vegas','United States','3780 Las Vegas Blvd S',20000,'2026-06-08 12:00:00',NULL,NULL),
(2,'Qudos Bank Arena','Sydney','Australia','Olympic Blvd, Sydney Olympic Park',21000,'2026-06-08 12:00:00',NULL,NULL),
(3,'The O2','London','England','Peninsula Square',20000,'2026-06-08 12:00:00',NULL,NULL),
(4,'Kaseya Center','Miami','United States','601 Biscayne Blvd',19600,'2026-06-08 12:00:00',NULL,NULL),
(5,'Prudential Center','Newark','United States','25 Lafayette St',16514,'2026-06-08 12:00:00',NULL,NULL);
/*!40000 ALTER TABLE `venue` ENABLE KEYS */;
UNLOCK TABLES;

CREATE TABLE `ufc_event` (
  `event_id` int unsigned NOT NULL AUTO_INCREMENT,
  `venue_id` int unsigned NOT NULL,
  `title` varchar(120) COLLATE utf8mb3_unicode_ci NOT NULL,
  `headline_fight` varchar(120) COLLATE utf8mb3_unicode_ci NOT NULL,
  `weight_class` varchar(80) COLLATE utf8mb3_unicode_ci NOT NULL,
  `event_date` datetime NOT NULL,
  `image_url` text COLLATE utf8mb3_unicode_ci,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` datetime DEFAULT NULL,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`event_id`),
  KEY `fk_event_venue_idx` (`venue_id`),
  CONSTRAINT `fk_event_venue` FOREIGN KEY (`venue_id`) REFERENCES `venue` (`venue_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_unicode_ci;

LOCK TABLES `ufc_event` WRITE;
/*!40000 ALTER TABLE `ufc_event` DISABLE KEYS */;
INSERT INTO `ufc_event` VALUES
(1,1,'UFC 324: Gaethje vs Pimblett','Justin Gaethje vs Paddy Pimblett','Interim Lightweight Title','2026-01-24 21:00:00','https://images.unsplash.com/photo-1549719386-74dfcbf7dbed?auto=format&fit=crop&w=1200&q=80','2026-06-08 12:00:00',NULL,NULL),
(2,2,'UFC 325: Volkanovski vs Lopes 2','Alexander Volkanovski vs Diego Lopes','Featherweight Title','2026-02-01 13:00:00','https://images.unsplash.com/photo-1517438322307-e67111335449?auto=format&fit=crop&w=1200&q=80','2026-06-08 12:00:00',NULL,NULL),
(3,3,'UFC Fight Night: Evloev vs Murphy','Movsar Evloev vs Lerone Murphy','Featherweight Main Event','2026-03-21 20:00:00','https://images.unsplash.com/photo-1574680178050-55c6a6a96e0a?auto=format&fit=crop&w=1200&q=80','2026-06-08 12:00:00',NULL,NULL),
(4,4,'UFC 327: Prochazka vs Ulberg','Jiri Prochazka vs Carlos Ulberg','Light Heavyweight Title','2026-04-11 21:00:00','https://images.unsplash.com/photo-1533681904393-9ab6eee7e408?auto=format&fit=crop&w=1200&q=80','2026-06-08 12:00:00',NULL,NULL),
(5,5,'UFC 328: Chimaev vs Strickland','Khamzat Chimaev vs Sean Strickland','Middleweight Title','2026-05-09 21:00:00','https://images.unsplash.com/photo-1591117207239-788bf8de6c3b?auto=format&fit=crop&w=1200&q=80','2026-06-08 12:00:00',NULL,NULL),
(6,1,'UFC 329: McGregor vs Holloway 2','Conor McGregor vs Max Holloway','Welterweight Main Event','2026-07-11 21:00:00','https://images.unsplash.com/photo-1599058917212-d750089bc07e?auto=format&fit=crop&w=1200&q=80','2026-06-08 12:00:00',NULL,NULL);
/*!40000 ALTER TABLE `ufc_event` ENABLE KEYS */;
UNLOCK TABLES;

CREATE TABLE `ticket` (
  `ticket_id` int unsigned NOT NULL AUTO_INCREMENT,
  `event_id` int unsigned NOT NULL,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `paid_at` datetime DEFAULT NULL,
  `deleted_at` datetime DEFAULT NULL,
  PRIMARY KEY (`ticket_id`),
  KEY `fk_ticket_event_idx` (`event_id`),
  CONSTRAINT `fk_ticket_event` FOREIGN KEY (`event_id`) REFERENCES `ufc_event` (`event_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_unicode_ci;

LOCK TABLES `ticket` WRITE;
/*!40000 ALTER TABLE `ticket` DISABLE KEYS */;
INSERT INTO `ticket` VALUES
(1,1,'2026-06-08 12:05:00',NULL,NULL),
(2,4,'2026-06-08 12:07:00','2026-06-08 12:15:00',NULL),
(3,6,'2026-06-08 12:10:00',NULL,NULL);
/*!40000 ALTER TABLE `ticket` ENABLE KEYS */;
UNLOCK TABLES;

/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;
/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
