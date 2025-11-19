-- phpMyAdmin SQL Dump
-- version 5.1.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Creato il: Apr 27, 2022 alle 20:20
-- Versione del server: 10.6.7-MariaDB
-- Versione PHP: 7.3.0

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `fantacalcio`
--

-- --------------------------------------------------------

--
-- Struttura della tabella `tec_config`
--

CREATE TABLE `tec_config` (
  `idtec_config` int(11) NOT NULL,
  `key` varchar(45) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `value` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL CHECK (json_valid(`value`))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dump dei dati per la tabella `tec_config`
--

INSERT INTO `tec_config` (`idtec_config`, `key`, `value`) VALUES
(1, 'template', '{\"title\": \"Il mio fantacalcio\", \"subtitle\": \"Il mio sito di fantacalcio\", \"logoType\": \"image\", \"logoPath\": \"assets/images/logo.png\", \"logoAlt\": \"\", \"metaDescription\": \"Il mio sito di fantacalcio in Angular\"}');

--
-- Trigger `tec_config`
--
DELIMITER $$
CREATE TRIGGER `validJSON` BEFORE INSERT ON `tec_config` FOR EACH ROW BEGIN
	DECLARE valid INTEGER;
	
    SELECT JSON_VALID(NEW.value) INTO valid;
    
    if valid IS NULL THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = '10000 - Empty JSON';
	END IF;
	
    IF valid = 0 THEN
		SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = '10001 - Invalid JSON';
	END IF;
END
$$
DELIMITER ;

--
-- Indici per le tabelle scaricate
--

--
-- Indici per le tabelle `tec_config`
--
ALTER TABLE `tec_config`
  ADD PRIMARY KEY (`idtec_config`);

--
-- AUTO_INCREMENT per le tabelle scaricate
--

--
-- AUTO_INCREMENT per la tabella `tec_config`
--
ALTER TABLE `tec_config`
  MODIFY `idtec_config` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
