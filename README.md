# Java JDBC 
Suivi des Scripts des Développeurs & Gestion des Machines et Employés

---

### Activité 1  
Suivi des Scripts des Développeurs (JDBC – Niveau Basique)

### Présentation
Cette activité introduit les bases de l’utilisation de JDBC avec MySQL.  
Elle consiste à établir une connexion, créer une table, insérer des données et exécuter des requêtes SQL utilisant Statement et PreparedStatement.

### Objectifs
- Se connecter à MySQL avec JDBC  
- Charger le driver JDBC  
- Créer et supprimer des tables en SQL  
- Insérer des données d’exemple  
- Effectuer des statistiques avec GROUP BY, MAX et SUM  
- Utiliser PreparedStatement pour les requêtes paramétrées  
- Afficher les résultats dans la console Java  

### Base de Données
Nom de la base : atelier

Table utilisée :
- DevData  
  Colonnes : Developpeurs, Jour, NbScripts

### Fonctionnalités
- Création et gestion d’une table via JDBC  
- Récupération du maximum de scripts par jour  
- Classement des développeurs selon leur production  
- Total des scripts sur la semaine  
- Calcul du total de scripts pour un développeur donné  

### Résultats (Capture d’Écran)
![Click to Upload Screenshot](./screenshots/ex1.png)

---

### Activité 2  
Gestion des Machines et Employés (Architecture en Couches – JDBC Avancé)

### Présentation
Cette activité met en place une architecture complète en couches utilisant JDBC.  
Elle intègre des entités Java, un DAO générique, des DAO spécifiques, un service métier et des programmes de test.

### Objectifs
- Utiliser une classe Singleton pour la connexion JDBC  
- Construire des entités Java liées (Machine associée à Employe)  
- Implémenter un DAO générique avec CRUD  
- Utiliser PreparedStatement et try-with-resources  
- Mettre en place une couche Service indépendante de la couche DAO  
- Tester toutes les opérations via des programmes Java  

### Base de Données  
Nom de la base : atelier

Tables utilisées :
- employe  
  Colonnes : id, nom, poste  

- machine  
  Colonnes : id, nom, type, employe_id  
  Relation : employe_id → employe.id (avec CASCADE)  

### Structure du Projet (Packages)
- ex2.util  
- ex2.entities  
- ex2.dao  
- ex2.service  
- ex2.app  

### Fonctionnalités
- Singleton JDBC thread-safe  
- Entités Employe et Machine (relation objet)  
- Interface DAO générique  
- DAO Employe et DAO Machine avec CRUD complet  
- Couche Service gérant la logique métier  
- Applications de test permettant :
  - L’ajout d’employés et de machines  
  - L’affichage des listes  
  - La mise à jour des données  
  - La suppression des enregistrements  

### Résultats (Capture d’Écran)
![Click to Upload Screenshot](./screenshots/Ex2_1.png)
![Click to Upload Screenshot](./screenshots/Ex2_2.png)


### Notes
- Le driver MySQL JDBC doit être ajouté aux bibliothèques NetBeans  
- L’URL utilisée est : jdbc:mysql://localhost:3306/atelier  
- Les identifiants MySQL doivent être adaptés selon votre installation  
