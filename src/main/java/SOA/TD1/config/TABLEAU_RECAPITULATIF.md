# Tableau Récapitulatif des Contrats de Communication

## Vue d'ensemble des endpoints par service

### Service REST Principal (`/api/serveurs`)

| # | Méthode | Endpoint | Paramètres | Corps (Body) | Réponse Succès | Code |
|---|---------|----------|------------|--------------|----------------|------|
| 1 | `POST` | `/api/serveurs` | - | `{"nom":"string"}` | `ServeurResponseDTO` | 201 |
| 2 | `GET` | `/api/serveurs` | - | - | `List<ServeurResponseDTO>` | 200 |
| 3 | `PUT` | `/api/serveurs/{id}/renommer` | `id` (path) | `{"nom":"string"}` | `ServeurResponseDTO` | 200 |
| 4 | `GET` | `/api/serveurs/{id}/statut` | `id` (path) | - | `StatutResponseDTO` | 200 |
| 5 | `PUT` | `/api/serveurs/{id}/demarrer` | `id` (path) | - | `ServeurResponseDTO` | 200 |
| 6 | `PUT` | `/api/serveurs/{id}/arreter` | `id` (path) | - | `ServeurResponseDTO` | 200 |
| 7 | `DELETE` | `/api/serveurs/{id}` | `id` (path) | - | `MessageResponseDTO` | 200 |

---

### Service SOAP (`/ws`)

| # | Action SOAP | Paramètres d'entrée | Type Réponse | Namespace |
|---|-------------|---------------------|--------------|-----------|
| 1 | `creerServeurRequest` | `nom` (string) | `serveurType` | `http://soa.td1.com/serveurs` |
| 2 | `listerServeursRequest` | - | `List<serveurType>` | `http://soa.td1.com/serveurs` |
| 3 | `renommerServeurRequest` | `id` (long), `nouveauNom` (string) | `serveurType` | `http://soa.td1.com/serveurs` |
| 4 | `getStatutRequest` | `id` (long) | `GetStatutResponse` | `http://soa.td1.com/serveurs` |
| 5 | `demarrerServeurRequest` | `id` (long) | `serveurType` | `http://soa.td1.com/serveurs` |
| 6 | `arreterServeurRequest` | `id` (long) | `serveurType` | `http://soa.td1.com/serveurs` |
| 7 | `supprimerServeurRequest` | `id` (long) | `message` (string) | `http://soa.td1.com/serveurs` |

---

### Middle-Service (`/api/middle/serveurs`)

| # | Méthode | Endpoint | Paramètres | Corps (Body) | Réponse Succès | Backend |
|---|---------|----------|------------|--------------|----------------|---------|
| 1 | `POST` | `/api/middle/serveurs` | - | `{"nom":"string"}` | `ServeurResponseDTO` | SOAP |
| 2 | `GET` | `/api/middle/serveurs` | - | - | `List<ServeurResponseDTO>` | SOAP |
| 3 | `PUT` | `/api/middle/serveurs/{id}/renommer` | `id` (path) | `{"nom":"string"}` | `ServeurResponseDTO` | SOAP |
| 4 | `GET` | `/api/middle/serveurs/{id}/statut` | `id` (path) | - | `StatutResponseDTO` | SOAP |
| 5 | `PUT` | `/api/middle/serveurs/{id}/demarrer` | `id` (path) | - | `ServeurResponseDTO` | SOAP |
| 6 | `PUT` | `/api/middle/serveurs/{id}/arreter` | `id` (path) | - | `ServeurResponseDTO` | SOAP |
| 7 | `DELETE` | `/api/middle/serveurs/{id}` | `id` (path) | - | `MessageResponseDTO` | SOAP |

---

### Service Consommateur (`/api/consommateur/serveurs`)

| # | Méthode | Endpoint | Paramètres | Corps (Body) | Réponse Succès | Backend |
|---|---------|----------|------------|--------------|----------------|---------|
| 1 | `POST` | `/api/consommateur/serveurs` | - | `{"nom":"string"}` | `ServeurResponseDTO` | Middle-Service |
| 2 | `GET` | `/api/consommateur/serveurs` | - | - | `List<ServeurResponseDTO>` | Middle-Service |
| 3 | `PUT` | `/api/consommateur/serveurs/{id}/renommer` | `id` (path) | `{"nom":"string"}` | `ServeurResponseDTO` | Middle-Service |
| 4 | `GET` | `/api/consommateur/serveurs/{id}/statut` | `id` (path) | - | `StatutResponseDTO` | Middle-Service |
| 5 | `PUT` | `/api/consommateur/serveurs/{id}/demarrer` | `id` (path) | - | `ServeurResponseDTO` | Middle-Service |
| 6 | `PUT` | `/api/consommateur/serveurs/{id}/arreter` | `id` (path) | - | `ServeurResponseDTO` | Middle-Service |
| 7 | `DELETE` | `/api/consommateur/serveurs/{id}` | `id` (path) | - | `MessageResponseDTO` | Middle-Service |

