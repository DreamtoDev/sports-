SELECT * FROM fantacalcio.classificagenerale;CREATE TABLE `classifica` (
  `idclassifica` int NOT NULL,
  `idgiornate` int DEFAULT NULL,
  `punteggio` int DEFAULT NULL,
  `idsquadre` int DEFAULT NULL,
  PRIMARY KEY (`idclassifica`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `roles` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `squadre` (
  `idsquadre` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(45) DEFAULT NULL,
  `iduser` varchar(45) DEFAULT NULL,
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
  `idcalciatore12` int DEFAULT NULL,
  `idcalciatore13` int DEFAULT NULL,
  `idcalciatore14` int DEFAULT NULL,
  `idcalciatore15` int DEFAULT NULL,
  `idcalciatore16` int DEFAULT NULL,
  `idcalciatore17` int DEFAULT NULL,
  `idcalciatore18` int DEFAULT NULL,
  `idcalciatore19` int DEFAULT NULL,
  `idcalciatore20` int DEFAULT NULL,
  `idcalciatore21` int DEFAULT NULL,
  `idcalciatore22` int DEFAULT NULL,
  `idcalciatore23` int DEFAULT NULL,
  `idcalciatore24` int DEFAULT NULL,
  `idcalciatore25` int DEFAULT NULL,
  PRIMARY KEY (`idsquadre`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `user_roles` (
  `user_id` bigint DEFAULT NULL,
  `role_id` int DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(50) DEFAULT NULL,
  `password` varchar(120) DEFAULT NULL,
  `username` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `utente` (
  `idutente` int NOT NULL AUTO_INCREMENT,
  `nome` varchar(45) DEFAULT NULL,
  `cognome` varchar(45) DEFAULT NULL,
  `email` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`idutente`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
