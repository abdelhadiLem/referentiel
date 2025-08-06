# API Référentiels - Backend Spring Boot

## Vue d'ensemble

Cette application Spring Boot implémente le backend pour les référentiels des listes déroulantes selon les règles de gestion définies dans la user story.

## Règles de Gestion Implémentées

### RG1: Référentiel "motif de la dérogation"
- **Journée porte ouverte** (Code: JPO)
- **Geste commercial** (Code: GC) 
- **Parrainage** (Code: PAR)
- **Campagne/Challenge** (Code: CC)

### RG2: Référentiel packages + Code commission
| Package | Code Commission |
|---------|----------------|
| Forfait SMART | PKFM31, PKFM34, PKFM35 |
| Forfait BOOST | PKFM32 |
| Forfait ULTIM | PKFM33 |
| Horizon gold | PALIZING |

### RG3: Référentiel devise
- **MAD** - Dirham marocain (DH)
- **EUR** - Euro (€)
- **USD** - Dollar américain ($)

## Architecture

```
src/main/java/com/referentiel/ma/
├── entity/          # Entités JPA
├── repository/      # Repositories Spring Data
├── service/         # Services métier
├── dto/            # Data Transfer Objects
├── controller/     # Controllers REST
└── config/         # Configuration et initialisation
```

## APIs Disponibles

### 1. API Globale - Tous les référentiels
```http
GET /api/referentiels/all
```
**Réponse:**
```json
{
  "motifsDerogation": [
    {"id": 1, "code": "JPO", "libelle": "Journée porte ouverte"},
    {"id": 2, "code": "GC", "libelle": "Geste commercial"},
    {"id": 3, "code": "PAR", "libelle": "Parrainage"},
    {"id": 4, "code": "CC", "libelle": "Campagne/Challenge"}
  ],
  "packages": [
    {
      "id": 1,
      "code": "SMART",
      "nom": "Forfait SMART",
      "codesCommission": ["PKFM31", "PKFM34", "PKFM35"]
    },
    {
      "id": 2,
      "code": "BOOST", 
      "nom": "Forfait BOOST",
      "codesCommission": ["PKFM32"]
    }
  ],
  "devises": [
    {"id": 1, "code": "MAD", "libelle": "Dirham marocain", "symbole": "DH"},
    {"id": 2, "code": "EUR", "libelle": "Euro", "symbole": "€"},
    {"id": 3, "code": "USD", "libelle": "Dollar américain", "symbole": "$"}
  ]
}
```

### 2. Motifs de dérogation
```http
# Lister tous les motifs actifs
GET /api/referentiels/motifs-derogation

# Récupérer un motif par code
GET /api/referentiels/motifs-derogation/{code}

# Créer un nouveau motif
POST /api/referentiels/motifs-derogation
Content-Type: application/json
{
  "code": "NOUVEAU",
  "libelle": "Nouveau motif"
}
```

### 3. Packages
```http
# Lister tous les packages actifs
GET /api/referentiels/packages

# Récupérer un package par code
GET /api/referentiels/packages/{code}

# Récupérer les codes commission d'un package
GET /api/referentiels/packages/{code}/codes-commission

# Créer un nouveau package
POST /api/referentiels/packages
Content-Type: application/json
{
  "code": "PREMIUM",
  "nom": "Forfait Premium",
  "codesCommission": ["PKF001", "PKF002"]
}
```

### 4. Devises
```http
# Lister toutes les devises actives
GET /api/referentiels/devises

# Récupérer une devise par code
GET /api/referentiels/devises/{code}

# Créer une nouvelle devise
POST /api/referentiels/devises
Content-Type: application/json
{
  "code": "GBP",
  "libelle": "Livre sterling",
  "symbole": "£"
}
```

### 5. API utilitaire - Codes commission par package
```http
GET /api/referentiels/packages/{packageCode}/codes-commission
```
**Exemple:** `GET /api/referentiels/packages/SMART/codes-commission`
**Réponse:** `["PKFM31", "PKFM34", "PKFM35"]`

## Configuration

### Base de données H2
- **URL:** `jdbc:h2:mem:referentiels`
- **Console H2:** http://localhost:8080/h2-console
- **Username:** sa
- **Password:** (vide)

### Port de l'application
- **Port par défaut:** 8080
- **URL de base:** http://localhost:8080

## Fonctionnalités

### ✅ Implémenté
- [x] Entités JPA avec relations appropriées
- [x] Repositories Spring Data JPA
- [x] Services métier avec gestion des transactions
- [x] DTOs pour les réponses API
- [x] Controllers REST avec gestion des erreurs
- [x] Initialisation automatique des données
- [x] Configuration H2 pour développement
- [x] Mapping automatique des codes commission par package
- [x] Logs structurés avec SLF4J
- [x] CORS activé pour le frontend

### 🔄 Utilisation côté Frontend

```javascript
// Récupérer tous les référentiels pour initialiser un formulaire
fetch('/api/referentiels/all')
  .then(response => response.json())
  .then(data => {
    // Populer les listes déroulantes
    populateSelect('motif-select', data.motifsDerogation);
    populateSelect('package-select', data.packages);
    populateSelect('devise-select', data.devises);
  });

// Récupérer automatiquement les codes commission lors du choix du package
document.getElementById('package-select').addEventListener('change', function(e) {
  const packageCode = e.target.value;
  if (packageCode) {
    fetch(`/api/referentiels/packages/${packageCode}/codes-commission`)
      .then(response => response.json())
      .then(codes => {
        // Injection automatique des codes commission
        document.getElementById('codes-commission-field').value = codes.join(',');
      });
  }
});
```

## Tests

### Tests avec cURL

```bash
# Tester l'API globale
curl -X GET http://localhost:8080/api/referentiels/all

# Tester les motifs de dérogation
curl -X GET http://localhost:8080/api/referentiels/motifs-derogation

# Tester l'injection automatique des codes commission
curl -X GET http://localhost:8080/api/referentiels/packages/SMART/codes-commission
```

## Démarrage

```bash
# Compilation
mvn clean compile

# Lancement de l'application
mvn spring-boot:run

# Ou avec le JAR
mvn clean package
java -jar target/refe-0.0.1-SNAPSHOT.jar
```

L'application démarrera sur http://localhost:8080

## Critères d'acceptance ✅

> **Etant donné** que je suis un initiateur souhaitant sélectionner un élément de la liste déroulante  
> **Lorsque** je me positionne dans un champs comportant un choix de devise, de package ou de motif de dérogation  
> **Alors** je peux sélectionner les éléments selon les règles de gestion  
> **Et** le code commission est automatiquement injecté selon le mapping

**✅ IMPLÉMENTÉ:** Toutes les APIs nécessaires sont disponibles pour répondre à ces critères d'acceptance.
