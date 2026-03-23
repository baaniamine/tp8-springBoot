# 🎓 Student API — TP-8

> Spring Boot · MySQL · DTO · Record · Mapper · REST · Swagger

---

## 📋 Description

API REST complète pour la gestion des étudiants, développée avec Spring Boot 3.5.11.  
Elle implémente le pattern DTO avec des Java Records, un Mapper manuel, et une documentation Swagger UI automatique.

---

## 🛠️ Technologies

| Technologie | Version |
|---|---|
| Java | 21 |
| Spring Boot | 3.5.11 |
| Spring Data JPA | — |
| Spring Validation | — |
| MySQL | 8+ |
| springdoc-openapi | 2.8.16 |
| Lombok | — |

---

## ⚙️ Configuration

```properties
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/student_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 🚀 Lancer le projet

```bash
./mvnw spring-boot:run
```

Swagger UI disponible sur : **http://localhost:8080/swagger-ui/index.html**

---

## 📐 Structure du projet

```
src/main/java/ma/fst/studentapi/
├── controller/       → StudentController.java
├── dto/              → StudentRequestDTO.java, StudentResponseDTO.java
├── entity/           → Student.java
├── mapper/           → StudentMapper.java
├── repository/       → StudentRepository.java
├── service/          → StudentService.java
└── exception/        → GlobalExceptionHandler.java, ResourceNotFoundException.java
```

---

## 📡 Endpoints

| Méthode | Endpoint | Description | Réponse |
|---|---|---|---|
| `POST` | `/api/students` | Créer un étudiant | `201 Created` |
| `GET` | `/api/students` | Lister tous les étudiants | `200 OK` |
| `GET` | `/api/students/{id}` | Récupérer un étudiant par ID | `200 OK` |
| `PUT` | `/api/students/{id}` | Modifier un étudiant | `200 OK` |
| `DELETE` | `/api/students/{id}` | Supprimer un étudiant | `204 No Content` |

---

## ✅ Preuves de tests — Swagger UI

### 1. POST `/api/students` — Créer un étudiant

**Requête :**
```json
{
  "firstName": "Youssef",
  "lastName": "El Amrani",
  "email": "youssef@ump.ma",
  "major": "Informatique",
  "age": 21
}
```

**Requête dans Swagger :**

![POST Request](screenshots/post_request.png)

**Réponse `201 Created` :**

![POST Response](screenshots/post_response.png)

---

### 2. GET `/api/students` — Lister tous les étudiants

**Réponse `200 OK` :**

![GET All](screenshots/get_all.png)

---

### 3. GET `/api/students/{id}` — Récupérer par ID

**Paramètre :** `id = 2`

**Réponse `200 OK` :**

![GET By ID](screenshots/get_by_id.png)

---

### 4. PUT `/api/students/{id}` — Modifier un étudiant

**Requête :**
```json
{
  "firstName": "Youssef",
  "lastName": "El amrani",
  "email": "youssef.updated@ump.ma",
  "major": "Génie Logiciel",
  "age": 22
}
```

**Requête dans Swagger :**

![PUT Request](screenshots/put_request.png)

**Réponse `200 OK` :**

![PUT Response](screenshots/put_response.png)

---

### 5. DELETE `/api/students/{id}` — Supprimer un étudiant

**Paramètre :** `id = 2`

**Réponse `204 No Content` :**

![DELETE](screenshots/delete.png)

---

### 6. GET `/api/students/{id}` — Vérification après suppression

**Réponse `404 Not Found` (comportement attendu) :**

![404 Not Found](screenshots/404_not_found.png)

> Le `GlobalExceptionHandler` intercepte la `ResourceNotFoundException` et retourne un message clair.

---

## 🔒 Validations (@Valid)

| Champ | Contrainte | Message d'erreur |
|---|---|---|
| `firstName` | `@NotBlank` | Le prénom est nécessaire |
| `lastName` | `@NotBlank` | Le nom est nécessaire |
| `email` | `@NotBlank` + `@Email` | Format d'email invalide |
| `major` | `@NotBlank` | La filière est nécessaire |
| `age` | `@NotNull` + `@Min(18)` + `@Max(80)` | L'âge doit être entre 18 et 80 |

---

## 📁 Screenshots

Pour que les images s'affichent, placez les captures dans un dossier `screenshots/` à la racine du projet :

```
screenshots/
├── post_request.png
├── post_response.png
├── get_all.png
├── get_by_id.png
├── put_request.png
├── put_response.png
├── delete.png
└── 404_not_found.png
```

---

