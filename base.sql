-- Base de données pour le projet Gestion des patients
-- Compatible avec XAMPP / MariaDB / MySQL

CREATE DATABASE IF NOT EXISTS gestion_patient
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE gestion_patient;

DROP TABLE IF EXISTS patient;

CREATE TABLE patient (
    id BIGINT NOT NULL AUTO_INCREMENT,
    date_naissance DATE DEFAULT NULL,
    email VARCHAR(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
    nom VARCHAR(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
    prenom VARCHAR(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
    sexe VARCHAR(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
    telephone VARCHAR(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

INSERT INTO patient (id, nom, prenom, date_naissance, sexe, telephone, email) VALUES
(1, 'Rakoto', 'Hery Modifie', '1995-04-12', 'Homme', '0340000001', 'hery@example.com'),
(2, 'Rasoanaivo', 'Mia', '1998-08-21', 'Femme', '0340000002', 'mia@example.com'),
(3, 'Test', 'Patient', '2000-01-01', 'Femme', '0340000003', 'test@example.com');

ALTER TABLE patient AUTO_INCREMENT = 4;
