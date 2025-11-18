# Mise en place d’une application web MVC Spring

### Gestion des absences dans une école maternelle

Ce projet est une application web développée avec **Spring Boot** permettant de gérer les absences des élèves d’une école maternelle.
Elle offre des fonctionnalités CRUD sur les élèves et les absences, avec une architecture en couches (Web / Service / Repository / Domaine).

Objectif de l’atelier

- Mettre en pratique le développement d’une application web complète avec **Spring Boot**.
- Appliquer le modèle **MVC** et une architecture en couches claire.
- Manipuler la persistance des données avec **Spring Data JPA** et **MySQL**.
- Construire des interfaces utilisateur simples avec **Thymeleaf** et **Bootstrap**.

---

## Fonctionnalités principales

### Gestion des élèves

- Ajouter, lister, modifier et supprimer des élèves.
- Associer un élève à une **classe**.
- Afficher les informations principales : nom, prénom, date de naissance, classe.

### Gestion des absences

- Enregistrer une absence pour un élève et une séance.
- Indiquer :
  - la **date de saisie** ;
  - le **motif** (optionnel) ;
  - le statut **justifiée / non justifiée**.
- Modifier ou supprimer une absence.
- Lister les absences existantes.

### Autres entités (selon implémentation)

- **Classes** : gestion des classes et niveaux.
- **Enseignants** : gestion basique des enseignants.
- **Séances** : gestion des séances de cours (date, heure de début/fin, matière, classe, enseignant).

---

## Architecture de l’application

L’application suit une architecture en couches :

- **Couche Web (Présentation)**`controller` – Contrôleurs Spring MVC, gestion des requêtes HTTP, envoi des données aux vues Thymeleaf.
- **Couche Service (Métier)**`service` – Interfaces et implémentations contenant la logique métier, appels aux repositories.
- **Couche Repository (Accès aux données)**`repository` – Interfaces Spring Data JPA (CRUD et requêtes de recherche).
- **Couche Domaine (Modèle)**`model` – Entités JPA : `Eleve`, `Absence`, `Classe`, `Enseignant`, `Seance`, etc.
- **Base de données**
  Schéma MySQL, par exemple : `gestion_absences`.

---

## Stack technique

- **Langage** : Java 17+
- **Framework** : Spring Boot 3.x
  - Spring MVC
  - Spring Data JPA
  - Thymeleaf
- **Base de données** : MySQL 8.x
- **ORM** : Hibernate
- **Build / gestion des dépendances** : Maven
- **Frontend** : Thymeleaf + Bootstrap 5
- **Autres** : Lombok, Bootstrap Icons

---

## Pré-requis

Avant de lancer le projet, vérifier que vous avez :

- **Java JDK 17+**
- **Maven 3.9+**
- **MySQL 8+** (avec un utilisateur ayant les droits sur la base)
- Un IDE Java (par ex. IntelliJ IDEA)

---

## Principales URLs

Selon la configuration des contrôleurs :

- Page d’accueil : `http://localhost:8080/`
- Gestion des élèves : `http://localhost:8080/eleves`
  - Liste des élèves
  - Ajout / modification / suppression
- Gestion des absences : `http://localhost:8080/absences`
  - Liste des absences
  - Enregistrement / modification / suppression

---

## Structure du projet (simplifiée)

```text
src/
 └─ main/
    ├─ java/
    │   └─ ma/fstt/a6/
    │       ├─ A6Application.java         # Classe principale Spring Boot
    │       ├─ controller/                # Contrôleurs Web (Eleve, Absence, Classe, ...)
    │       ├─ model/                     # Entités JPA (Eleve, Absence, Classe, ...)
    │       ├─ repository/                # Interfaces Spring Data JPA
    │       └─ service/                   # Services + implémentations
    └─ resources/
        ├─ application.properties         # Configuration Spring Boot & MySQL
        ├─ templates/
        │   ├─ index.html                 # Page d’accueil
        │   ├─ eleves/                    # Vues Thymeleaf pour Eleve
        │   └─ absences/                  # Vues Thymeleaf pour Absence
        └─ static/                        # CSS, images, etc.
```

---

## Scénarios de test (manuel)

Quelques scénarios simples pour vérifier le bon fonctionnement :

1. **Ajout d’un élève**

   - Aller sur `/eleves` → *Ajouter un élève* → remplir le formulaire → enregistrer.
   - Vérifier la présence de l’élève dans la liste et le message de succès.
2. **Enregistrement d’une absence**

   - Aller sur `/absences` → *Enregistrer une absence* → choisir un élève, une séance, date, motif, statut → enregistrer.
   - Vérifier que l’absence apparaît dans la liste.
3. **Modification d’une absence**

   - Dans la liste des absences, cliquer sur *Modifier* → changer le motif ou le statut → enregistrer.
   - Vérifier que les nouvelles valeurs sont bien affichées.
