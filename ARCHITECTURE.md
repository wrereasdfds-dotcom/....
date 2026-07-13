# Architecture Decision Record

## Décision
Le projet utilise Clean Architecture + MVVM avec séparation stricte :

- `presentation` : Fragments, ViewModels, Adapters, XML bindings
- `domain` : modèles métier, repository interface, use cases
- `data` : Retrofit, Room, mappers, repository implementation

## Raisons
Cette organisation permet :

1. De tester la logique métier sans Android Framework.
2. De remplacer facilement le backend REST.
3. De faire évoluer l'UI sans casser le domain.
4. D'intégrer une équipe existante avec des standards lisibles.

## Trade-offs
Pour rester simple et lisible, le projet utilise un `ServiceLocator` manuel au lieu d'un framework DI complet. En production, Hilt pourrait remplacer ce bloc sans changer la structure domain/data/presentation.
