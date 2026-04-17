# TP Spring Boot API REST — SUPNUM Mauritanie

## 🚀 Lancer le projet

```bash
./mvnw spring-boot:run
```

L'API démarre sur **http://localhost:8080**
La console H2 est disponible sur **http://localhost:8080/h2-console**

---

## 📁 Structure du projet

```
src/main/java/com/supnum/tp/
│
├── TpApplication.java          ← Point d'entrée Spring Boot
├── DataInitializer.java        ← Données de test au démarrage
│
├── entity/
│   ├── Student.java            ← Entité JPA Étudiant
│   └── Course.java             ← Entité JPA Cours
│
├── dto/
│   ├── StudentDTO.java         ← DTO pour la réception des données étudiant
│   └── CourseDTO.java          ← DTO pour la réception des données cours
│
├── repository/
│   ├── StudentRepository.java  ← Accès BDD (étudiant)
│   └── CourseRepository.java   ← Accès BDD (cours)
│
├── service/
│   ├── StudentService.java     ← Logique métier (étudiant)
│   └── CourseService.java      ← Logique métier (cours)
│
├── controller/
│   ├── StudentController.java  ← Endpoints REST (étudiant)
│   └── CourseController.java   ← Endpoints REST (cours)
│
└── exception/
    ├── ResourceNotFoundException.java  ← Exception 404
    └── GlobalExceptionHandler.java     ← Gestionnaire global
```

---

## 📌 Endpoints API

### Étudiants `/students`

| Méthode | URL                        | Description                        |
|---------|----------------------------|------------------------------------|
| GET     | /students                  | Liste tous les étudiants           |
| GET     | /students/page?page=0&size=5 | Liste paginée                    |
| GET     | /students/{id}             | Récupérer un étudiant par ID       |
| GET     | /students/search?name=Ali  | Recherche par nom                  |
| POST    | /students                  | Créer un étudiant                  |
| PUT     | /students/{id}             | Modifier un étudiant               |
| DELETE  | /students/{id}             | Supprimer un étudiant              |

### Cours `/courses`

| Méthode | URL                                     | Description                    |
|---------|-----------------------------------------|--------------------------------|
| GET     | /courses                                | Liste tous les cours           |
| GET     | /courses/{id}                           | Récupérer un cours par ID      |
| POST    | /courses                                | Créer un cours                 |
| PUT     | /courses/{id}                           | Modifier un cours              |
| DELETE  | /courses/{id}                           | Supprimer un cours             |
| POST    | /courses/{courseId}/enroll/{studentId}  | Inscrire un étudiant           |
| DELETE  | /courses/{courseId}/unenroll/{studentId}| Désinscrire un étudiant        |

---

## 🧪 Exemples de requêtes Postman

### Créer un étudiant
```
POST http://localhost:8080/students
Content-Type: application/json

{
  "name": "Mohamed Lemine",
  "email": "lemine@supnum.mr"
}
```

### Modifier un étudiant
```
PUT http://localhost:8080/students/1
Content-Type: application/json

{
  "name": "Mohamed Lemine Ould Bah",
  "email": "lemine.bah@supnum.mr"
}
```

### Rechercher par nom
```
GET http://localhost:8080/students/search?name=Ali
```

### Liste paginée
```
GET http://localhost:8080/students/page?page=0&size=2&sort=name
```

### Créer un cours
```
POST http://localhost:8080/courses
Content-Type: application/json

{
  "title": "Docker & Kubernetes",
  "description": "Conteneurisation et orchestration"
}
```

### Inscrire l'étudiant 1 au cours 2
```
POST http://localhost:8080/courses/2/enroll/1
```

---

## ❓ Réponses aux questions de réflexion

### 1. @RestController vs @Controller ?
- `@Controller` : utilisé pour les applications web avec vues (Thymeleaf, JSP). Retourne le nom d'une vue.
- `@RestController` = `@Controller` + `@ResponseBody` : retourne directement des données JSON/XML dans le corps de la réponse HTTP. Utilisé pour les API REST.

### 2. Pourquoi utiliser un DTO ?
- **Découplage** : sépare la couche API de la couche de persistance
- **Sécurité** : évite le mass-assignment (l'utilisateur ne peut pas modifier des champs non désirés comme l'ID)
- **Flexibilité** : on peut exposer/recevoir uniquement les champs nécessaires
- **Évolution** : on peut modifier l'entité sans casser l'API publique

### 3. Rôle de @Transactional ?
- Garantit que toutes les opérations d'une méthode s'exécutent dans une seule transaction.
- En cas d'erreur, **tout est annulé (rollback)** pour préserver la cohérence des données.
- `readOnly = true` optimise les performances pour les opérations de lecture.

### 4. findById() vs getById() ?
- `findById(id)` : retourne un `Optional<T>`. Il faut gérer le cas où l'entité n'existe pas.
- `getById(id)` (déprécié → `getReferenceById`) : retourne un proxy, lève une exception si l'entité n'existe pas au moment de l'accès.
- **Recommandé** : `findById()` car plus explicite et plus sûr.

### 5. Pourquoi utiliser la validation (@Valid) ?
- Vérifie les données reçues **avant** d'appeler le service ou d'accéder à la BDD.
- Évite les données invalides (email mal formé, nom trop court, champs null...).
- Retourne automatiquement une erreur 400 avec les détails si la validation échoue.
- Les contraintes sont définies directement sur les champs (`@NotBlank`, `@Email`, `@Size`...).

---

## 🗃️ Configuration Base de données

Le projet utilise **H2 en mémoire** par défaut (idéal pour le développement).

Pour passer à PostgreSQL ou MySQL, décommenter les lignes correspondantes dans `application.properties`.

---

## ⭐ Fonctionnalités bonus implémentées

- [x] PUT pour modifier un étudiant
- [x] DTO (StudentDTO, CourseDTO)
- [x] Pagination (`Page<Student>`)
- [x] Recherche `/students/search?name=Ali`
- [x] Relation ManyToMany (Étudiant ↔ Cours)
- [x] Inscription/désinscription d'un étudiant à un cours
- [x] Gestionnaire d'exceptions global avec messages structurés
- [x] Données de test initialisées au démarrage
