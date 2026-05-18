-- ════════════════════════════════════════════════════════════════════
--  E-Commerce Manager — Script SQL Complet
--  Base de données : ecommerce_db
--  Compatible avec les DAOs Java du projet
-- ════════════════════════════════════════════════════════════════════

CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

-- ── Table : user ─────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS user (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- ── Table : product ───────────────────────────────────────────────────
--   (utilisée par ProductDAOImpl et CartDAOImpl)
CREATE TABLE IF NOT EXISTS product (
    id       INT PRIMARY KEY AUTO_INCREMENT,
    name     VARCHAR(100) NOT NULL,
    price    DOUBLE       NOT NULL DEFAULT 0.0,
    quantity INT          NOT NULL DEFAULT 0
);

-- ── Table : cart ──────────────────────────────────────────────────────
--   (utilisée par CartDAOImpl)
CREATE TABLE IF NOT EXISTS cart (
    id         INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    quantity   INT NOT NULL DEFAULT 1,
    FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE
);

-- ── Table : livraison ─────────────────────────────────────────────────
--   statuts possibles : 'En cours', 'Livrable', 'Livrée'
CREATE TABLE IF NOT EXISTS livraison (
    id             INT PRIMARY KEY AUTO_INCREMENT,
    produit        VARCHAR(255) NOT NULL,
    date_livraison DATE         NOT NULL,
    statut         VARCHAR(50)  NOT NULL DEFAULT 'En cours'
);

-- ── Table : orders (référence d'origine) ──────────────────────────────
CREATE TABLE IF NOT EXISTS orders (
    id         INT PRIMARY KEY AUTO_INCREMENT,
    user_id    INT,
    total      DOUBLE,
    status     VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES user(id)
);

-- ── Table : payments ──────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS payments (
    id        INT PRIMARY KEY AUTO_INCREMENT,
    order_id  INT,
    method    VARCHAR(50),
    validated BOOLEAN,
    FOREIGN KEY (order_id) REFERENCES orders(id)
);

-- ── Table : paiement (simulation) ─────────────────────────────────────
CREATE TABLE IF NOT EXISTS paiement (
    id            INT PRIMARY KEY AUTO_INCREMENT,
    montant       DOUBLE       NOT NULL,
    methode       VARCHAR(50)  NOT NULL DEFAULT 'Carte',
    statut        VARCHAR(50)  NOT NULL DEFAULT 'En attente',
    date_paiement DATE         NOT NULL
);

-- ════════════════════════════════════════════════════════════════════
--  Données initiales
-- ════════════════════════════════════════════════════════════════════

-- Admin par défaut (username: admin, password: 1234)
INSERT IGNORE INTO user (username, password) VALUES ('admin', '1234');

-- Produits de démonstration
INSERT IGNORE INTO product (id, name, price, quantity) VALUES
(1, 'Laptop Dell XPS 15',       2499.99, 12),
(2, 'Souris Logitech MX Master',  89.99, 45),
(3, 'Clavier Mécanique Keychron', 129.00, 30),
(4, 'Écran Samsung 27" 4K',      499.00, 18),
(5, 'Casque Sony WH-1000XM5',    349.00,  8),
(6, 'Webcam Logitech C920',       79.99, 25);

-- Livraisons de démonstration
INSERT IGNORE INTO livraison (id, produit, date_livraison, statut) VALUES
(1, 'Laptop Dell XPS 15',        DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'Livrable'),
(2, 'Souris Logitech MX Master', DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'En cours'),
(3, 'Clavier Mécanique Keychron',DATE_SUB(CURDATE(), INTERVAL 8 DAY), 'Livrée'),
(4, 'Écran Samsung 27" 4K',      CURDATE(),                           'En cours'),
(5, 'Casque Sony WH-1000XM5',   DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'Livrable');

