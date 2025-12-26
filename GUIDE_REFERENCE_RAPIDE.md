# Guide de Référence Rapide - API Services

## 🚀 Démarrage rapide

### URLs essentielles

```
┌─────────────────────────────────────────────────────────────────────┐
│ Swagger UI:  http://localhost:8080/swagger-ui.html                 │
│ WSDL SOAP:   http://localhost:8080/ws/serveurs.wsdl                │
└─────────────────────────────────────────────────────────────────────┘
```

### Services disponibles

| Service | Base URL | Type |
|---------|----------|------|
| REST Principal | `http://localhost:8080/api/serveurs` | REST/JSON |
| Middle-Service | `http://localhost:8080/api/middle/serveurs` | REST/JSON |
| Consommateur | `http://localhost:8080/api/consommateur/serveurs` | REST/JSON |
| SOAP | `http://localhost:8080/ws` | SOAP/XML |

---

## 📋 Endpoints REST - Référence rapide

> **Note** : Tous les services REST (Principal, Middle, Consommateur) exposent les mêmes endpoints, seule la base URL change.

### 1️⃣ Créer un serveur
```bash
POST /{base_url}
Content-Type: application/json

{"nom": "Serveur-1"}
```
**Réponse** : `201 Created` → `{"id":1,"nom":"Serveur-1","statut":false}`

---

### 2️⃣ Lister tous les serveurs
```bash
GET /{base_url}
```
**Réponse** : `200 OK` → `[{"id":1,"nom":"Serveur-1","statut":false}, ...]`

---

### 3️⃣ Renommer un serveur
```bash
PUT /{base_url}/{id}/renommer
Content-Type: application/json

{"nom": "NouveauNom"}
```
**Réponse** : `200 OK` → `{"id":1,"nom":"NouveauNom","statut":false}`

---

### 4️⃣ Récupérer le statut
```bash
GET /{base_url}/{id}/statut
```
**Réponse** : `200 OK` → `{"id":1,"statut":false,"statutTexte":"Arrêté"}`

---

### 5️⃣ Démarrer un serveur
```bash
PUT /{base_url}/{id}/demarrer
```
**Réponse** : `200 OK` → `{"id":1,"nom":"Serveur-1","statut":true}`

---

### 6️⃣ Arrêter un serveur
```bash
PUT /{base_url}/{id}/arreter
```
**Réponse** : `200 OK` → `{"id":1,"nom":"Serveur-1","statut":false}`

---

### 7️⃣ Supprimer un serveur
```bash
DELETE /{base_url}/{id}
```
**Réponse** : `200 OK` → `{"message":"Serveur supprimé avec succès"}`

⚠️ **Important** : Le serveur doit être arrêté (`statut: false`)

---

## 🧪 Exemples curl complets

### Service REST Principal

```bash
# Créer
curl -X POST http://localhost:8080/api/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-1"}'

# Lister
curl -X GET http://localhost:8080/api/serveurs

# Renommer
curl -X PUT http://localhost:8080/api/serveurs/1/renommer \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-Prod"}'

# Statut
curl -X GET http://localhost:8080/api/serveurs/1/statut

# Démarrer
curl -X PUT http://localhost:8080/api/serveurs/1/demarrer

# Arrêter
curl -X PUT http://localhost:8080/api/serveurs/1/arreter

# Supprimer
curl -X DELETE http://localhost:8080/api/serveurs/1
```

### Middle-Service

```bash
# Remplacer /api/serveurs par /api/middle/serveurs
curl -X POST http://localhost:8080/api/middle/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-Middle"}'
```

### Service Consommateur

```bash
# Remplacer /api/serveurs par /api/consommateur/serveurs
curl -X POST http://localhost:8080/api/consommateur/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-Consommateur"}'
```

---

## 🧼 SOAP - Référence rapide

### Endpoint SOAP
```
http://localhost:8080/ws
```

### Namespace
```
http://soa.td1.com/serveurs
```

### Actions SOAP disponibles

