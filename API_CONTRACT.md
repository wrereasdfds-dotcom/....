# API Contract Demo

Base URL configurable : `FT_API_BASE_URL`

## GET /missions
Retourne la liste des missions.

```json
[
  {
    "id": "MIS-001",
    "title": "Digitalisation SI — Portail RH interne",
    "clientName": "Client corporate Casablanca",
    "businessLine": "Digitalisation des systèmes d'information",
    "status": "IN_PROGRESS",
    "stack": ["Kotlin", "XML", "REST"],
    "monthlyOnsiteDate": "2026-08-06",
    "nextAgileCeremony": "Sprint review — vendredi 10:00",
    "description": "Application mobile de suivi des demandes RH.",
    "riskLevel": 2
  }
]
```

## GET /consultants
Retourne les consultants disponibles.

## PATCH /missions/{id}/status
Met à jour le statut d'une mission.

```json
{ "status": "DELIVERED" }
```
