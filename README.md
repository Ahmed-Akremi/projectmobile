# Projettp — Android (Java) + SQLite — Mini LMS

Application Android locale (SQLite) de type *Learning Management System* simplifié avec deux rôles : **Étudiant** et **Formateur**.

## Objectif pédagogique
Mettre en pratique :
- Développement Android (Activities + layouts XML)
- Stockage local **SQLite**
- Authentification (Signup/Login/Logout) et gestion de session
- Opérations **CRUD** + **recherche**

## Fonctionnalités (cahier des charges)
- Écran d’accueil / Splash
- Inscription (Signup)
- Connexion (Login)
- Déconnexion (Logout)
- Gestion du profil
- Ajout / Modification / Suppression
- Affichage liste des données
- Recherche
- Stockage local SQLite
- Tableau de bord (Dashboard)

## Écrans (squelette)
1. **Splash** : redirection selon session
2. **Login**
3. **Signup** (choix rôle Étudiant/Formateur)
4. **Dashboard** (Profil / Cours / Logout)
5. **Profil** (édition du nom + mot de passe optionnel)
6. **Liste des cours** (RecyclerView + recherche)
7. **Détail cours** (boutons Modifier / Supprimer)
8. **Ajouter/Modifier cours** (même écran)

## Parcours utilisateur
### 1) Inscription
- L’utilisateur crée un compte : nom, email, mot de passe, rôle.
- Les infos sont enregistrées dans SQLite (`users`).
- Une session est créée (userId) et l’utilisateur est redirigé vers le Dashboard.

### 2) Connexion
- L’utilisateur saisit email + mot de passe.
- Vérification en DB : `email` + `password_hash`.
- Si OK : session créée puis Dashboard.

### 3) Déconnexion
- Depuis Dashboard : suppression du userId dans la session.
- Retour à l’écran Login.

## Stockage local (SQLite)
### Fichier DB
- Nom : `lms.db`
- Version : `1`

### Tables
#### Table `users`
Colonnes :
- `id` (PK, autoincrement)
- `full_name` (TEXT, NOT NULL)
- `email` (TEXT, NOT NULL, UNIQUE)
- `password_hash` (TEXT, NOT NULL)
- `role` (TEXT, NOT NULL) : `ETUDIANT` ou `FORMATEUR`
- `created_at` (INTEGER, timestamp)

#### Table `courses`
Colonnes :
- `id` (PK, autoincrement)
- `title` (TEXT, NOT NULL)
- `description` (TEXT)
- `created_by` (INTEGER, NOT NULL) : id de l’utilisateur
- `created_at` (INTEGER, timestamp)

Index :
- `idx_courses_title` sur `courses(title)` pour aider la recherche.

## Sécurité (simple)
- Mot de passe stocké en **SHA-256** (hash) côté client.
- Session stockée en **SharedPreferences** (userId).

> Remarque : c’est volontairement simple (projet pédagogique). En production, on utiliserait un salt + algo type bcrypt/argon2 et une vraie gestion de jetons.

## Architecture du code
### Packages principaux
- `com.example.projettp.data` : SQLite helper + DAO
- `com.example.projettp.auth` : session + hash password
- `com.example.projettp.model` : modèles `User`, `Course`
- `com.example.projettp.ui` : Activities + adapter RecyclerView

### Classes importantes (où chercher)
- DB & schéma : `DatabaseHelper`
- Utilisateurs : `UserDao`
- Cours (CRUD + recherche) : `CourseDao`
- Session : `AuthSession`

## CRUD + Recherche (sur "Cours")
- **Create** : `CourseAddEditActivity` en mode ajout → `CourseDao.create(...)`
- **Read list** : `CourseListActivity` → `CourseDao.listAll()`
- **Read detail** : `CourseDetailActivity` → `CourseDao.getById(id)`
- **Update** : `CourseAddEditActivity` en mode édition → `CourseDao.update(id, ...)`
- **Delete** : `CourseDetailActivity` → `CourseDao.delete(id)`
- **Search** : `CourseListActivity` → `CourseDao.searchByTitle(query)` (LIKE %query%)

## Design UI
- Thème : Material 3 (Material3 DayNight, NoActionBar)
- Champs : `TextInputLayout` (outlined)
- Liste : `RecyclerView` avec items en `MaterialCardView`

## Compilation / exécution
### Pré-requis
- Android Studio
- Gradle (wrapper du projet)
- **JDK 17+** pour Gradle 9 (utilise le JBR d’Android Studio)

### Commandes
- Build debug : `./gradlew assembleDebug` (Windows : `./gradlew.bat assembleDebug`)

## Démo rapide (scénario)
1. Ouvrir l’app → Splash
2. Créer un compte (Signup)
3. Aller Dashboard → Cours
4. Ajouter 2-3 cours
5. Rechercher un cours par titre
6. Ouvrir un cours → Modifier → Enregistrer
7. Supprimer un cours
8. Dashboard → Profil → changer nom
9. Dashboard → Déconnexion

## Limitations (assumées)
- Pas de synchronisation serveur (tout est local)
- Rôles présents mais pas de permissions avancées (même UI pour les deux)
- Validation des champs volontairement légère
