# 📚 Documentation des Contrats de Communication - API Gestion des Serveurs

## 🎯 Vue d'ensemble

Ce projet implémente une **architecture SOA (Service-Oriented Architecture)** complète avec plusieurs services exposant des interfaces REST et SOAP pour la gestion de serveurs.

## 📂 Documentation disponible

### 🔵 Documents principaux

| Document | Description | Public cible |
|----------|-------------|--------------|
| **[CONTRATS_COMMUNICATION_COMPLETS.md](CONTRATS_COMMUNICATION_COMPLETS.md)** | Documentation exhaustive de tous les contrats de communication (REST + SOAP) avec détails techniques complets | Développeurs, Architectes |
| **[GUIDE_REFERENCE_RAPIDE.md](GUIDE_REFERENCE_RAPIDE.md)** | Guide de référence rapide avec exemples curl et workflows | Développeurs, Testeurs |
| **[TABLEAU_RECAPITULATIF.md](TABLEAU_RECAPITULATIF.md)** | Tableaux récapitulatifs de tous les endpoints et schémas de données | Tous |

### 🔵 Documents complémentaires

| Document | Description |
|----------|-------------|
| **[API_QUICK_REFERENCE.md](API_QUICK_REFERENCE.md)** | Référence rapide des API |
| **[SERVICE_CONSOMMATEUR.md](SERVICE_CONSOMMATEUR.md)** | Documentation du service consommateur |
| **[TROUBLESHOOTING.md](TROUBLESHOOTING.md)** | Guide de dépannage |

---

## 🏗️ Architecture des Services

```
┌────────────────────────────────────────────────────────────────┐
│                    Client HTTP / SOAP                          │
└────────────────────────────────────────────────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        │                     │                     │
        ▼                     ▼                     ▼
┌──────────────┐    ┌──────────────────┐    ┌────────────────┐
│   Service    │    │  Service         │    │ Service REST   │
│ Consommateur │───▶│ Middle-Service   │───▶│    SOAP        │
│              │    │                  │    │                │
│ /api/        │    │ /api/middle/     │    │ /ws            │
│ consommateur │    │ serveurs         │    │                │
└──────────────┘    └──────────────────┘    └────────────────┘
                                                     │
                                                     ▼
                                          ┌────────────────────┐
                                          │ Service REST       │
                                          │ Principal          │
                                          │                    │
                                          │ /api/serveurs      │
                                          └────────────────────┘
                                                     │
                                                     ▼
                                          ┌────────────────────┐
                                          │ Base de données    │
                                          │ (H2 / MySQL)       │
                                          └────────────────────┘
```

---

## 🚀 URLs des Services

| Service | URL de base | Type | Backend |
|---------|-------------|------|---------|
| **Service REST Principal** | `http://localhost:8080/api/serveurs` | REST/JSON | JPA → Base de données |
| **Service SOAP** | `http://localhost:8080/ws` | SOAP/XML | REST Principal |
| **Middle-Service** | `http://localhost:8080/api/middle/serveurs` | REST/JSON | Service SOAP |
| **Service Consommateur** | `http://localhost:8080/api/consommateur/serveurs` | REST/JSON | Middle-Service |

### 📖 Documentation interactive

- **Swagger UI** : `http://localhost:8080/swagger-ui.html`
- **WSDL SOAP** : `http://localhost:8080/ws/serveurs.wsdl`

---

## 📋 Opérations disponibles

Tous les services REST exposent les 7 opérations suivantes :

| # | Opération | Méthode | Endpoint | Description |
|---|-----------|---------|----------|-------------|
| 1 | **Créer** | `POST` | `/` | Créer un nouveau serveur |
| 2 | **Lister** | `GET` | `/` | Lister tous les serveurs |
| 3 | **Renommer** | `PUT` | `/{id}/renommer` | Renommer un serveur |
| 4 | **Statut** | `GET` | `/{id}/statut` | Récupérer le statut d'un serveur |
| 5 | **Démarrer** | `PUT` | `/{id}/demarrer` | Démarrer un serveur |
| 6 | **Arrêter** | `PUT` | `/{id}/arreter` | Arrêter un serveur |
| 7 | **Supprimer** | `DELETE` | `/{id}` | Supprimer un serveur (si arrêté) |

