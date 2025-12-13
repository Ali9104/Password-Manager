# 🔐 Java Password Manager (Console)

Un **gestionnaire de mots de passe sécurisé en Java**, fonctionnant en **ligne de commande**, avec chiffrement moderne et stockage local chiffré.

Ce projet a été conçu pour **apprendre et démontrer** :
- les bases de la cryptographie moderne en Java
- une architecture propre (séparation crypto / stockage / logique métier)
- l’utilisation de Maven et JSON

---

## ✨ Fonctionnalités

- 🔑 Mot de passe maître (master password)
- 🔒 Chiffrement **AES-256 en mode GCM**
- 🧠 Dérivation de clé via **PBKDF2 (HmacSHA256)**
- 🧂 Salt unique par entrée
- 🔁 IV aléatoire par chiffrement
- 📦 Stockage local dans un fichier JSON
- 🧾 Encodage Base64 (compatibilité JSON)
- ➕ Ajouter un mot de passe
- 👁️ Lire / déchiffrer un mot de passe
- ❌ Supprimer un mot de passe
- 📋 Lister les comptes enregistrés

---
