CREATE TABLE `formazioni` (
  `idformazioni` int NOT NULL AUTO_INCREMENT,
  `idsquadre` int DEFAULT NULL,
  `iduser` int DEFAULT NULL,
  `idcalciatore1` int DEFAULT NULL,
  `idcalciatore2` int DEFAULT NULL,
  `idcalciatore3` int DEFAULT NULL,
  `idcalciatore4` int DEFAULT NULL,
  `idcalciatore5` int DEFAULT NULL,
  `idcalciatore6` int DEFAULT NULL,
  `idcalciatore7` int DEFAULT NULL,
  `idcalciatore8` int DEFAULT NULL,
  `idcalciatore9` int DEFAULT NULL,
  `idcalciatore10` int DEFAULT NULL,
  `idcalciatore11` int DEFAULT NULL,
  `idpanchina1` int DEFAULT NULL,
  `idpanchina2` int DEFAULT NULL,
  `idpanchina3` int DEFAULT NULL,
  `idpanchina4` int DEFAULT NULL,
  `idpanchina5` int DEFAULT NULL,
  `idpanchina6` int DEFAULT NULL,
  `idpanchina7` int DEFAULT NULL,
  `idpanchina8` int DEFAULT NULL,
  `idgiornate` int DEFAULT NULL,
  PRIMARY KEY (`idformazioni`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

ALTER TABLE `formazioni` 
ADD COLUMN `idcapitano` INT(11) NULL AFTER `idgiornate`,
ADD COLUMN `modulo` VARCHAR(45) NULL AFTER `idcapitano`;