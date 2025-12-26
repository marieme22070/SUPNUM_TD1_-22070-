# Référence Rapide - API Middle-Service

## URLs de base
- **REST API Consommateur** : `http://localhost:8080/api/consommateur/serveurs`
- **REST API Middle-Service** : `http://localhost:8080/api/middle/serveurs`
- **SOAP Service** : `http://localhost:8080/ws`
- **WSDL** : `http://localhost:8080/ws/serveurs.wsdl`
- **Swagger UI** : `http://localhost:8080/swagger-ui.html`

---

## Endpoints REST

### 1. POST /api/middle/serveurs
**Créer un serveur**

```bash
curl -X POST http://localhost:8080/api/middle/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-1"}'
```

**Réponse** : `201 Created`
```json
{"id": 1, "nom": "Serveur-1", "statut": false}
```

---

### 2. GET /api/middle/serveurs
**Lister tous les serveurs**

```bash
curl -X GET http://localhost:8080/api/middle/serveurs
```

**Réponse** : `200 OK`
```json
[{"id": 1, "nom": "Serveur-1", "statut": false}]
```

---

### 3. PUT /api/middle/serveurs/{id}/renommer
**Renommer un serveur**

```bash
curl -X PUT http://localhost:8080/api/middle/serveurs/1/renommer \
  -H "Content-Type: application/json" \
  -d '{"nom": "NouveauNom"}'
```

**Réponse** : `200 OK`
```json
{"id": 1, "nom": "NouveauNom", "statut": false}
```

---

### 4. GET /api/middle/serveurs/{id}/statut
**Récupérer le statut**

```bash
curl -X GET http://localhost:8080/api/middle/serveurs/1/statut
```

**Réponse** : `200 OK`
```json
{"id": 1, "statut": false, "statutTexte": "Arrêté"}
```

---

### 5. PUT /api/middle/serveurs/{id}/demarrer
**Démarrer un serveur**

```bash
curl -X PUT http://localhost:8080/api/middle/serveurs/1/demarrer
```

**Réponse** : `200 OK`
```json
{"id": 1, "nom": "Serveur-1", "statut": true}
```

---

### 6. PUT /api/middle/serveurs/{id}/arreter
**Arrêter un serveur**

```bash
curl -X PUT http://localhost:8080/api/middle/serveurs/1/arreter
```

**Réponse** : `200 OK`
```json
{"id": 1, "nom": "Serveur-1", "statut": false}
```

---

### 7. DELETE /api/middle/serveurs/{id}
**Supprimer un serveur**

```bash
curl -X DELETE http://localhost:8080/api/middle/serveurs/1
```

**Réponse** : `200 OK`
```json
{"message": "Serveur supprimé avec succès"}
```

**Note** : Le serveur doit être arrêté (statut = false) pour être supprimé.

---

## Endpoints SOAP

### Namespace
```
http://soa.td1.com/serveurs
```

### Actions disponibles
1. `creerServeurRequest`
2. `listerServeursRequest`
3. `renommerServeurRequest`
4. `getStatutRequest`
5. `demarrerServeurRequest`
6. `arreterServeurRequest`
7. `supprimerServeurRequest`

### Exemple SOAP (creerServeurRequest)

**URL** : `http://localhost:8080/ws`  
**SOAPAction** : `http://soa.td1.com/serveurs/creerServeurRequest`

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:creerServeurRequest>
         <ser:nom>Serveur-SOAP</ser:nom>
      </ser:creerServeurRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

---

## Codes d'erreur

| Code | Description |
|------|-------------|
| 200 | Succès |
| 201 | Créé avec succès |
| 400 | Erreur de validation/logique |
| 500 | Erreur serveur |

**Format d'erreur** :
```json
{"error": "Message d'erreur détaillé"}
```

---

## Schémas JSON

### ServeurResponseDTO
```json
{
  "id": 1,
  "nom": "string",
  "statut": false
}
```

### ServeurRequestDTO
```json
{
  "nom": "string"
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

---

## Workflow typique

```bash
# 1. Créer un serveur
curl -X POST http://localhost:8080/api/middle/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "MonServeur"}'

# 2. Vérifier le statut
curl -X GET http://localhost:8080/api/middle/serveurs/1/statut

# 3. Démarrer le serveur
curl -X PUT http://localhost:8080/api/middle/serveurs/1/demarrer

# 4. Arrêter le serveur
curl -X PUT http://localhost:8080/api/middle/serveurs/1/arreter

# 5. Supprimer le serveur
curl -X DELETE http://localhost:8080/api/middle/serveurs/1
```

---

## Service Consommateur

Le service consommateur expose les mêmes endpoints que le middle-service, mais avec le préfixe `/api/consommateur/serveurs`.

### Exemple : Créer un serveur via le consommateur

```bash
curl -X POST http://localhost:8080/api/consommateur/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-Consommateur"}'
```

**Architecture** :
```
Client → Service Consommateur → Middle-Service → Service SOAP → Base de données
```

**Pour plus de détails** : 
- Contrats complets : `CONTRATS_COMMUNICATION.md`
- Service Consommateur : `SERVICE_CONSOMMATEUR.md`