1. `creerServeurRequest`
2. `listerServeursRequest`
3. `renommerServeurRequest`
4. `getStatutRequest`
5. `demarrerServeurRequest`
6. `arreterServeurRequest`
7. `supprimerServeurRequest`

### Exemple : Créer un serveur via SOAP

**URL** : `http://localhost:8080/ws`  
**Content-Type** : `text/xml; charset=utf-8`  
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

## 📊 Schémas JSON

### ServeurRequestDTO (Entrée)
```json
{
  "nom": "string (requis, non vide)"
}
```

### ServeurResponseDTO (Sortie)
```json
{
  "id": 1,
  "nom": "string",
  "statut": false
}
```

### StatutResponseDTO (Sortie)
```json
{
  "id": 1,
  "statut": false,
  "statutTexte": "Arrêté"
}
```

### ErrorResponseDTO (Erreur)
```json
{
  "error": "Message d'erreur"
}
```

### MessageResponseDTO (Confirmation)
```json
{
  "message": "Message de confirmation"
}
```

---

## 🚨 Codes HTTP et erreurs

| Code | Nom | Utilisation |
|------|-----|-------------|
| 200 | OK | Requête réussie |
| 201 | Created | Ressource créée |
| 400 | Bad Request | Erreur de validation |
| 500 | Internal Server Error | Erreur serveur |

### Erreurs courantes

| Erreur | Solution |
|--------|----------|
| "Le nom du serveur est obligatoire" | Fournir un nom valide |
| "Un serveur avec le nom 'X' existe déjà" | Utiliser un nom différent |
| "Serveur avec l'ID X non trouvé" | Vérifier l'ID |
| "Impossible de supprimer le serveur..." | Arrêter le serveur avant suppression |

---

## 🔄 Workflow typique

```bash
# 1. Créer un serveur
curl -X POST http://localhost:8080/api/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "MonServeur"}'

# 2. Vérifier le statut
curl -X GET http://localhost:8080/api/serveurs/1/statut

# 3. Démarrer le serveur
curl -X PUT http://localhost:8080/api/serveurs/1/demarrer

# 4. Travailler avec le serveur
# ...

# 5. Arrêter le serveur
curl -X PUT http://localhost:8080/api/serveurs/1/arreter

# 6. Supprimer le serveur
curl -X DELETE http://localhost:8080/api/serveurs/1
```

---

## 🔗 Architecture des services

```
Client HTTP
    │
    ├─→ Service REST Principal (/api/serveurs)
    │   └─→ Base de données (JPA)
    │
    ├─→ Service Consommateur (/api/consommateur/serveurs)
    │   └─→ Middle-Service (/api/middle/serveurs)
    │       └─→ Service SOAP (/ws)
    │           └─→ Service REST Principal
    │               └─→ Base de données
    │
    └─→ Service SOAP direct (/ws)
        └─→ Service REST Principal
            └─→ Base de données
```

---

## 📝 Points importants

### Règles métier

- **Nom unique** : Chaque serveur doit avoir un nom unique
- **Statut initial** : Serveur créé avec `statut: false` (arrêté)
- **Suppression** : Possible uniquement si `statut: false`
- **Valeurs statut** :
  - `false` = Arrêté (peut être supprimé)
  - `true` = Démarré (ne peut pas être supprimé)

### Headers HTTP requis

```http
Content-Type: application/json
Accept: application/json
```

---

## 🔍 Outils de test

### Swagger UI
- URL : `http://localhost:8080/swagger-ui.html`
- Documentation interactive et tests en direct

### SoapUI / Postman
- Importer le WSDL : `http://localhost:8080/ws/serveurs.wsdl`
- Tester les opérations SOAP

### cURL
- Ligne de commande pour tests rapides
- Voir exemples ci-dessus

---

## 📚 Documentation complète

Pour plus de détails, consultez :
- **Contrats complets** : `CONTRATS_COMMUNICATION_COMPLETS.md`
- **Service Consommateur** : `SERVICE_CONSOMMATEUR.md`
- **Dépannage** : `TROUBLESHOOTING.md`

---

**Version** : 1.0.0  
**Framework** : Spring Boot 3.5.7  
**Java** : 17
