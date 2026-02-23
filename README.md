# 🏥 Hospital Management System (Spring Boot)

A backend RESTful application built using Spring Boot to manage hospital operations such as patient
registration, doctor assignment, appointment booking, and bill generation.

## 🚀 Features

- Register Patients
- Register Doctors
- Book Appointments
- Complete or Cancel Appointments
- Generate Bills
- Input Validation
- Global Exception Handling
- Pagination & Sorting
- DTO + ModelMapper
- REST APIs

# 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Hibernate
- ModelMapper
- Bean Validation
- Maven
- Postman

# 🗄️ Database Design

Entities:

- Patient
- Doctor
- Appointment
- Bill

Relationships:

- One Patient → Many Appointments
- One Doctor → Many Appointments
- One Appointment → One Bill

# 🔁 Project Flow

- Add Doctor
- Add Patient
- Book Appointment
- Complete Appointment
- Generate Bill

# 📡 REST API Endpoints

➤ Patient

- POST /patients → Add patient
- GET /patients → Get all patients

➤ Doctor

- POST /doctors → Add doctor
- GET /doctors → Get all doctors

➤ Appointment

- POST /appointments → Book appointment
- PUT /appointments/{id}/complete → Complete appointment
- PUT /appointments/{id}/cancel → Cancel appointment
- GET /appointments → Get appointments (pagination & sorting)

➤ Bill

- POST /bills → Generate bill
- GET /bills → Get all bills

# ▶️ How to Run the Project

- Clone repository

    git clone https://github.com/Sivaram-Kongari/hospital-management-system.git

- Create database in MySQL

    CREATE DATABASE hospital_db;

- Update application.properties

    spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
    spring.datasource.username=root
    spring.datasource.password=yourpassword

- Run application

    mvn spring-boot:run

# 📚 Concepts Practiced

- REST API design
- JPA relationships
- DTO pattern
- ModelMapper
- Pagination & Sorting
- Validation
- Global Exception Handling

# 👨‍💻 Author

Kongari Sivaram