---

## 💡 Exemples rapides

### Créer un serveur (REST)

```bash
curl -X POST http://localhost:8080/api/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-1"}'
```

**Réponse** :
```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": false
}
```

### Lister les serveurs

```bash
curl -X GET http://localhost:8080/api/serveurs
```

**Réponse** :
```json
[
  {"id": 1, "nom": "Serveur-1", "statut": false},
  {"id": 2, "nom": "Serveur-2", "statut": true}
]
```

### Démarrer un serveur

```bash
curl -X PUT http://localhost:8080/api/serveurs/1/demarrer
```

### Créer un serveur via SOAP

```xml
POST http://localhost:8080/ws
Content-Type: text/xml

<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Body>
      <ser:creerServeurRequest>
         <ser:nom>Serveur-SOAP</ser:nom>
      </ser:creerServeurRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

---

## 📊 Formats de données

### Requête (JSON)
```json
{
  "nom": "string (requis, non vide)"
}
```

### Réponse Serveur (JSON)
```json
{
  "id": 1,
  "nom": "string",
  "statut": false
}
```

### Réponse Statut (JSON)
```json
{
  "id": 1,
  "statut": false,
  "statutTexte": "Arrêté"
}
```

### Erreur (JSON)
```json
{
  "error": "Message d'erreur"
}
```

---

## ⚙️ Règles métier

| Règle | Description |
|-------|-------------|
| **Nom unique** | Chaque serveur doit avoir un nom unique |
| **Statut initial** | Les serveurs sont créés avec `statut: false` (arrêté) |
| **Suppression** | Un serveur ne peut être supprimé que s'il est arrêté |
| **Valeurs du statut** | `false` = Arrêté, `true` = Démarré |

---

## 🔍 Comment utiliser cette documentation ?

### Pour développeurs

1. **Commencez par** : [GUIDE_REFERENCE_RAPIDE.md](GUIDE_REFERENCE_RAPIDE.md)
2. **Consultez** : [CONTRATS_COMMUNICATION_COMPLETS.md](CONTRATS_COMMUNICATION_COMPLETS.md) pour les détails
3. **Utilisez** : [TABLEAU_RECAPITULATIF.md](TABLEAU_RECAPITULATIF.md) comme référence

### Pour testeurs

1. **Ouvrez** : `http://localhost:8080/swagger-ui.html`
2. **Testez** : Les endpoints directement depuis Swagger UI
3. **Utilisez** : Les exemples curl de [GUIDE_REFERENCE_RAPIDE.md](GUIDE_REFERENCE_RAPIDE.md)

### Pour architectes

1. **Étudiez** : L'architecture dans [CONTRATS_COMMUNICATION_COMPLETS.md](CONTRATS_COMMUNICATION_COMPLETS.md)
2. **Analysez** : Les flux de données dans [TABLEAU_RECAPITULATIF.md](TABLEAU_RECAPITULATIF.md)

---

## 🛠️ Technologies

- **Framework** : Spring Boot 3.5.7
- **Java** : 17
- **Web Services** : Spring Web Services
- **Documentation** : SpringDoc OpenAPI 2.3.0
- **Base de données** : H2 / MySQL
- **Build** : Maven

---

## 📞 Support

- **Email** : support@soa-td1.com
- **Documentation** : Voir les fichiers `.md` dans ce répertoire

---

## 🎓 Points clés pour la compréhension

### Différence entre les services

1. **Service REST Principal** ⟹ Accès direct à la base de données (JPA)
2. **Service SOAP** ⟹ Enveloppe SOAP autour du Service REST Principal
3. **Middle-Service** ⟹ API REST qui traduit JSON → SOAP XML
4. **Service Consommateur** ⟹ API REST qui consomme le Middle-Service

### Flux complet (chaîne la plus longue)

```
Client
  ↓ (JSON)
Service Consommateur
  ↓ (JSON via HTTP)
Middle-Service
  ↓ (XML via SOAP)
Service SOAP
  ↓ (Appel direct)
Service REST Principal
  ↓ (JPA)
Base de données
```

---

**Version** : 1.0.0  
**Date de création** : 2024  
**Licence** : Apache 2.0
