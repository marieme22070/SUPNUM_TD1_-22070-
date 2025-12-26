# Contrats de Communication - Middle-Service

## Table des matières
1. [Vue d'ensemble](#vue-densemble)
2. [Contrats SOAP](#contrats-soap)
3. [Contrats REST (Middle-Service)](#contrats-rest-middle-service)
4. [Schémas de données](#schémas-de-données)
5. [Codes d'erreur](#codes-derreur)
6. [Exemples d'utilisation](#exemples-dutilisation)

---

## Vue d'ensemble

### Architecture
```
Client REST → Middle-Service (REST) → Service SOAP → Base de données
```

### URLs de base
- **Service SOAP** : `http://localhost:8080/ws`
- **WSDL SOAP** : `http://localhost:8080/ws/serveurs.wsdl`
- **API REST Middle-Service** : `http://localhost:8080/api/middle/serveurs`
- **Swagger UI** : `http://localhost:8080/swagger-ui.html`

### Namespace SOAP
```
http://soa.td1.com/serveurs
```

---

## Contrats SOAP

### 1. Créer un serveur

**Endpoint** : `http://localhost:8080/ws`  
**Action** : `creerServeurRequest`

#### Requête SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:creerServeurRequest>
         <ser:nom>Serveur-1</ser:nom>
      </ser:creerServeurRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Réponse SOAP (Succès)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:creerServeurResponse xmlns:ns2="http://soa.td1.com/serveurs">
         <ns2:serveur>
            <ns2:id>1</ns2:id>
            <ns2:nom>Serveur-1</ns2:nom>
            <ns2:statut>false</ns2:statut>
         </ns2:serveur>
      </ns2:creerServeurResponse>
   </soap:Body>
</soap:Envelope>
```

#### Schéma de requête
- **nom** (string, requis) : Nom du serveur à créer

#### Schéma de réponse
- **serveur** (object, requis) :
  - **id** (long) : Identifiant unique du serveur
  - **nom** (string) : Nom du serveur
  - **statut** (boolean) : Statut (false = arrêté, true = démarré)

---

### 2. Lister tous les serveurs

**Endpoint** : `http://localhost:8080/ws`  
**Action** : `listerServeursRequest`

#### Requête SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:listerServeursRequest/>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Réponse SOAP (Succès)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:listerServeursResponse xmlns:ns2="http://soa.td1.com/serveurs">
         <ns2:serveur>
            <ns2:id>1</ns2:id>
            <ns2:nom>Serveur-1</ns2:nom>
            <ns2:statut>false</ns2:statut>
         </ns2:serveur>
         <ns2:serveur>
            <ns2:id>2</ns2:id>
            <ns2:nom>Serveur-2</ns2:nom>
            <ns2:statut>true</ns2:statut>
         </ns2:serveur>
      </ns2:listerServeursResponse>
   </soap:Body>
</soap:Envelope>
```

#### Schéma de requête
- Aucun paramètre requis

#### Schéma de réponse
- **serveur** (array) : Liste des serveurs (peut être vide)
  - Chaque élément contient : id, nom, statut

---

### 3. Renommer un serveur

**Endpoint** : `http://localhost:8080/ws`  
**Action** : `renommerServeurRequest`

#### Requête SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:renommerServeurRequest>
         <ser:id>1</ser:id>
         <ser:nouveauNom>Serveur-Renommé</ser:nouveauNom>
      </ser:renommerServeurRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Réponse SOAP (Succès)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:renommerServeurResponse xmlns:ns2="http://soa.td1.com/serveurs">
         <ns2:serveur>
            <ns2:id>1</ns2:id>
            <ns2:nom>Serveur-Renommé</ns2:nom>
            <ns2:statut>false</ns2:statut>
         </ns2:serveur>
      </ns2:renommerServeurResponse>
   </soap:Body>
</soap:Envelope>
```

#### Schéma de requête
- **id** (long, requis) : Identifiant du serveur
- **nouveauNom** (string, requis) : Nouveau nom du serveur

#### Schéma de réponse
- **serveur** (object, requis) : Serveur mis à jour

---

### 4. Récupérer le statut d'un serveur

**Endpoint** : `http://localhost:8080/ws`  
**Action** : `getStatutRequest`

#### Requête SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:getStatutRequest>
         <ser:id>1</ser:id>
      </ser:getStatutRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Réponse SOAP (Succès)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:getStatutResponse xmlns:ns2="http://soa.td1.com/serveurs">
         <ns2:id>1</ns2:id>
         <ns2:statut>false</ns2:statut>
         <ns2:statutTexte>Arrêté</ns2:statutTexte>
      </ns2:getStatutResponse>
   </soap:Body>
</soap:Envelope>
```

#### Schéma de requête
- **id** (long, requis) : Identifiant du serveur

#### Schéma de réponse
- **id** (long) : Identifiant du serveur
- **statut** (boolean) : Statut (false = arrêté, true = démarré)
- **statutTexte** (string) : Statut en texte ("Arrêté" ou "Démarré")

---

### 5. Démarrer un serveur

**Endpoint** : `http://localhost:8080/ws`  
**Action** : `demarrerServeurRequest`

#### Requête SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:demarrerServeurRequest>
         <ser:id>1</ser:id>
      </ser:demarrerServeurRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Réponse SOAP (Succès)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:demarrerServeurResponse xmlns:ns2="http://soa.td1.com/serveurs">
         <ns2:serveur>
            <ns2:id>1</ns2:id>
            <ns2:nom>Serveur-1</ns2:nom>
            <ns2:statut>true</ns2:statut>
         </ns2:serveur>
      </ns2:demarrerServeurResponse>
   </soap:Body>
</soap:Envelope>
```

#### Schéma de requête
- **id** (long, requis) : Identifiant du serveur

#### Schéma de réponse
- **serveur** (object, requis) : Serveur avec statut mis à jour à true

---

### 6. Arrêter un serveur

**Endpoint** : `http://localhost:8080/ws`  
**Action** : `arreterServeurRequest`

#### Requête SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:arreterServeurRequest>
         <ser:id>1</ser:id>
      </ser:arreterServeurRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Réponse SOAP (Succès)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:arreterServeurResponse xmlns:ns2="http://soa.td1.com/serveurs">
         <ns2:serveur>
            <ns2:id>1</ns2:id>
            <ns2:nom>Serveur-1</ns2:nom>
            <ns2:statut>false</ns2:statut>
         </ns2:serveur>
      </ns2:arreterServeurResponse>
   </soap:Body>
</soap:Envelope>
```

#### Schéma de requête
- **id** (long, requis) : Identifiant du serveur

#### Schéma de réponse
- **serveur** (object, requis) : Serveur avec statut mis à jour à false

---

### 7. Supprimer un serveur

**Endpoint** : `http://localhost:8080/ws`  
**Action** : `supprimerServeurRequest`

#### Requête SOAP
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:supprimerServeurRequest>
         <ser:id>1</ser:id>
      </ser:supprimerServeurRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

#### Réponse SOAP (Succès)
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:supprimerServeurResponse xmlns:ns2="http://soa.td1.com/serveurs">
         <ns2:message>Serveur supprimé avec succès</ns2:message>
      </ns2:supprimerServeurResponse>
   </soap:Body>
</soap:Envelope>
```

#### Schéma de requête
- **id** (long, requis) : Identifiant du serveur

#### Schéma de réponse
- **message** (string, requis) : Message de confirmation

**Note** : Un serveur ne peut être supprimé que s'il est arrêté (statut = false).

---

## Contrats REST (Middle-Service)

### Base URL
```
http://localhost:8080/api/middle/serveurs
```

### Headers requis
```
Content-Type: application/json
Accept: application/json
```

---

### 1. Créer un serveur

**Endpoint** : `POST /api/middle/serveurs`

#### Requête
```http
POST /api/middle/serveurs HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "nom": "Serveur-1"
}
```

#### Réponse (201 Created)
```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": false
}
```

#### Réponse (400 Bad Request)
```json
{
  "error": "Erreur lors de la création du serveur: Un serveur avec le nom 'Serveur-1' existe déjà"
}
```

---

### 2. Lister tous les serveurs

**Endpoint** : `GET /api/middle/serveurs`

#### Requête
```http
GET /api/middle/serveurs HTTP/1.1
Host: localhost:8080
Accept: application/json
```

#### Réponse (200 OK)
```json
[
  {
    "id": 1,
    "nom": "Serveur-1",
    "statut": false
  },
  {
    "id": 2,
    "nom": "Serveur-2",
    "statut": true
  }
]
```

---

### 3. Renommer un serveur

**Endpoint** : `PUT /api/middle/serveurs/{id}/renommer`

#### Requête
```http
PUT /api/middle/serveurs/1/renommer HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "nom": "Serveur-Renommé"
}
```

#### Réponse (200 OK)
```json
{
  "id": 1,
  "nom": "Serveur-Renommé",
  "statut": false
}
```

#### Réponse (400 Bad Request)
```json
{
  "error": "Erreur lors du renommage: Serveur avec l'ID 1 non trouvé"
}
```

---

### 4. Récupérer le statut d'un serveur

**Endpoint** : `GET /api/middle/serveurs/{id}/statut`

#### Requête
```http
GET /api/middle/serveurs/1/statut HTTP/1.1
Host: localhost:8080
Accept: application/json
```

#### Réponse (200 OK)
```json
{
  "id": 1,
  "statut": false,
  "statutTexte": "Arrêté"
}
```

#### Réponse (400 Bad Request)
```json
{
  "error": "Erreur lors de la récupération du statut: Serveur avec l'ID 1 non trouvé"
}
```

---

### 5. Démarrer un serveur

**Endpoint** : `PUT /api/middle/serveurs/{id}/demarrer`

#### Requête
```http
PUT /api/middle/serveurs/1/demarrer HTTP/1.1
Host: localhost:8080
```

#### Réponse (200 OK)
```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": true
}
```

#### Réponse (400 Bad Request)
```json
{
  "error": "Erreur lors du démarrage: Serveur avec l'ID 1 non trouvé"
}
```

---

### 6. Arrêter un serveur

**Endpoint** : `PUT /api/middle/serveurs/{id}/arreter`

#### Requête
```http
PUT /api/middle/serveurs/1/arreter HTTP/1.1
Host: localhost:8080
```

#### Réponse (200 OK)
```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": false
}
```

#### Réponse (400 Bad Request)
```json
{
  "error": "Erreur lors de l'arrêt: Serveur avec l'ID 1 non trouvé"
}
```

---

### 7. Supprimer un serveur

**Endpoint** : `DELETE /api/middle/serveurs/{id}`

#### Requête
```http
DELETE /api/middle/serveurs/1 HTTP/1.1
Host: localhost:8080
```

#### Réponse (200 OK)
```json
{
  "message": "Serveur supprimé avec succès"
}
```

#### Réponse (400 Bad Request)
```json
{
  "error": "Erreur lors de la suppression: Impossible de supprimer le serveur. Le serveur est en cours d'exécution (statut = true)"
}
```

---

## Schémas de données

### ServeurType (SOAP)
```xml
<xs:complexType name="serveur">
    <xs:sequence>
        <xs:element name="id" type="xs:long"/>
        <xs:element name="nom" type="xs:string"/>
        <xs:element name="statut" type="xs:boolean"/>
    </xs:sequence>
</xs:complexType>
```

### ServeurResponseDTO (REST)
```json
{
  "id": "number (long)",
  "nom": "string",
  "statut": "boolean"
}
```

### ServeurRequestDTO (REST)
```json
{
  "nom": "string (requis, non vide)"
}
```

### StatutResponseDTO (REST)
```json
{
  "id": "number (long)",
  "statut": "boolean",
  "statutTexte": "string"
}
```

### ErrorResponseDTO (REST)
```json
{
  "error": "string"
}
```

### MessageResponseDTO (REST)
```json
{
  "message": "string"
}
```

---

## Codes d'erreur

### Codes HTTP REST

| Code | Signification | Description |
|------|---------------|-------------|
| 200 | OK | Requête réussie |
| 201 | Created | Ressource créée avec succès |
| 400 | Bad Request | Erreur de validation ou logique métier |
| 500 | Internal Server Error | Erreur serveur interne |

### Erreurs SOAP

Les erreurs SOAP sont retournées sous forme de `SoapFault` avec :
- **Code** : `Server` (erreur serveur)
- **Message** : Description de l'erreur

### Messages d'erreur courants

| Message | Cause | Solution |
|---------|-------|----------|
| "Un serveur avec le nom 'X' existe déjà" | Nom du serveur déjà utilisé | Utiliser un nom différent |
| "Serveur avec l'ID X non trouvé" | ID inexistant | Vérifier l'ID du serveur |
| "Impossible de supprimer le serveur. Le serveur est en cours d'exécution" | Tentative de suppression d'un serveur démarré | Arrêter le serveur avant suppression |
| "Erreur de communication avec le service SOAP" | Service SOAP inaccessible | Vérifier que le service SOAP est démarré |
| "Erreur SOAP lors de..." | Erreur lors de l'appel SOAP | Vérifier les logs du service SOAP |

---

## Exemples d'utilisation

### Exemple 1 : Créer et démarrer un serveur (REST)

```bash
# 1. Créer un serveur
curl -X POST http://localhost:8080/api/middle/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "MonServeur"}'

# Réponse: {"id":1,"nom":"MonServeur","statut":false}

# 2. Démarrer le serveur
curl -X PUT http://localhost:8080/api/middle/serveurs/1/demarrer

# Réponse: {"id":1,"nom":"MonServeur","statut":true}
```

### Exemple 2 : Lister et supprimer (REST)

```bash
# 1. Lister tous les serveurs
curl -X GET http://localhost:8080/api/middle/serveurs

# 2. Arrêter un serveur
curl -X PUT http://localhost:8080/api/middle/serveurs/1/arreter

# 3. Supprimer le serveur
curl -X DELETE http://localhost:8080/api/middle/serveurs/1
```

### Exemple 3 : Appel SOAP direct (avec SoapUI ou Postman)

1. **URL** : `http://localhost:8080/ws`
2. **Action SOAP** : `http://soa.td1.com/serveurs/creerServeurRequest`
3. **Body** :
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

### Exemple 4 : Utilisation avec JavaScript (fetch)

```javascript
// Créer un serveur
fetch('http://localhost:8080/api/middle/serveurs', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({ nom: 'Serveur-JS' })
})
.then(response => response.json())
.then(data => console.log('Serveur créé:', data));

// Lister les serveurs
fetch('http://localhost:8080/api/middle/serveurs')
  .then(response => response.json())
  .then(data => console.log('Liste des serveurs:', data));
```

---

## Documentation interactive

### Swagger UI
Accédez à la documentation interactive Swagger à :
```
http://localhost:8080/swagger-ui.html
```

### WSDL SOAP
Le WSDL du service SOAP est disponible à :
```
http://localhost:8080/ws/serveurs.wsdl
```

---

## Notes importantes

1. **Statut des serveurs** :
   - `false` = Arrêté (peut être supprimé)
   - `true` = Démarré (ne peut pas être supprimé)

2. **Validation** :
   - Le nom du serveur est obligatoire et doit être unique
   - L'ID doit être un nombre positif

3. **Transactions** :
   - Toutes les opérations sont transactionnelles
   - En cas d'erreur, les modifications sont annulées

4. **Performance** :
   - Le middle-service fait un appel SOAP pour chaque requête REST
   - Les appels sont synchrones

---

**Version** : 1.0.0  
**Dernière mise à jour** : 2024

