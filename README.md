## ToDoApp - Spring Boot Full Stack Application

A simple and clean **To-Do List Web Application** built using **Spring Boot** and **Thymeleaf**. This project allows users to manage daily tasks efficiently with a minimal and responsive UI.

---

##  Features

*  Addition of any new tasks
*  Update existing tasks
*  Delete tasks
*  View all tasks
*  Mark tasks as completed
*  Simple and clean UI using Thymeleaf

---

##  Tech Stack

* **Backend:** Spring Boot
* **Frontend:** Thymeleaf, HTML, CSS (Bootstrap optional)
* **Database:** MySQL / H2 (depending on your setup)
* **Build Tool:** Maven
* **Language:** Java

---

##  Project Structure

```
ToDoApp
 ┣ src
 ┃ ┣ main
 ┃ ┃ ┣ java/com/ToDoApp
 ┃ ┃ ┃ ┣ controller
 ┃ ┃ ┃ ┣ service
 ┃ ┃ ┃ ┣ model
 ┃ ┃ ┃ ┗ repository
 ┃ ┃ ┗ resources
 ┃ ┃   ┣ templates
 ┃ ┃   ┗ application.properties
 ┣ pom.xml
 ┗ README.md
```

---

##  Setup & Installation

###  Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/ToDoApp-Spring-Boot.git
cd ToDoApp-Spring-Boot
```

---

###  Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todo_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

---

###  Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

OR run the main class:

```
ToDoAppApplication.java
```

---

###  Open in Browser

```
http://localhost:8080
```

---
## Screenshots
   <img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/cb8794cd-c7ac-48f7-8db5-71b5c7efd93e" />




   <img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/af3092a5-ae3e-4c54-bc5f-89193c799ed8" />

---

##  Future Improvements

*  User authentication (Login/Register)
*  Mobile responsive UI
*  Deploy on cloud (Railway / Render / AWS)
*  Add REST API support
*  Task categories & deadlines

---

##  Contributing

Contributions are welcome!
Feel free to fork this repo and submit a pull request.

---

##  License

This project is open-source and available under the **MIT License**.

---

##  Author

**Aditya Mohan**

* GitHub: https://github.com/adi17jan2005-blip

---

⭐ If you like this project, consider giving it a star!
