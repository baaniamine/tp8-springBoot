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

<img width="1568" height="705" alt="image" src="https://github.com/user-attachments/assets/72aa936e-07f7-43bd-b72e-443f12aaf76a" />

**Réponse `201 Created` :**

<img width="1430" height="682" alt="image" src="https://github.com/user-attachments/assets/27cea79a-d907-4ef7-a7f8-d1d3d052baec" />


---

### 2. GET `/api/students` — Lister tous les étudiants

**Réponse `200 OK` :**

<img width="1456" height="820" alt="image" src="https://github.com/user-attachments/assets/6298887d-51ac-40be-9d24-c008a67407a2" />


---

### 3. GET `/api/students/{id}` — Récupérer par ID

**Paramètre :** `id = 2`

**Réponse `200 OK` :**

<img width="1456" height="818" alt="image" src="https://github.com/user-attachments/assets/2a3afc27-14fe-48ac-943c-9c4eda26693f" />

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

<img width="1524" height="783" alt="image" src="https://github.com/user-attachments/assets/df6828fc-cdf0-4b1c-b966-e88b063bdbed" />


**Réponse `200 OK` :**
<img width="1486" height="808" alt="image" src="https://github.com/user-attachments/assets/423b17ff-4ca9-45f2-b7fd-62d8806a8bdd" />


---

### 5. DELETE `/api/students/{id}` — Supprimer un étudiant

**Paramètre :** `id = 2`

**Réponse `204 No Content` :**

<img width="1456" height="836" alt="image" src="https://github.com/user-attachments/assets/1885dfc7-01af-4fce-b682-536761031e81" />

---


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

