# Service Consommateur - Documentation

## Vue d'ensemble

Le **Service Consommateur** est un service REST qui consomme tous les endpoints exposés par le **Middle-Service**. Il agit comme une couche d'abstraction supplémentaire dans l'architecture.

### Architecture complète
```
Client → Service Consommateur (REST) → Middle-Service (REST) → Service SOAP → Base de données
```

### URL de base
- **API REST Consommateur** : `http://localhost:8080/api/consommateur/serveurs`
- **API REST Middle-Service** : `http://localhost:8080/api/middle/serveurs`
- **Service SOAP** : `http://localhost:8080/ws`

---

## Endpoints disponibles

Le service consommateur expose les mêmes endpoints que le middle-service, mais avec le préfixe `/api/consommateur/serveurs`.

### 1. POST /api/consommateur/serveurs
**Créer un serveur**

#### Requête
```http
POST /api/consommateur/serveurs HTTP/1.1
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

### 2. GET /api/consommateur/serveurs
**Lister tous les serveurs**

#### Requête
```http
GET /api/consommateur/serveurs HTTP/1.1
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

### 3. PUT /api/consommateur/serveurs/{id}/renommer
**Renommer un serveur**

#### Requête
```http
PUT /api/consommateur/serveurs/1/renommer HTTP/1.1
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

---

### 4. GET /api/consommateur/serveurs/{id}/statut
**Récupérer le statut d'un serveur**

#### Requête
```http
GET /api/consommateur/serveurs/1/statut HTTP/1.1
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

---

### 5. PUT /api/consommateur/serveurs/{id}/demarrer
**Démarrer un serveur**

#### Requête
```http
PUT /api/consommateur/serveurs/1/demarrer HTTP/1.1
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

---

### 6. PUT /api/consommateur/serveurs/{id}/arreter
**Arrêter un serveur**

#### Requête
```http
PUT /api/consommateur/serveurs/1/arreter HTTP/1.1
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

---

### 7. DELETE /api/consommateur/serveurs/{id}
**Supprimer un serveur**

#### Requête
```http
DELETE /api/consommateur/serveurs/1 HTTP/1.1
Host: localhost:8080
```

#### Réponse (200 OK)
```json
{
  "message": "Serveur supprimé avec succès"
}
```

---

## Configuration

### application.properties

```properties
# Configuration URL du middle-service pour le consommateur
middle.service.url=http://localhost:8080/api/middle/serveurs
```

### Timeouts RestTemplate

Le service consommateur utilise `RestTemplate` avec les timeouts suivants :
- **Connect Timeout** : 5 secondes
- **Read Timeout** : 10 secondes

Ces valeurs peuvent être ajustées dans `RestClientConfig.java`.

---

## Gestion des erreurs

Le service consommateur gère les erreurs du middle-service et les transforme en réponses HTTP appropriées :

### Erreurs HTTP
- **400 Bad Request** : Erreur de validation ou logique métier
- **500 Internal Server Error** : Erreur de communication avec le middle-service

### Format d'erreur
```json
{
  "error": "Message d'erreur détaillé"
}
```

### Types d'erreurs
1. **Erreurs de validation** : Données invalides
2. **Erreurs de logique métier** : Serveur non trouvé, nom déjà existant, etc.
3. **Erreurs de communication** : Middle-service inaccessible, timeout, etc.

---

## Exemples d'utilisation

### Exemple 1 : Workflow complet avec curl

```bash
# 1. Créer un serveur
curl -X POST http://localhost:8080/api/consommateur/serveurs \
  -H "Content-Type: application/json" \
  -d '{"nom": "MonServeur"}'

# Réponse: {"id":1,"nom":"MonServeur","statut":false}

# 2. Vérifier le statut
curl -X GET http://localhost:8080/api/consommateur/serveurs/1/statut

# Réponse: {"id":1,"statut":false,"statutTexte":"Arrêté"}

# 3. Démarrer le serveur
curl -X PUT http://localhost:8080/api/consommateur/serveurs/1/demarrer

# Réponse: {"id":1,"nom":"MonServeur","statut":true}

# 4. Arrêter le serveur
curl -X PUT http://localhost:8080/api/consommateur/serveurs/1/arreter

# Réponse: {"id":1,"nom":"MonServeur","statut":false}

# 5. Supprimer le serveur
curl -X DELETE http://localhost:8080/api/consommateur/serveurs/1

# Réponse: {"message":"Serveur supprimé avec succès"}
```

