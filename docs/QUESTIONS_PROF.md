# Questions fréquentes (prof) — Projettp

Ce document sert de mémo rapide pour répondre pendant la validation.

## 1) Pourquoi SQLite ?
- SQLite permet un **stockage local** sans internet.
- Les données restent sur l’appareil.
- Idéal pour un TP : CRUD complet et requêtes simples.

## 2) Où est le schéma de la base ?
- Dans `DatabaseHelper.onCreate()`.
- Deux tables : `users` et `courses`.

## 3) Comment fonctionne l’authentification ?
### Signup
- L’utilisateur remplit le formulaire.
- Insertion dans table `users`.
- `email` est **UNIQUE**, donc si déjà utilisé → échec et message d’erreur.

### Login
- On cherche un utilisateur avec `email` + `password_hash`.
- Si trouvé : on crée la session.

### Hash du mot de passe
- Le mot de passe est hashé en SHA-256 avant insertion/validation.
- Objectif : éviter de stocker le mot de passe en clair.

## 4) C’est quoi la “session” ?
- C’est un `userId` stocké dans `SharedPreferences`.
- Si `userId == -1` → pas connecté.

## 5) Comment l’app décide quel écran ouvrir au démarrage ?
- `SplashActivity` vérifie `AuthSession.isLoggedIn()`.
- Si connecté → `DashboardActivity`, sinon → `LoginActivity`.

## 6) Où est le CRUD ? (exemple sur Cours)
- Create : `CourseDao.create()`
- Read list : `CourseDao.listAll()`
- Read detail : `CourseDao.getById()`
- Update : `CourseDao.update()`
- Delete : `CourseDao.delete()`

Écrans :
- Liste + recherche : `CourseListActivity`
- Détail : `CourseDetailActivity`
- Ajout/édition : `CourseAddEditActivity`

## 7) Comment marche la recherche ?
- Requête SQLite : `title LIKE '%query%'`.
- Si query vide : on renvoie toute la liste.

## 8) Pourquoi utiliser des DAO ?
- Sépare la logique DB (requêtes) du code UI.
- Plus facile à maintenir / tester.

## 9) Et le rôle Étudiant / Formateur ?
- Le rôle est stocké dans `users.role`.
- Il est affiché sur Dashboard et Profil.
- (TP) On peut ensuite ajouter des droits (ex: seul Formateur peut créer un cours).

## 10) Comment prouver que c’est bien local ?
- Mettre le téléphone en mode avion : l’app fonctionne pareil.
- Les données restent après fermeture/réouverture car elles sont dans SQLite.

## 11) Problème Gradle/JDK (si on te demande)
- Gradle 9 demande **Java 17+**.
- Le projet est configuré pour utiliser le JBR (Java) livré avec Android Studio via `org.gradle.java.home`.

## 12) Améliorations possibles (si on te demande “et ensuite ?”)
- Permissions selon rôle (Formateur crée/modifie, Étudiant lecture)
- Ajout d’une table `enrollments` (inscriptions cours)
- Validation plus complète des champs
- UI plus avancée (navigation bar, fragments)
