# Forever MissionFlow Android

![Forever MissionFlow preview](assets/preview.png)

Application Android native **Kotlin + XML** conçue comme projet portfolio pour démontrer une capacité réelle à intervenir sur une mission Android freelance longue durée : **Clean Architecture, MVVM, API REST, cache local Room, tests unitaires, tests UI, CI/CD GitHub Actions et documentation de livraison**.

Le cas métier est adapté à ForEverTechnology : société de conseil et services informatiques orientée ingénierie SI, développement, intégration systèmes, réseau et outsourcing RH. L'app simule un outil mobile interne de suivi des missions IT, consultants, statuts de livraison et rituels projet.

---

## Pourquoi ce projet est fort pour l'offre

L'offre demande :

- Développement Android natif / Kotlin
- Architecture MVVM / Clean Architecture
- Interfaces modernes avec XML
- Intégration API REST
- Tests unitaires et UI automatisés
- CI/CD
- Documentation des livrables
- Travail agile avec suivi de missions

Ce repo couvre directement ces points avec un exemple professionnel, clair et facile à présenter en entretien.

---

## Fonctionnalités

### Dashboard SI
- Vue synthétique des missions en cours
- KPIs : missions actives, consultants disponibles, livraisons à risque
- Accès rapide aux modules clés

### Suivi des missions IT
- Liste des missions client
- Statuts : `DISCOVERY`, `IN_PROGRESS`, `BLOCKED`, `READY_FOR_REVIEW`, `DELIVERED`
- Détail mission : client, périmètre, stack technique, date de passage mensuel à Casablanca, prochaine cérémonie agile
- Mise à jour du statut de mission

### Consultants / Outsourcing RH
- Liste des consultants disponibles
- Spécialité : Android, Backend, Network, QA, SI Integration
- TJM indicatif, disponibilité, niveau séniorité

### API REST + cache offline
- Couche Retrofit prête pour un backend réel
- Fallback local Room avec données seedées
- Repository unique qui expose des `Flow`

### Qualité & livraison
- Tests unitaires sur les use cases et ViewModels
- Tests UI Espresso sur les écrans critiques
- GitHub Actions : build, test, lint
- Documentation : architecture, décisions techniques, script de démo

---

## Stack technique

- Kotlin
- XML layouts + Material Components
- MVVM
- Clean Architecture
- Retrofit + Moshi
- OkHttp Logging Interceptor
- Room Database
- Kotlin Coroutines + Flow
- RecyclerView + ListAdapter + DiffUtil
- Navigation Component
- JUnit, MockK, Turbine
- Espresso UI Tests
- GitHub Actions CI

---

## Architecture

```mermaid
flowchart TD
    UI[XML Views + Fragments] --> VM[ViewModels]
    VM --> UC[Use Cases]
    UC --> REPO[Repository Interface]
    REPO --> IMPL[Repository Impl]
    IMPL --> API[Retrofit API]
    IMPL --> DB[Room DAO]
    DB --> CACHE[(Local Cache)]
```

Structure :

```text
app/src/main/java/ma/forevertechnology/missionflow/
├── MissionFlowApp.kt
├── core/
│   ├── AppDispatchers.kt
│   ├── ResultState.kt
│   └── ServiceLocator.kt
├── data/
│   ├── local/
│   ├── remote/
│   ├── mapper/
│   └── repository/
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
└── presentation/
    ├── dashboard/
    ├── missions/
    ├── missiondetail/
    └── consultants/
```

---

## Installation

1. Ouvrir le projet avec Android Studio.
2. Laisser Gradle synchroniser les dépendances.
3. Lancer l'app sur émulateur ou device Android.
4. Pour exécuter les tests :

```bash
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
./gradlew lintDebug
```

---

## Configuration API

La base URL est centralisée ici :

```kotlin
BuildConfig.FT_API_BASE_URL
```

Par défaut :

```text
https://api.forevertechnology.ma/demo/
```

Le backend réel n'étant pas public, le repository utilise un fallback local seedé pour rendre l'app démontrable sans serveur.

---

## Script de démo entretien

> “J'ai développé un projet Android natif Kotlin aligné sur votre activité SI. L'application permet de suivre les missions IT, les consultants disponibles, les statuts de livraison et les passages mensuels sur site. Techniquement, j'ai appliqué Clean Architecture avec MVVM, une couche domain isolée, un repository qui synchronise API REST et cache Room, des interfaces XML modernes, des tests unitaires/UI, et une CI GitHub Actions. Le projet montre que je peux rejoindre rapidement une équipe Android existante, respecter les bonnes pratiques, documenter les livrables et travailler dans un cadre agile.”

---

## Roadmap possible

- Authentification OAuth2 / JWT
- Synchronisation WorkManager
- Mode offline-first complet
- Filtres avancés par consultant, client et stack
- Notifications de mission bloquée
- Dashboard manager avec graphiques
- Signature de PV de recette mobile

---

## Licence

MIT — Projet portfolio.
