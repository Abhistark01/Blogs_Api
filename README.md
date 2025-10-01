## 📰 Blog API (Spring Boot)

A **RESTful Blog API** built with **Spring Boot** that provides backend services for managing users, posts, and comments.
It follows a layered architecture (Controller → Service → DAO → Repository) and uses DTOs and custom exceptions for clean and maintainable code.

---

### 🧩 Features

* 🔐 User management (create, update, delete, get user)
* ✍️ Post management (create, update, delete, list posts)
* 💬 Comment management (add, update, delete comments)
* 🧱 Layered architecture (Controller → Service → DAO → Repository)
* ⚙️ Response structure with custom response wrapper
* 🚨 Custom exception handling for users, posts, and comments
* 📦 Built with Maven and Spring Boot

---

### 🏗️ Project Structure

```
com.abhishek.blog
│
├── controllers/          # REST controllers for User, Post, Comment
├── entities/             # Entity classes (User, Post, Comments)
├── service/              # Business logic layer
├── Dao/                  # Data access objects
├── repositories/         # JPA repositories for CRUD operations
├── payloads/             # DTOs (Data Transfer Objects)
├── exceptions/           # Custom exceptions
├── utils/                # Common utility classes (e.g., ResponseStructure)
└── BlogAppApisApplication.java  # Main application entry point
```

---

### ⚙️ Tech Stack

* **Java 17+**
* **Spring Boot**
* **Spring Data JPA**
* **Hibernate**
* **MySQL / H2 Database**
* **Maven**
* **Lombok (optional)**

---

### 🧰 Installation & Setup

#### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/Blogs_Api-main.git
cd Blogs_Api-main/blog-app-apis
```

#### 2. Configure the database

Edit the `src/main/resources/application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/blog_api
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

#### 3. Build and run the project

```bash
mvn clean install
mvn spring-boot:run
```

The application will start on:
👉 **[http://localhost:8080](http://localhost:8080)**

---

### 🧪 API Endpoints

#### 👤 User APIs

| Method | Endpoint      | Description     |
| ------ | ------------- | --------------- |
| POST   | `/users`      | Create new user |
| GET    | `/users`      | Get all users   |
| GET    | `/users/{id}` | Get user by ID  |
| PUT    | `/users/{id}` | Update user     |
| DELETE | `/users/{id}` | Delete user     |

#### 📝 Post APIs

| Method | Endpoint      | Description     |
| ------ | ------------- | --------------- |
| POST   | `/posts`      | Create new post |
| GET    | `/posts`      | Get all posts   |
| GET    | `/posts/{id}` | Get post by ID  |
| PUT    | `/posts/{id}` | Update post     |
| DELETE | `/posts/{id}` | Delete post     |

#### 💬 Comment APIs

| Method | Endpoint                   | Description                 |
| ------ | -------------------------- | --------------------------- |
| POST   | `/posts/{postId}/comments` | Add comment to a post       |
| GET    | `/posts/{postId}/comments` | Get all comments for a post |
| PUT    | `/comments/{id}`           | Update comment              |
| DELETE | `/comments/{id}`           | Delete comment              |

---

### 🧱 Response Example

```json
{
  "status": "success",
  "message": "Post created successfully",
  "data": {
    "id": 1,
    "title": "My first blog post",
    "content": "This is a sample post content"
  }
}
```

---

### 🚨 Exception Handling

Custom exceptions for:

* `UserNotFoundException`
* `PostNotFoundException`
* `CommentNotFoundException`

Handled using Spring’s `@ControllerAdvice` and `@ExceptionHandler`.

---

### 🤝 Contributing

Contributions are welcome!
Feel free to fork the repo, make your changes, and open a pull request.

---

### 🧑‍💻 Author

**Abhishek Mahato**
💼 GitHub: [@Abhistark01](https://github.com/Abhistark01)

---

### 🪪 License

This project is licensed under the **MIT License** – you’re free to use, modify, and distribute it.

