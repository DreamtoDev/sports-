CREATE TABLE `giornate` (
  `idgiornate` int NOT NULL AUTO_INCREMENT,
  `descrizione` varchar(45) DEFAULT NULL,
  `tipo` varchar(45) DEFAULT NULL,
  `squadra1` varchar(45) DEFAULT NULL,
  `squadra2` varchar(45) DEFAULT NULL,
  `punteggio` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`idgiornate`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci