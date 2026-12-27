API Used
GET /transaction/fetch
POST /transaction/insert
DELETE /transaction/delete/{id}
GET /category/fetch
POST /category/insert



Expense Tracker Backend

Spring Boot REST API for the Expense Tracker application.

 Features

- User CRUD operations
- Transaction CRUD operations
- Category CRUD operations
- Categories linked to transactions
- MySQL database integration
- CORS support for the React frontend

Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok

Requirements

- Java 17 or newer
- Maven
- MySQL

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE expenses;

git clone https://github.com/Prudvi9908/expense_backend.git
cd expense_backend
