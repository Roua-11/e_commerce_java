-- ════════════════════════════════════════════════════════════
--  Script SQL complet — E-Commerce Manager
--  Base de données : ecommerce_db
-- ════════════════════════════════════════════════════════════

CREATE DATABASE IF NOT EXISTS ecommerce_db
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ecommerce_db;

-- ── Table user (authentification) ──────────────────────────
CREATE TABLE IF NOT EXISTS user (
    id       INT          AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- ── Table product ───────────────────────────────────────────
CREATE TABLE IF NOT EXISTS product (
    id       INT          AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(200) NOT NULL,
    price    DOUBLE       NOT NULL DEFAULT 0,
    quantity INT          NOT NULL DEFAULT 0
);

-- ── Table cart ──────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS cart (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity   INT NOT NULL DEFAULT 1,
    FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE
);

-- ── Table livraison ─────────────────────────────────────────
CREATE TABLE IF NOT EXISTS livraison (
    id             INT          AUTO_INCREMENT PRIMARY KEY,
    produit        VARCHAR(255) NOT NULL,
    date_livraison DATE         NOT NULL,
    statut         VARCHAR(50)  NOT NULL DEFAULT 'En cours'
    -- Statuts : 'En cours', 'Livrable', 'Livrée'
);

-- ── Table paiement ──────────────────────────────────────────
CREATE TABLE IF NOT EXISTS paiement (
    id            INT          AUTO_INCREMENT PRIMARY KEY,
    montant       DOUBLE       NOT NULL,
    methode       VARCHAR(50)  NOT NULL DEFAULT 'Carte',
    statut        VARCHAR(50)  NOT NULL DEFAULT 'En attente',
    date_paiement DATE         NOT NULL
    -- Statuts : 'En attente', 'Validé', 'Refusé'
);

-- ── Données initiales ────────────────────────────────────────
-- Compte admin par défaut (password: admin123)
INSERT IGNORE INTO user (username, password)
VALUES ('admin', 'admin123');

-- Produits de démonstration
INSERT IGNORE INTO product (id, name, price, quantity) VALUES
(1, 'Laptop Pro 15"',        1299.99, 10),
(2, 'Souris Ergonomique',      49.99, 50),
(3, 'Clavier Mécanique RGB',   89.99, 30),
(4, 'Écran 4K 27"',           449.99, 8),
(5, 'Casque Bluetooth',        79.99, 25);

-- Livraisons de démonstration
INSERT IGNORE INTO livraison (produit, date_livraison, statut) VALUES
('Laptop Pro 15"',      DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'Livrable'),
('Souris Ergonomique',  DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'En cours'),
('Clavier Mécanique',   CURDATE(),                           'En cours'),
('Écran 4K 27"',        DATE_SUB(CURDATE(), INTERVAL 10 DAY),'Livrée');
