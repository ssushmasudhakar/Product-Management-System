# Product Management System Mini Project

A full-stack Product CRUD project: Spring Boot 3.5.7 + Java 21 + Spring Data JPA + MySQL, with Bootstrap 5 and Vanilla JavaScript fetch frontend.

## Project Layers
- **Layer 1 REST Controller:** `ProductController` routes requests under `/api/v1/products`.
- **Layer 2 Service:** `ProductService` / `ProductServiceImpl` contains CRUD and report operations.
- **Layer 3 Repository:** `ProductRepository extends JpaRepository<Product, Integer>` and derived queries.
- **Layer 4 Database:** MySQL `Products` table.
- **Frontend:** `src/main/resources/static/index.html`, `css/style.css`, `js/app.js`.

## Requirements
- JDK 21
- Maven 3.9+
- MySQL 8+

## Database Setup
Create database/table using `database.sql` (or allow configured `createDatabaseIfNotExist=true` and Hibernate `ddl-auto=update`).

Default configuration assumes MySQL username `root`, password `root`. Update `src/main/resources/application.properties`, or set environment variables:
- `DB_URL` (default `jdbc:mysql://localhost:3306/productdb?createDatabaseIfNotExist=true`)
- `DB_USERNAME`
- `DB_PASSWORD`

## Run
From the project root:
```bash
mvn spring-boot:run
```
Then open **http://localhost:8080/**.

## REST API
| Method | Endpoint | Purpose | Status |
|---|---|---|---|
| POST | `/api/v1/products` | Create product | 201 |
| GET | `/api/v1/products` | List products | 200 |
| GET | `/api/v1/products/{productId}` | Get by ID | 200 / 404 |
| PUT | `/api/v1/products/{productId}` | Update | 200 / 404 |
| DELETE | `/api/v1/products/{productId}` | Delete | 204 / 404 |
| GET | `/api/v1/products/reports/price?minPrice=100` | Price filter | 200 |
| GET | `/api/v1/products/reports/category?category=Electronics` | Category filter | 200 |
| GET | `/api/v1/products/reports/top-stock?limit=5` | Highest stock | 200 / 400 |

## JSON Example
```json
{
  "productName": "Keyboard",
  "category": "Accessories",
  "price": 799.00,
  "quantity": 25
}
```

Validation: name/category are required; price must be positive (up to 2 decimals); quantity must be 0 or more. UI supports add, edit, delete confirmation, search, price/category filtering, top-stock report and low-stock notice for quantities below 5.
