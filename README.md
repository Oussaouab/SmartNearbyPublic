# SmartNearby

![Kotlin](https://img.shields.io/badge/Kotlin-Android-blue)
![Android](https://img.shields.io/badge/Android-Native-green)
![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-brightgreen)
![Firebase](https://img.shields.io/badge/Auth-Firebase-orange)
![Google Maps](https://img.shields.io/badge/Maps-Google%20Maps-red)
![Architecture](https://img.shields.io/badge/Architecture-MVVM-informational)

SmartNearby est une application Android native développée en Kotlin avec Jetpack Compose. Elle permet à un utilisateur de localiser rapidement des services proches de sa position actuelle : pharmacies, hôpitaux, restaurants, commerces, transports, stations-service, banques, ATM et autres services utiles.

Package Android : `com.oussaouab.smartnearby`

Repository : `https://github.com/Oussaouab/SmartNearby`

## Équipe

* Membre 1 : ........................................
* Membre 2 : ........................................

## Présentation du projet

SmartNearby est un projet de développement mobile natif Android conçu pour centraliser la recherche de services de proximité dans une seule application. L'utilisateur peut se connecter avec Google, accéder à une carte centrée sur sa position réelle, rechercher des services proches, appliquer des filtres simples, consulter les détails d'un service et sauvegarder des favoris localement.

Le projet utilise une architecture MVVM structurée afin de séparer clairement l'interface utilisateur, la logique de présentation, les cas d'utilisation, les repositories et les sources de données comme Firebase, Google Places, Room, DataStore et la localisation Android.

## Problématique

Lorsqu'un utilisateur cherche un service proche de lui, il doit souvent ouvrir plusieurs applications, saisir manuellement une recherche, comparer les résultats, vérifier la distance et parfois mémoriser les lieux importants. Cette démarche peut devenir lente, surtout en situation urgente ou dans une zone inconnue.

SmartNearby regroupe la géolocalisation, l'affichage cartographique, la recherche intelligente, les filtres, les favoris et les préférences utilisateur dans une seule application.

## Objectifs du projet

Objectifs fonctionnels :

* permettre une connexion sécurisée avec Google via Firebase Authentication ;
* afficher une carte Google Maps centrée sur la position réelle de l'utilisateur ;
* rechercher des services proches à partir de la position courante ;
* filtrer les résultats par catégorie, distance et disponibilité ;
* afficher une liste de résultats et une fiche détail ;
* ouvrir un itinéraire externe dans Google Maps ;
* ajouter et supprimer des favoris ;
* sauvegarder les favoris localement avec Room ;
* sauvegarder les préférences avec DataStore ;
* proposer une interface en français et en anglais.

Objectifs techniques :

* construire une architecture MVVM propre ;
* éviter la logique métier dans les écrans Compose ;
* utiliser Hilt pour l'injection de dépendances ;
* séparer les couches `presentation`, `domain`, `data`, `core` et `di` ;
* gérer les états `loading`, `error`, `empty` et `success` ;
* protéger les clés API et les fichiers locaux avant publication publique.

## Fonctionnalités principales

* Authentification avec Google via Firebase.
* Splash screen avec redirection automatique selon l'état de connexion.
* Écran d'accueil donnant accès aux fonctionnalités principales.
* Carte Google Maps centrée sur la position réelle de l'utilisateur.
* Demande et gestion des permissions de localisation.
* Gestion des cas GPS désactivé, permission refusée et localisation indisponible.
* Bouton de recentrage sur la position utilisateur.
* Recherche de services proches via Google Places Nearby Search.
* Filtres simples par catégorie, distance et ouverture.
* Écran de recherche avec résultats.
* Écran de détails d'un service.
* Ouverture d'un itinéraire externe vers Google Maps.
* Ajout et suppression de favoris.
* Stockage local des favoris avec Room.
* Écran favoris connecté aux données locales.
* Écran paramètres avec utilisateur connecté, langue, thème préféré, rayon par défaut et déconnexion.
* Stockage des préférences avec DataStore Preferences.
* Messages de chargement, d'erreur et d'état vide.
* Internationalisation français / anglais.

## Technologies et dépendances utilisées

Environnement et langage :

* Android Studio ;
* Android SDK ;
* Kotlin ;
* Gradle Kotlin DSL ;
* Git et GitHub.

Interface utilisateur :

* Jetpack Compose ;
* Material 3 ;
* Navigation Compose.

Architecture et asynchronisme :

* MVVM ;
* ViewModel ;
* UseCase ;
* Repository ;
* Kotlin Coroutines ;
* Flow / StateFlow.

Authentification :

* Firebase Authentication ;
* Google Sign-In ;
* Google Services Gradle Plugin.

Carte, localisation et services proches :

* Google Maps SDK for Android ;
* Maps Compose ;
* Google Play Services Location ;
* `FusedLocationProviderClient` ;
* Google Places Nearby Search.

Réseau :

* Retrofit ;
* Gson Converter.

Stockage local :

* Room ;
* DataStore Preferences.

Injection de dépendances :

* Hilt ;
* KSP ;
* Hilt Navigation Compose.

Tests :

* JUnit ;
* tests unitaires JVM pour la distance et le mapping DTO / domain.

## Architecture du projet

Le projet suit une architecture MVVM avec séparation des responsabilités. Les écrans Compose affichent l'état et déclenchent des actions. Les ViewModels gèrent l'état de présentation. Les cas d'utilisation encapsulent les actions métier. Les repositories définissent les contrats du domaine et les implémentations accèdent aux sources de données.

Schéma simplifié :

```text
Interface Jetpack Compose
        ↓
ViewModel
        ↓
UseCase
        ↓
Repository Interface
        ↓
Repository Implementation
        ↓
Firebase / Google Places API / Room / DataStore / Location
```

Cette organisation permet de garder `MainActivity` légère et d'éviter de mélanger l'UI, l'API, Firebase, Room et DataStore dans les mêmes fichiers.

## Structure du projet

Structure principale du package `com.oussaouab.smartnearby` :

```text
com.oussaouab.smartnearby
├── core
│   ├── location
│   ├── state
│   └── utils
├── di
├── data
│   ├── local
│   │   ├── dao
│   │   ├── database
│   │   ├── datastore
│   │   └── entity
│   ├── remote
│   │   ├── api
│   │   ├── dto
│   │   └── mapper
│   └── repository
├── domain
│   ├── model
│   ├── repository
│   └── usecase
├── navigation
├── presentation
│   ├── auth
│   ├── splash
│   ├── home
│   ├── map
│   ├── search
│   ├── details
│   ├── favorites
│   └── settings
└── ui
    ├── components
    └── theme
```

Rôle des dossiers :

* `core` : services techniques transverses comme la localisation, le stockage temporaire du service sélectionné et les utilitaires.
* `di` : modules Hilt pour l'injection de dépendances.
* `data` : implémentations des repositories, base Room, DataStore, API Retrofit, DTO et mappers.
* `domain` : modèles métier, interfaces de repository et cas d'utilisation.
* `navigation` : routes et navigation Compose.
* `presentation` : écrans Compose, états UI et ViewModels.
* `ui` : composants réutilisables et thème.

## Description des modules principaux

### Authentification

L'authentification utilise Firebase Authentication avec Google Sign-In. La logique est isolée dans `AuthRepository`, `AuthRepositoryImpl`, `AuthViewModel` et les écrans de présentation. Le splash screen vérifie l'état de connexion et redirige l'utilisateur vers Login ou Home.

### Localisation

La localisation repose sur Google Play Services Location et `FusedLocationProviderClient`. La couche `core/location` gère la récupération de la position, les permissions, le GPS désactivé et les erreurs de localisation.

### Carte

La carte est affichée avec Google Maps Compose. `MapScreen` affiche la carte, la position de l'utilisateur, les résultats de recherche et les actions comme recentrer ou rechercher autour de soi. La clé Google Maps est injectée via un placeholder Manifest alimenté par `local.properties`.

### Recherche API

La recherche utilise Retrofit avec Google Places Nearby Search. Les réponses API sont reçues sous forme de DTO dans `data/remote/dto`, puis converties vers les modèles métier avec `PlaceDtoMapper`.

### Favoris

Les favoris sont stockés localement avec Room. Le projet contient un DAO, une base `SmartNearbyDatabase`, une entité `FavoriteServiceEntity`, un mapper et des cas d'utilisation pour ajouter, supprimer, vérifier et afficher les favoris.

### Paramètres

Les préférences utilisateur sont sauvegardées avec DataStore Preferences. Elles couvrent notamment la langue, la préférence de thème sombre et le rayon de recherche par défaut.

### Internationalisation

Les ressources principales existent en français dans `res/values/strings.xml` et en anglais dans `res/values-en/strings.xml`.

### Tests

Le projet contient des tests unitaires simples, notamment pour le calcul de distance et le mapping des DTO Google Places vers les modèles métier.

## Installation et exécution

Cloner le projet :

```bash
git clone https://github.com/Oussaouab/SmartNearby.git
cd SmartNearby
```

Ouvrir ensuite le dossier avec Android Studio.

Prérequis :

* Android Studio récent ;
* Android SDK installé ;
* JDK compatible avec la version du plugin Android Gradle utilisée par le projet ;
* émulateur Android ou appareil physique ;
* compte Firebase ;
* projet Google Cloud ;
* Maps SDK for Android activé ;
* Places API activée.

Avant l'exécution, il faut configurer Firebase et les clés Google localement.

## Configuration des clés locales

Créer un fichier `local.properties` à la racine du projet. Ce fichier est ignoré par Git et ne doit jamais être publié.

Exemple :

```properties
sdk.dir=YOUR_ANDROID_SDK_PATH
MAPS_API_KEY=YOUR_GOOGLE_MAPS_OR_PLACES_API_KEY
```

Un modèle sans secret est fourni dans :

```text
local.properties.example
```

La clé réelle doit être créée et restreinte depuis Google Cloud Console.

## Configuration Firebase

Le fichier `app/google-services.json` n'est pas inclus dans le repository public pour des raisons de sécurité. Chaque utilisateur doit générer son propre fichier depuis Firebase Console.

Étapes générales :

1. Créer un projet Firebase.
2. Ajouter une application Android avec le package `com.oussaouab.smartnearby`.
3. Ajouter le SHA-1 debug dans Firebase.
4. Activer Firebase Authentication.
5. Activer le fournisseur Google Sign-In.
6. Télécharger le fichier `google-services.json`.
7. Placer ce fichier dans :

```text
app/google-services.json
```

Des instructions locales sont aussi disponibles dans :

```text
app/README_FIREBASE_SETUP.md
```

## Configuration Google Maps et Google Places

Dans Google Cloud Console :

1. Activer Maps SDK for Android.
2. Activer Places API.
3. Créer ou utiliser une clé API Google.
4. Configurer la clé pour l'application Android.
5. Restreindre la clé avec :
   * le package `com.oussaouab.smartnearby` ;
   * le SHA-1 debug et, si besoin, le SHA-1 release ;
   * les APIs autorisées uniquement.

Le projet utilise le placeholder Manifest `${MAPS_API_KEY}`. La valeur réelle doit venir de `local.properties` et ne doit jamais être affichée dans la documentation, les logs ou les captures.

## Sécurité des clés API

Règles importantes :

* ne jamais hardcoder une clé API directement dans un fichier Kotlin ;
* ne jamais publier une clé API non restreinte ;
* ne jamais logger une URL complète contenant une clé API ;
* ne pas commiter `local.properties` ;
* ne pas commiter `app/google-services.json` dans un dépôt public ;
* ne pas copier le contenu complet de `google-services.json` dans une documentation ;
* vérifier que `.gitignore` protège les fichiers locaux sensibles ;
* restreindre les clés Google Cloud par package Android, SHA-1 et APIs autorisées ;
* régénérer une clé si elle a déjà été exposée dans un historique Git public.

## Commandes utiles

Windows PowerShell :

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
.\gradlew.bat lintDebug
git status
git diff --check
```

Linux / macOS :

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew lintDebug
git status
git diff --check
```

## Tests

Les tests unitaires présents sont des tests JVM simples. Ils ne nécessitent pas Internet, Firebase réel, Google Maps ou un appareil Android.

Tests identifiés :

* `DistanceUtilsTest` : vérifie le calcul de distance entre coordonnées GPS.
* `PlaceDtoMapperTest` : vérifie la conversion des DTO Google Places vers les modèles métier.
* `ExampleUnitTest` : test unitaire Android généré de base.

Commande principale :

```powershell
.\gradlew.bat testDebugUnitTest
```

## Scénario d’utilisation

1. L'utilisateur lance l'application.
2. Le splash screen vérifie l'état de connexion.
3. Si nécessaire, l'utilisateur se connecte avec Google.
4. L'écran d'accueil s'affiche.
5. L'utilisateur ouvre la carte.
6. Il autorise la localisation.
7. La carte se centre sur sa position.
8. Il lance une recherche autour de lui.
9. Il applique des filtres simples.
10. Il consulte les résultats.
11. Il ouvre le détail d'un service.
12. Il lance un itinéraire externe vers Google Maps.
13. Il ajoute le service aux favoris.
14. Il retrouve ses favoris dans l'écran Favoris.
15. Il modifie ses préférences dans Paramètres.
16. Il peut se déconnecter.

## Captures d’écran

> Les captures doivent être placées dans le dossier `docs/screenshots/`.
> Les fichiers ci-dessous sont des emplacements préparés : aucune fausse capture n'est fournie dans ce repository.

### Splash / Login

![Splash Login](docs/screenshots/splash_login.png)

### Accueil

![Accueil](docs/screenshots/home.png)

### Carte

![Carte](docs/screenshots/map.png)

### Recherche

![Recherche](docs/screenshots/search.png)

### Détails

![Détails](docs/screenshots/details.png)

### Favoris

![Favoris](docs/screenshots/favorites.png)

### Paramètres

![Paramètres](docs/screenshots/settings.png)

## Limites connues

* La recherche Google Places dépend d'une clé API valide, d'Internet et des quotas Google Cloud.
* Les résultats retournés dépendent de la disponibilité des données Google Places.
* L'application n'est pas publiée sur le Play Store.
* Aucune CI/CD n'est documentée dans le projet.
* Les captures d'écran ne sont pas encore ajoutées dans le repository.
* Le thème sombre est enregistré comme préférence ; son application globale peut nécessiter une amélioration selon l'évolution du thème de l'application.
* Google Sign-In est conservé pour la stabilité du projet ; une migration future vers Credential Manager peut être envisagée.
* Un clone public du projet nécessite la configuration manuelle de `local.properties` et `app/google-services.json` avant exécution complète.

## Perspectives d’amélioration

* Ajouter Google Places Details API pour enrichir les fiches services.
* Ajouter des filtres plus avancés.
* Mettre en place un cache des résultats de recherche.
* Ajouter des tests instrumentés pour les écrans principaux.
* Ajouter une pipeline CI/CD.
* Améliorer l'application globale du thème sombre.
* Ajouter de vraies captures d'écran dans `docs/screenshots/`.
* Préparer une version release avec clé API restreinte en production.
* Étudier une publication future sur Google Play Store.

## Auteur / Repository

Projet réalisé dans le cadre du module de développement mobile.

Équipe :

* Membre 1 : ........................................
* Membre 2 : ........................................

Repository : `https://github.com/Oussaouab/SmartNearby`
