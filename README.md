# Atelier Développement Mobile Natif – TP2 & TP5

**Application Android – API REST, Retrofit, MVVM et persistance locale**

Ce projet implémente une application Android communiquant avec une API Node.js/Express (TP1), en suivant l'architecture **MVVM** recommandée par Google.

Le projet a ensuite été amélioré avec les fonctionnalités de persistance locale et de fonctionnement hors ligne du TP5 (Chapitre 5).

---

## 📌 Accès rapide

- [📸 Screenshots / Tests TP5](Screenshots/tests%20tp%205/)
- [🔗 Postman Workspace – API REST](https://orbital-module-physicist-15831158-s-team.postman.co/workspace/My-Workspace~18a33caf-c6bb-4e14-84d8-f14d778fbca4/collection/44950002-0d5980d4-51b4-410e-81be-fb3d7c3a7015?action=share&creator=44950002)

---

## 🚀 Fonctionnalités réalisées

### TP2 – Consommation d'une API REST

- **Connexion réseau :** Utilisation de Retrofit et `kotlinx.serialization` pour consommer l'API REST.
- **Architecture MVVM & UDF :** Séparation des couches (UI, ViewModel, Repository, Source de données) avec un flux unidirectionnel via `StateFlow` et `SharedFlow`.
- **Opérations CRUD :**
  - Affichage de la liste des patients avec gestion des états (Chargement, Succès, Erreur).
  - Ajout d'un patient via une boîte de dialogue et un appel `POST`.
  - Modification d'un patient existant via un appel `PUT`.
  - Suppression d'un patient via un appel `DELETE` (code HTTP 204).
  - Filtrage des patients par statut (Tous, Actifs, Inactifs) à l'aide de `FilterChip`.
- **Gestion des erreurs :** Traduction des erreurs réseau (`IOException`, `HttpException`) et affichage de messages dynamiques via une `Snackbar`.

### TP5 – Persistance locale et fonctionnement hors ligne

- **Preferences DataStore :**
  - Sauvegarde des préférences de tri des patients (par nom ou par âge).
  - Sauvegarde du choix du thème sombre.
  - Enregistrement de la date de la dernière synchronisation avec l'API.
- **Typed DataStore :**
  - Sauvegarde du profil du soignant au format JSON.
  - Modification et persistance de la spécialité du soignant.
- **Room (SQLite) :**
  - Stockage local des patients dans une base de données.
  - Observation des données avec `Flow` à travers le DAO.
- **Architecture Offline-First :**
  - Affichage des patients depuis la base locale Room.
  - Conservation des patients disponibles même sans connexion Internet.
  - Affichage d'un indicateur hors ligne et de la date de dernière synchronisation.
  - Actualisation des données locales à partir de l'API lorsque la connexion est rétablie.

---

## 🧪 Tests et captures d'écran – TP5

Les captures d'écran des tests pratiques du TP5 sont disponibles dans le dossier :

**[📸 Ouvrir Screenshots / Tests TP5](Screenshots/tests%20tp%205/)**

Elles présentent notamment :
- Le fonctionnement de l'application en mode avion.
- Les paramètres et les préférences de l'application.
- L'ajout d'un patient via Postman.
- L'apparition du nouveau patient après le rétablissement de la connexion.
- La suppression d'un patient via Postman.

Les tests de l'API REST peuvent être consultés dans le [Postman Workspace](https://orbital-module-physicist-15831158-s-team.postman.co/workspace/My-Workspace~18a33caf-c6bb-4e14-84d8-f14d778fbca4/collection/44950002-0d5980d4-51b4-410e-81be-fb3d7c3a7015?action=share&creator=44950002).

---

## 📁 Structure du projet et livrables

- **Code source Android :** `app/src/main/java/com/example/patients/`
- **Captures d'écran TP2 :** `Screenshots/`
- **Tests et captures d'écran TP5 :** `Screenshots/tests tp 5/`
- **Réponses aux questions :** `reponse aux questions.txt`
- **Exercice 1 – Choix des solutions de stockage :** `reponses_exercice1.txt`

