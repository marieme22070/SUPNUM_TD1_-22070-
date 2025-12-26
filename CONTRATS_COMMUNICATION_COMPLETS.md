# Contrats de Communication - Architecture Complète

## Table des matières
1. [Vue d'ensemble de l'architecture](#vue-densemble-de-larchitecture)
2. [Service REST Principal (CRUD)](#service-rest-principal-crud)
3. [Service SOAP](#service-soap)
4. [Middle-Service (REST → SOAP)](#middle-service-rest--soap)
5. [Service Consommateur (REST → REST)](#service-consommateur-rest--rest)
6. [Schémas de données](#schémas-de-données)
7. [Codes de statut et erreurs](#codes-de-statut-et-erreurs)
8. [Documentation interactive](#documentation-interactive)

---

## Vue d'ensemble de l'architecture

### Architecture en couches

```
┌─────────────────────────────────────────────────────────────┐
│ Client HTTP (Postman, curl, navigateur web, etc.)          │
└─────────────────────────────────────────────────────────────┘
                            │
        ┌───────────────────┴────────────────────┐
        │                                        │
        ▼                                        ▼
┌────────────────────┐              ┌─────────────────────────┐
│ Service            │              │ Service                 │
│ Consommateur REST  │──────────────│ Middle-Service REST     │
│ /api/consommateur  │   REST API   │ /api/middle             │
└────────────────────┘              └─────────────────────────┘
                                                │
                                                │ SOAP
                                                ▼
                                    ┌─────────────────────────┐
                                    │ Service SOAP            │
                                    │ /ws                     │
                                    └─────────────────────────┘
                                                │
                                                ▼
                          ┌──────────────────────────────────────┐
                          │ Service REST Principal (CRUD)        │
                          │ /api/serveurs                        │
                          └──────────────────────────────────────┘
                                                │
                                                ▼
                                    ┌─────────────────────────┐
                                    │ Base de données         │
                                    │ (H2 / MySQL)            │
                                    └─────────────────────────┘
```

### URLs des services

| Service | URL de base | Type | Description |
|---------|-------------|------|-------------|
| **Service REST Principal** | `http://localhost:8080/api/serveurs` | REST | CRUD direct sur base de données |
| **Service SOAP** | `http://localhost:8080/ws` | SOAP | Interface SOAP (consommé par Middle-Service) |
| **Middle-Service** | `http://localhost:8080/api/middle/serveurs` | REST | Consomme le service SOAP |
| **Service Consommateur** | `http://localhost:8080/api/consommateur/serveurs` | REST | Consomme le Middle-Service |
| **WSDL** | `http://localhost:8080/ws/serveurs.wsdl` | XML | Définition du service SOAP |
| **Swagger UI** | `http://localhost:8080/swagger-ui.html` | HTML | Documentation interactive OpenAPI |

### Headers HTTP requis

Pour tous les services REST :
```http
Content-Type: application/json
Accept: application/json
```

---

## Service REST Principal (CRUD)

> **Base URI** : `/api/serveurs`  
> **Format** : JSON  
> **Méthodes** : GET, POST, PUT, DELETE

Ce service expose des endpoints REST classiques pour gérer directement les serveurs dans la base de données.

### 1. Créer un serveur

**Endpoint** : `POST /api/serveurs`

#### Requête

```http
POST /api/serveurs HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "nom": "Serveur-1"
}
```

#### Réponse succès (201 Created)

```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": false
}
```

#### Réponse erreur (400 Bad Request)

```json
{
  "error": "Un serveur avec le nom 'Serveur-1' existe déjà"
}
```

#### Paramètres

| Paramètre | Type | Requis | Description |
|-----------|------|--------|-------------|
| `nom` | string | Oui | Nom unique du serveur |

#### Exemple curl

```bash
curl -X POST http://localhost:8080/api/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-1"}'
```

---

### 2. Lister tous les serveurs

**Endpoint** : `GET /api/serveurs`

#### Requête

```http
GET /api/serveurs HTTP/1.1
Host: localhost:8080
Accept: application/json
```

#### Réponse succès (200 OK)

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

#### Exemple curl

```bash
curl -X GET http://localhost:8080/api/serveurs
```

---

### 3. Renommer un serveur

**Endpoint** : `PUT /api/serveurs/{id}/renommer`

#### Requête

```http
PUT /api/serveurs/1/renommer HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "nom": "Serveur-Renommé"
}
```

#### Réponse succès (200 OK)

```json
{
  "id": 1,
  "nom": "Serveur-Renommé",
  "statut": false
}
```

#### Paramètres

| Paramètre | Emplacement | Type | Requis | Description |
|-----------|-------------|------|--------|-------------|
| `id` | Path | long | Oui | Identifiant du serveur |
| `nom` | Body | string | Oui | Nouveau nom unique |

#### Exemple curl

```bash
curl -X PUT http://localhost:8080/api/serveurs/1/renommer \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-Renommé"}'
```

---

### 4. Récupérer le statut d'un serveur

**Endpoint** : `GET /api/serveurs/{id}/statut`

#### Requête

```http
GET /api/serveurs/1/statut HTTP/1.1
Host: localhost:8080
Accept: application/json
```

#### Réponse succès (200 OK)

```json
{
  "id": 1,
  "statut": false,
  "statutTexte": "Arrêté"
}
```

#### Paramètres

| Paramètre | Emplacement | Type | Requis | Description |
|-----------|-------------|------|--------|-------------|
| `id` | Path | long | Oui | Identifiant du serveur |

#### Exemple curl

```bash
curl -X GET http://localhost:8080/api/serveurs/1/statut
```

---

### 5. Démarrer un serveur

**Endpoint** : `PUT /api/serveurs/{id}/demarrer`

#### Requête

```http
PUT /api/serveurs/1/demarrer HTTP/1.1
Host: localhost:8080
```

#### Réponse succès (200 OK)

```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": true
}
```

#### Exemple curl

```bash
curl -X PUT http://localhost:8080/api/serveurs/1/demarrer
```

---

### 6. Arrêter un serveur

**Endpoint** : `PUT /api/serveurs/{id}/arreter`

#### Requête

```http
PUT /api/serveurs/1/arreter HTTP/1.1
Host: localhost:8080
```

#### Réponse succès (200 OK)

```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": false
}
```

#### Exemple curl

```bash
curl -X PUT http://localhost:8080/api/serveurs/1/arreter
```

---

### 7. Supprimer un serveur

**Endpoint** : `DELETE /api/serveurs/{id}`

#### Requête

```http
DELETE /api/serveurs/1 HTTP/1.1
Host: localhost:8080
```

#### Réponse succès (200 OK)

```json
{
  "message": "Serveur supprimé avec succès"
}
```

#### Réponse erreur (400 Bad Request)

```json
{
  "error": "Impossible de supprimer le serveur. Le serveur est en cours d'exécution (statut = true)"
}
```

> **⚠️ Important** : Un serveur ne peut être supprimé que s'il est arrêté (`statut: false`)

#### Exemple curl

```bash
curl -X DELETE http://localhost:8080/api/serveurs/1
```

---

## Service SOAP

> **Endpoint** : `/ws`  
> **Format** : XML (SOAP 1.1)  
> **Namespace** : `http://soa.td1.com/serveurs`  
> **WSDL** : `http://localhost:8080/ws/serveurs.wsdl`

Le service SOAP utilise le protocole SOAP sur HTTP pour exposer les mêmes opérations que le service REST.

### Structure de l'enveloppe SOAP

Toutes les requêtes SOAP suivent cette structure de base :

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://soa.td1.com/serveurs">
   <soapenv:Header/>
   <soapenv:Body>
      <!-- Contenu de la requête -->
   </soapenv:Body>
</soapenv:Envelope>
```

### 1. Créer un serveur (SOAP)

**Action** : `creerServeurRequest`  
**SOAPAction** : `http://soa.td1.com/serveurs/creerServeurRequest`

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

#### Schéma XSD

```xml
<xs:element name="creerServeurRequest">
  <xs:complexType>
    <xs:sequence>
      <xs:element name="nom" type="xs:string"/>
    </xs:sequence>
  </xs:complexType>
</xs:element>

<xs:element name="creerServeurResponse">
  <xs:complexType>
    <xs:sequence>
      <xs:element name="serveur" type="tns:serveurType"/>
    </xs:sequence>
  </xs:complexType>
</xs:element>
```

---

### 2. Lister tous les serveurs (SOAP)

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

---

### 3. Renommer un serveur (SOAP)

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

#### Paramètres

| Paramètre | Type XSD | Requis | Description |
|-----------|----------|--------|-------------|
| `id` | xs:long | Oui | Identifiant du serveur |
| `nouveauNom` | xs:string | Oui | Nouveau nom unique |

---

### 4. Récupérer le statut d'un serveur (SOAP)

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

---

### 5. Démarrer un serveur (SOAP)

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

---

### 6. Arrêter un serveur (SOAP)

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

---

### 7. Supprimer un serveur (SOAP)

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

### Erreurs SOAP

Les erreurs sont retournées sous forme de `SOAP Fault` :

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <soap:Fault>
         <faultcode>soap:Server</faultcode>
         <faultstring>Serveur avec l'ID 1 non trouvé</faultstring>
      </soap:Fault>
   </soap:Body>
</soap:Envelope>
```

---

## Middle-Service (REST → SOAP)

> **Base URI** : `/api/middle/serveurs`  
> **Format entrée** : JSON  
> **Format sortie** : JSON  
> **Backend** : Appels SOAP

Le Middle-Service expose une API REST qui consomme le service SOAP en backend. Il traduit les requêtes/réponses JSON en SOAP XML.

### Endpoints

Les endpoints du Middle-Service sont **identiques** à ceux du Service REST Principal :

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/middle/serveurs` | Créer un serveur |
| GET | `/api/middle/serveurs` | Lister tous les serveurs |
| PUT | `/api/middle/serveurs/{id}/renommer` | Renommer un serveur |
| GET | `/api/middle/serveurs/{id}/statut` | Récupérer le statut |
| PUT | `/api/middle/serveurs/{id}/demarrer` | Démarrer un serveur |
| PUT | `/api/middle/serveurs/{id}/arreter` | Arrêter un serveur |
| DELETE | `/api/middle/serveurs/{id}` | Supprimer un serveur |

### Exemple : Créer un serveur via Middle-Service

#### Requête

```http
POST /api/middle/serveurs HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "nom": "Serveur-Middle"
}
```

#### Réponse (201 Created)

```json
{
  "id": 1,
  "nom": "Serveur-Middle",
  "statut": false
}
```

#### Flux interne

```
Client REST → Middle-Service (JSON)
              ↓
        Conversion JSON → SOAP XML
              ↓
        Service SOAP
              ↓
        Conversion SOAP XML → JSON
              ↓
        Retour au client (JSON)
```

### Notes importantes

- Les formats de requête/réponse sont **identiques** au Service REST Principal
- La différence réside uniquement dans le backend (SOAP au lieu de JPA)
- Toutes les erreurs SOAP sont converties en erreurs JSON

---

## Service Consommateur (REST → REST)

> **Base URI** : `/api/consommateur/serveurs`  
> **Format** : JSON  
> **Backend** : Appels REST vers Middle-Service

Le Service Consommateur expose une API REST qui consomme le Middle-Service en backend.

### Endpoints

Les endpoints du Service Consommateur sont **identiques** aux services précédents :

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/consommateur/serveurs` | Créer un serveur |
| GET | `/api/consommateur/serveurs` | Lister tous les serveurs |
| PUT | `/api/consommateur/serveurs/{id}/renommer` | Renommer un serveur |
| GET | `/api/consommateur/serveurs/{id}/statut` | Récupérer le statut |
| PUT | `/api/consommateur/serveurs/{id}/demarrer` | Démarrer un serveur |
| PUT | `/api/consommateur/serveurs/{id}/arreter` | Arrêter un serveur |
| DELETE | `/api/consommateur/serveurs/{id}` | Supprimer un serveur |

### Exemple : Créer un serveur via Service Consommateur

#### Requête

```http
POST /api/consommateur/serveurs HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "nom": "Serveur-Consommateur"
}
```

#### Réponse (201 Created)

```json
{
  "id": 1,
  "nom": "Serveur-Consommateur",
  "statut": false
}
```

#### Flux complet

```
Client
  ↓
Service Consommateur (REST)
  ↓
Middle-Service (REST)
  ↓
Service SOAP (SOAP/XML)
  ↓
Service REST Principal (JPA)
  ↓
Base de données
```

### Exemple curl

```bash
curl -X POST http://localhost:8080/api/consommateur/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "Serveur-Consommateur"}'
```

---

## Schémas de données

### ServeurRequestDTO (Entrée)

**Format** : JSON

```json
{
  "nom": "string"
}
```

| Champ | Type | Requis | Validation | Description |
|-------|------|--------|------------|-------------|
| `nom` | string | Oui | Non vide | Nom unique du serveur |

**Classe Java** :
```java
public class ServeurRequestDTO {
    @NotBlank(message = "Le nom du serveur est obligatoire")
    private String nom;
}
```

---

### ServeurResponseDTO (Sortie)

**Format** : JSON

```json
{
  "id": 1,
  "nom": "Serveur-1",
  "statut": false
}
```

| Champ | Type | Description |
|-------|------|-------------|
| `id` | long | Identifiant unique du serveur |
| `nom` | string | Nom du serveur |
| `statut` | boolean | `true` = démarré, `false` = arrêté |

**Classe Java** :
```java
public class ServeurResponseDTO {
    private Long id;
    private String nom;
    private Boolean statut;
}
```

---

### StatutResponseDTO (Sortie)

**Format** : JSON

```json
{
  "id": 1,
  "statut": false,
  "statutTexte": "Arrêté"
}
```

| Champ | Type | Description |
|-------|------|-------------|
| `id` | long | Identifiant du serveur |
| `statut` | boolean | `true` = démarré, `false` = arrêté |
| `statutTexte` | string | Version textuelle : "Démarré" ou "Arrêté" |

---

### ErrorResponseDTO (Erreur)

**Format** : JSON

```json
{
  "error": "Message d'erreur détaillé"
}
```

| Champ | Type | Description |
|-------|------|-------------|
| `error` | string | Message d'erreur descriptif |

---

### MessageResponseDTO (Confirmation)

**Format** : JSON

```json
{
  "message": "Serveur supprimé avec succès"
}
```

| Champ | Type | Description |
|-------|------|-------------|
| `message` | string | Message de confirmation |

---

### ServeurType (SOAP - XSD)

**Format** : XML

```xml
<xs:complexType name="serveurType">
  <xs:sequence>
    <xs:element name="id" type="xs:long"/>
    <xs:element name="nom" type="xs:string"/>
    <xs:element name="statut" type="xs:boolean"/>
  </xs:sequence>
</xs:complexType>
```

---

## Codes de statut et erreurs

### Codes HTTP

| Code | Nom | Description | Utilisation |
|------|-----|-------------|-------------|
| 200 | OK | Requête réussie | GET, PUT réussis |
| 201 | Created | Ressource créée | POST réussi |
| 400 | Bad Request | Erreur de validation ou logique métier | Validation échouée, règles métier non respectées |
| 500 | Internal Server Error | Erreur serveur interne | Erreur technique non gérée |

### Messages d'erreur courants

| Message d'erreur | Code HTTP | Cause | Solution |
|------------------|-----------|-------|----------|
| "Le nom du serveur est obligatoire" | 400 | Champ `nom` vide ou absent | Fournir un nom valide |
| "Un serveur avec le nom 'X' existe déjà" | 400 | Nom déjà utilisé | Utiliser un nom différent |
| "Serveur avec l'ID X non trouvé" | 400 | ID inexistant | Vérifier l'ID du serveur |
| "Impossible de supprimer le serveur. Le serveur est en cours d'exécution" | 400 | Tentative de suppression d'un serveur démarré | Arrêter le serveur avant suppression |
| "Erreur lors de la communication avec le service SOAP" | 500 | Service SOAP inaccessible | Vérifier que le service SOAP est démarré |

### Règles métier importantes

1. **Nom unique** : Chaque serveur doit avoir un nom unique
2. **Statut initial** : Les serveurs sont créés avec `statut: false` (arrêté)
3. **Suppression conditionnelle** : Un serveur ne peut être supprimé que si `statut: false`
4. **Valeurs du statut** :
   - `false` = Arrêté (peut être supprimé)
   - `true` = Démarré (ne peut pas être supprimé)

---

## Documentation interactive

### Swagger UI (OpenAPI)

Accédez à la documentation interactive à :

```
http://localhost:8080/swagger-ui.html
```

**Fonctionnalités** :
- Visualisation de tous les endpoints
- Test interactif des API
- Schémas des requêtes/réponses
- Codes d'erreur documentés

### WSDL SOAP

Le WSDL du service SOAP est disponible à :

```
http://localhost:8080/ws/serveurs.wsdl
```

**Utilisation** :
- Importation dans SoapUI, Postman
- Génération de clients SOAP
- Validation des requêtes/réponses

---

## Exemples de scénarios complets

### Scénario 1 : Cycle de vie complet d'un serveur (REST)

```bash
# 1. Créer un serveur
curl -X POST http://localhost:8080/api/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "MonServeur"}'
# Réponse: {"id":1,"nom":"MonServeur","statut":false}

# 2. Vérifier le statut
curl -X GET http://localhost:8080/api/serveurs/1/statut
# Réponse: {"id":1,"statut":false,"statutTexte":"Arrêté"}

# 3. Démarrer le serveur
curl -X PUT http://localhost:8080/api/serveurs/1/demarrer
# Réponse: {"id":1,"nom":"MonServeur","statut":true}

# 4. Renommer le serveur
curl -X PUT http://localhost:8080/api/serveurs/1/renommer \
  -H "Content-Type: application/json" \
  -d '{"nom": "ServeurProd"}'
# Réponse: {"id":1,"nom":"ServeurProd","statut":true}

# 5. Arrêter le serveur
curl -X PUT http://localhost:8080/api/serveurs/1/arreter
# Réponse: {"id":1,"nom":"ServeurProd","statut":false}

# 6. Supprimer le serveur
curl -X DELETE http://localhost:8080/api/serveurs/1
# Réponse: {"message":"Serveur supprimé avec succès"}
```

### Scénario 2 : Utilisation du Service Consommateur (chaîne complète)

```bash
# Créer via Service Consommateur (chaîne: Consommateur → Middle → SOAP → REST → DB)
curl -X POST http://localhost:8080/api/consommateur/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "ServeurChaine"}'

# Lister via Service Consommateur
curl -X GET http://localhost:8080/api/consommateur/serveurs
```

### Scénario 3 : Gestion d'erreur

```bash
# Tentative de création avec nom existant
curl -X POST http://localhost:8080/api/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "MonServeur"}'
# Réponse 400: {"error":"Un serveur avec le nom 'MonServeur' existe déjà"}

# Tentative de suppression d'un serveur démarré
curl -X DELETE http://localhost:8080/api/serveurs/1
# Réponse 400: {"error":"Impossible de supprimer le serveur. Le serveur est en cours d'exécution"}
```

---

## Récapitulatif des protocoles et formats

| Service | URI | Protocole | Format Entrée | Format Sortie | Backend |
|---------|-----|-----------|---------------|---------------|---------|
| **REST Principal** | `/api/serveurs` | HTTP REST | JSON | JSON | JPA/Base de données |
| **SOAP** | `/ws` | SOAP 1.1 | XML | XML | Appelle REST Principal |
| **Middle-Service** | `/api/middle/serveurs` | HTTP REST | JSON | JSON | Appelle SOAP |
| **Consommateur** | `/api/consommateur/serveurs` | HTTP REST | JSON | JSON | Appelle Middle-Service |

---

**Version** : 1.0.0  
**Dernière mise à jour** : 2024  
**Framework** : Spring Boot 3.5.7  
**Java** : 17