---

## Schémas de données JSON

### ServeurRequestDTO
```json
{
  "nom": "string (requis, non vide)"
}
```

### ServeurResponseDTO
```json
{
  "id": 1,
  "nom": "string",
  "statut": false
}
```

### StatutResponseDTO
```json
{
  "id": 1,
  "statut": false,
  "statutTexte": "Arrêté"
}
```

### ErrorResponseDTO
```json
{
  "error": "string"
}
```

### MessageResponseDTO
```json
{
  "message": "string"
}
```

---

## Schémas de données XML (SOAP)

### serveurType
```xml
<ns2:serveur>
  <ns2:id>1</ns2:id>
  <ns2:nom>string</ns2:nom>
  <ns2:statut>false</ns2:statut>
</ns2:serveur>
```

### GetStatutResponse
```xml
<ns2:getStatutResponse>
  <ns2:id>1</ns2:id>
  <ns2:statut>false</ns2:statut>
  <ns2:statutTexte>Arrêté</ns2:statutTexte>
</ns2:getStatutResponse>
```

---

## Codes de statut HTTP

| Code | Nom | Utilisation |
|------|-----|-------------|
| 200 | OK | Opération réussie (GET, PUT, DELETE) |
| 201 | Created | Ressource créée avec succès (POST) |
| 400 | Bad Request | Erreur de validation ou règle métier |
| 500 | Internal Server Error | Erreur technique serveur |

---

## Messages d'erreur courants

| Message d'erreur | Code | Cause | Solution |
|------------------|------|-------|----------|
| "Le nom du serveur est obligatoire" | 400 | Champ `nom` vide/absent | Fournir un nom |
| "Un serveur avec le nom 'X' existe déjà" | 400 | Nom déjà utilisé | Utiliser un autre nom |
| "Serveur avec l'ID X non trouvé" | 400 | ID inexistant | Vérifier l'ID |
| "Impossible de supprimer le serveur..." | 400 | Serveur démarré | Arrêter avant suppression |
| "Erreur de communication avec le service SOAP" | 500 | Service SOAP down | Vérifier le service |

---

## Flux de données par service

### Service REST Principal
```
Client → REST Controller → Service → JPA Repository → Base de données
```

### Service SOAP
```
Client SOAP → SOAP Endpoint → Service → REST Controller → JPA → DB
```

### Middle-Service
```
Client REST → REST Controller → SOAP Client → Service SOAP → REST → JPA → DB
```

### Service Consommateur
```
Client REST → REST Controller → REST Client → Middle-Service → SOAP → REST → JPA → DB
```

---

## Validation des données

### ServeurRequestDTO

| Champ | Type | Requis | Validation | Message d'erreur |
|-------|------|--------|------------|------------------|
| `nom` | string | Oui | `@NotBlank` | "Le nom du serveur est obligatoire" |

### Paramètres Path

| Paramètre | Type | Validation | Description |
|-----------|------|------------|-------------|
| `id` | long | Positif | Identifiant du serveur |

---

## Règles métier

| Règle | Description | Impact |
|-------|-------------|--------|
| **Nom unique** | Chaque serveur doit avoir un nom unique | Erreur 400 si doublon |
| **Statut initial** | Serveur créé avec `statut: false` | Toujours arrêté à la création |
| **Suppression conditionnelle** | Suppression possible si `statut: false` | Erreur 400 si `statut: true` |
| **Valeurs du statut** | `false` = Arrêté, `true` = Démarré | Gestion du cycle de vie |

---

## Comparaison des protocoles

| Critère | REST (JSON) | SOAP (XML) |
|---------|-------------|------------|
| **Format** | JSON | XML |
| **Protocole** | HTTP | HTTP + SOAP |
| **Lisibilité** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ |
| **Verbosité** | Compact | Verbeux |
| **Typage** | Dynamique | Strict (XSD) |
| **Documentation** | OpenAPI/Swagger | WSDL |
| **Outils** | curl, Postman | SoapUI, Postman |

---

## Endpoints de documentation

| Type | URL | Description |
|------|-----|-------------|
| **Swagger UI** | `http://localhost:8080/swagger-ui.html` | Documentation interactive REST |
| **OpenAPI JSON** | `http://localhost:8080/v3/api-docs` | Spécification OpenAPI |
| **WSDL** | `http://localhost:8080/ws/serveurs.wsdl` | Définition du service SOAP |

---

## Technologies utilisées

| Composant | Technologie | Version |
|-----------|-------------|---------|
| **Framework** | Spring Boot | 3.5.7 |
| **Java** | OpenJDK | 17 |
| **Web Services** | Spring Web Services | - |
| **Documentation API** | SpringDoc OpenAPI | 2.3.0 |
| **Validation** | Jakarta Validation | - |
| **Persistence** | Spring Data JPA | - |
| **Base de données** | H2 / MySQL | - |
| **Build Tool** | Maven | - |

---

**Version** : 1.0.0  
**Dernière mise à jour** : 2024
