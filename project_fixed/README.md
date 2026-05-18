# 🛍 ShopAdmin — E-Commerce Manager

Application de gestion e-commerce développée avec **JavaFX** et **MySQL**.

---

## 🗂 Structure du projet

```
src/
├── app/
│   └── MainApp.java              ← Point d'entrée JavaFX
├── controller/
│   ├── AuthController.java       ← Logique login/register
│   ├── LoginController.java
│   ├── SignupController.java
│   ├── HomeController.java
│   ├── DashboardController.java  ← Gestion livraisons
│   ├── ProductController.java    ← CRUD produits
│   ├── CartController.java       ← Gestion panier
│   └── PaymentController.java    ← Gestion paiements ✨ NOUVEAU
├── dao/
│   ├── UserDAO.java / UserDAOImpl.java
│   ├── ProductDAO.java / ProductDAOImpl.java
│   ├── CartDAO.java / CartDAOImpl.java
│   ├── LivraisonDAO.java / LivraisonDAOImpl.java
│   └── PaymentDAO.java / PaymentDAOImpl.java  ✨ NOUVEAU
├── model/
│   ├── User.java
│   ├── Product.java
│   ├── CartItem.java
│   ├── Livraison.java
│   └── Payment.java              ✨ NOUVEAU
├── utils/
│   └── DBConnection.java         ← Connexion MySQL
├── view/
│   ├── login.fxml
│   ├── signup.fxml
│   ├── home.fxml
│   ├── dashboard.fxml
│   ├── product.fxml
│   ├── cart.fxml
│   └── payment.fxml              ✨ NOUVEAU
└── style.css                     ← Thème dark premium redesigné ✨
```

---

## 🗄 Base de données

1. Lancer MySQL et exécuter le script :

```bash
mysql -u root -p < src/schema_complement.sql
```

2. Configurer la connexion dans `src/utils/DBConnection.java` :

```java
private static final String URL  = "jdbc:mysql://localhost:3306/ecommerce_db";
private static final String USER = "root";
private static final String PASS = "votre_mot_de_passe";
```

### Compte admin par défaut
| Champ    | Valeur     |
|----------|------------|
| Username | `admin`    |
| Password | `admin123` |

---

## 🚀 Lancement

- **IntelliJ IDEA** : Ouvrir le projet → Run `MainApp`
- Dépendances requises : `JavaFX SDK`, `MySQL Connector/J`

---

## 🎨 Design

Thème **Dark Premium** — palette :
- `#0d1117` — fond principal
- `#161b22` — sidebar / cartes
- `#58d9c4` — accent teal
- `#3fb950` — succès (vert)
- `#d29922` — avertissement (or)
- `#f85149` — danger (rouge)

---

## 📋 Fonctionnalités

| Module       | Fonctionnalités                                      |
|--------------|------------------------------------------------------|
| Auth         | Login, inscription, déconnexion                     |
| Produits     | Ajouter, modifier, supprimer, lister                 |
| Panier       | Modifier quantité, supprimer article, vider panier   |
| Livraisons   | CRUD + statut automatique (>3 jours → Livrable)     |
| Paiements    | Enregistrer, changer statut, supprimer               |