### Exemple 2 : Utilisation avec JavaScript (fetch)

```javascript
// Créer un serveur
async function creerServeur(nom) {
  const response = await fetch('http://localhost:8080/api/consommateur/serveurs', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ nom: nom })
  });
  return await response.json();
}

// Lister les serveurs
async function listerServeurs() {
  const response = await fetch('http://localhost:8080/api/consommateur/serveurs');
  return await response.json();
}

// Utilisation
creerServeur('Serveur-JS').then(serveur => {
  console.log('Serveur créé:', serveur);
  return listerServeurs();
}).then(serveurs => {
  console.log('Liste des serveurs:', serveurs);
});
```

### Exemple 3 : Utilisation avec Java (RestTemplate)

```java
@Autowired
private RestTemplate restTemplate;

public void exemple() {
    // Créer un serveur
    ServeurRequestDTO request = new ServeurRequestDTO("Serveur-Java");
    ServeurResponseDTO serveur = restTemplate.postForObject(
        "http://localhost:8080/api/consommateur/serveurs",
        request,
        ServeurResponseDTO.class
    );
    
    // Lister les serveurs
    ParameterizedTypeReference<List<ServeurResponseDTO>> typeRef = 
        new ParameterizedTypeReference<List<ServeurResponseDTO>>() {};
    List<ServeurResponseDTO> serveurs = restTemplate.exchange(
        "http://localhost:8080/api/consommateur/serveurs",
        HttpMethod.GET,
        null,
        typeRef
    ).getBody();
}
```

---

## Flux de données

### Création d'un serveur
```
Client REST
  ↓ POST /api/consommateur/serveurs {"nom": "Serveur-1"}
Service Consommateur
  ↓ POST http://localhost:8080/api/middle/serveurs {"nom": "Serveur-1"}
Middle-Service
  ↓ SOAP creerServeurRequest
Service SOAP
  ↓ Insertion en base de données
Base de données MySQL
  ↓ Retour
Service SOAP → Middle-Service → Service Consommateur → Client
```

### Récupération du statut
```
Client REST
  ↓ GET /api/consommateur/serveurs/1/statut
Service Consommateur
  ↓ GET http://localhost:8080/api/middle/serveurs/1/statut
Middle-Service
  ↓ SOAP getStatutRequest
Service SOAP
  ↓ SELECT FROM serveurs WHERE id = 1
Base de données MySQL
  ↓ Retour
Service SOAP → Middle-Service → Service Consommateur → Client
```

---

## Avantages du service consommateur

1. **Découplage** : Le client n'a pas besoin de connaître l'URL du middle-service
2. **Abstraction** : Peut ajouter de la logique métier supplémentaire
3. **Agrégation** : Peut combiner plusieurs appels au middle-service
4. **Cache** : Peut implémenter un cache pour améliorer les performances
5. **Transformation** : Peut transformer les données avant de les retourner au client
6. **Logging** : Peut ajouter des logs centralisés pour tous les appels

---

## Documentation Swagger

Le service consommateur est documenté dans Swagger UI :
```
http://localhost:8080/swagger-ui.html
```

Recherchez le tag **"Service Consommateur - Gestion des Serveurs"** pour voir tous les endpoints.

---

## Dépannage

### Erreur : "Erreur de communication avec le middle-service"

**Cause** : Le middle-service n'est pas accessible.

**Solution** :
1. Vérifier que le middle-service est démarré
2. Vérifier l'URL dans `application.properties` : `middle.service.url`
3. Vérifier les timeouts dans `RestClientConfig.java`

### Erreur : Timeout

**Cause** : Le middle-service met trop de temps à répondre.

**Solution** : Augmenter les timeouts dans `RestClientConfig.java` :
```java
factory.setConnectTimeout(10000); // 10 secondes
factory.setReadTimeout(20000); // 20 secondes
```

---

**Version** : 1.0.0  
**Dernière mise à jour** : 2024

