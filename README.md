# Inventory Tracking System - Microservices Project

## 📋 Project Overview

This project demonstrates the evolution from a **Monolithic Architecture** to a **Microservices Architecture** for an inventory tracking system. The system manages items, suppliers, and transactions similar to an e-commerce platform with products, vendors, and sales.

### Key Features
- **Item Management**: Track inventory items with quantity and pricing
- **Supplier Management**: Manage supplier information and contacts
- **Transaction Processing**: Record purchases, sales, returns, and adjustments
- **Automated Inventory Updates**: Transaction-based inventory adjustments
- **Inter-service Communication**: REST-based service integration
- **Health Monitoring**: Spring Boot Actuator endpoints
- **Containerization**: Docker support for all microservices
- **Database Management**: PostgreSQL with PGAdmin

---

## 🏗️ Architecture

### Monolithic Application
- **Service**: `InventoryTrackingSystem`
- **Database**: H2 (in-memory)
- **Port**: 8080 (default)
- **All entities in a single application**

### Microservices Architecture
1. **ItemService** (Port: 8081)
   - Manages items (id, name, quantity, price, description)
   - PostgreSQL database: `item_service_db`
   
2. **SupplierService** (Port: 8082)
   - Manages suppliers (id, name, contact, location, notes)
   - PostgreSQL database: `supplier_service_db`
   
3. **TransactionService** (Port: 8083)
   - Manages transactions (id, type, date, quantity, itemId, supplierId, remarks)
   - PostgreSQL database: `transaction_service_db`
   - Communicates with ItemService via REST API

4. **PGAdmin** (Port: 5050)
   - Web-based PostgreSQL management interface
   - Credentials: admin@example.com / admin

---

## 🚀 Getting Started

### Prerequisites
- Java 17+ (for monolithic)
- Java 21+ (for microservices)
- Maven 3.6+
- Docker & Docker Compose
- Postman (for API testing)

### Running the Monolithic Application

1. Navigate to the monolithic directory:
```bash
cd InventoryTrackingSystem
```

2. Build the application:
```bash
mvnw clean package
```

3. Run the application:
```bash
mvnw spring-boot:run
```

4. Access the application:
   - API Base URL: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
   - Actuator Health: http://localhost:8080/actuator/health

### Running the Microservices with Docker

1. Navigate to the project root:
```bash
cd CA2_MicroService
```

2. Build and start all services:
```bash
docker-compose up --build
```

3. Stop all services:
```bash
docker-compose down
```

4. Stop and remove volumes (clean state):
```bash
docker-compose down -v
```

### Access URLs

#### Microservices
- **ItemService**: http://localhost:8081/api/items
- **SupplierService**: http://localhost:8082/api/suppliers
- **TransactionService**: http://localhost:8083/api/transactions

#### Health Endpoints
- ItemService Health: http://localhost:8081/actuator/health
- SupplierService Health: http://localhost:8082/actuator/health
- TransactionService Health: http://localhost:8083/actuator/health

#### Database Management
- **PGAdmin**: http://localhost:5050
  - Email: admin@example.com
  - Password: admin

#### PostgreSQL Databases
- ItemService DB: localhost:5432 (item_service_db)
- SupplierService DB: localhost:5433 (supplier_service_db)
- TransactionService DB: localhost:5434 (transaction_service_db)
- Username: postgres
- Password: root

---

## 📊 API Endpoints

### ItemService (Port 8081)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/items | Create a new item |
| GET | /api/items | Get all items |
| GET | /api/items/{id} | Get item by ID |
| PUT | /api/items/{id} | Update item |
| DELETE | /api/items/{id} | Delete item |
| PUT | /api/items/{id}/quantity?quantityChange={amount} | Update item quantity |

**Sample Item JSON:**
```json
{
  "name": "Laptop",
  "quantity": 50,
  "price": 999.99,
  "description": "High-performance laptop"
}
```

### SupplierService (Port 8082)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/suppliers | Create a new supplier |
| GET | /api/suppliers | Get all suppliers |
| GET | /api/suppliers/{id} | Get supplier by ID |
| PUT | /api/suppliers/{id} | Update supplier |
| DELETE | /api/suppliers/{id} | Delete supplier |

**Sample Supplier JSON:**
```json
{
  "name": "Tech Supplies Inc",
  "contact": "+1-555-0123",
  "location": "New York, USA",
  "notes": "Premium electronics supplier"
}
```

### TransactionService (Port 8083)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/transactions | Create a new transaction |
| GET | /api/transactions | Get all transactions |
| GET | /api/transactions/{id} | Get transaction by ID |
| GET | /api/transactions/item/{itemId} | Get transactions by item |
| GET | /api/transactions/supplier/{supplierId} | Get transactions by supplier |

**Sample Transaction JSON:**
```json
{
  "type": "PURCHASE",
  "date": "2024-11-16T10:30:00",
  "quantity": 10,
  "itemId": 1,
  "supplierId": 1,
  "remarks": "Initial stock purchase"
}
```

**Transaction Types:**
- `PURCHASE`: Increases inventory
- `SALE`: Decreases inventory
- `RETURN`: Increases inventory
- `ADJUSTMENT`: Adjusts inventory (can be positive or negative)

---

## 🧪 Testing Guide

### Step 1: Verify Services are Running

```bash
# Check ItemService health
curl http://localhost:8081/actuator/health

# Check SupplierService health
curl http://localhost:8082/actuator/health

# Check TransactionService health
curl http://localhost:8083/actuator/health
```

### Step 2: Create Test Data

1. **Create an Item:**
```bash
curl -X POST http://localhost:8081/api/items \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Laptop\",\"quantity\":100,\"price\":999.99,\"description\":\"Dell XPS 15\"}"
```

2. **Create a Supplier:**
```bash
curl -X POST http://localhost:8082/api/suppliers \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Tech Corp\",\"contact\":\"+1-555-0123\",\"location\":\"San Francisco\",\"notes\":\"Primary supplier\"}"
```

3. **Create a Transaction (Purchase):**
```bash
curl -X POST http://localhost:8083/api/transactions \
  -H "Content-Type: application/json" \
  -d "{\"type\":\"PURCHASE\",\"date\":\"2024-11-16T10:00:00\",\"quantity\":50,\"itemId\":1,\"supplierId\":1,\"remarks\":\"Restock\"}"
```

4. **Verify Item Quantity Updated:**
```bash
curl http://localhost:8081/api/items/1
```

### Step 3: Test Complete Workflow

1. Create 2-3 items
2. Create 2-3 suppliers
3. Create multiple transactions (PURCHASE, SALE, RETURN)
4. Verify inventory updates
5. Query transactions by item and supplier

### Step 4: Using Postman

Import the provided Postman collection (`postman_collection.json`) which includes:
- Pre-configured requests for all endpoints
- Environment variables for base URLs
- Sample request bodies
- Test scripts for validation

---

## 🔧 Configuration

### Application Properties

**ItemService** (`ItemService/src/main/resources/application.properties`):
```properties
spring.application.name=ItemService
server.port=8081
spring.datasource.url=jdbc:postgresql://localhost:5432/item_service_db
```

**SupplierService** (`SupplierService/src/main/resources/application.properties`):
```properties
spring.application.name=SupplierService
server.port=8082
spring.datasource.url=jdbc:postgresql://localhost:5432/supplier_service_db
```

**TransactionService** (`TransactionService/src/main/resources/application.properties`):
```properties
spring.application.name=TransactionService
server.port=8083
spring.datasource.url=jdbc:postgresql://localhost:5432/transaction_service_db
```

### Docker Configuration

The `docker-compose.yml` file orchestrates:
- 3 PostgreSQL databases (one per service)
- 3 Spring Boot microservices
- PGAdmin for database management
- Custom network for inter-service communication

---

## 🗄️ Database Setup with PGAdmin

1. Access PGAdmin at http://localhost:5050
2. Login with admin@example.com / admin
3. Add servers:
   - **ItemService DB**:
     - Host: postgres_item_db
     - Port: 5432
     - Database: item_service_db
     - Username: postgres
     - Password: root
   
   - **SupplierService DB**:
     - Host: postgres_supplier_db
     - Port: 5432
     - Database: supplier_service_db
     - Username: postgres
     - Password: root
   
   - **TransactionService DB**:
     - Host: postgres_transaction_db
     - Port: 5432
     - Database: transaction_service_db
     - Username: postgres
     - Password: root

---

## 📈 Monitoring with Actuator

Each service exposes actuator endpoints:

### Health Check
- GET `/actuator/health` - Service health status

### Metrics
- GET `/actuator/metrics` - Available metrics
- GET `/actuator/metrics/{metricName}` - Specific metric

Example:
```bash
curl http://localhost:8081/actuator/metrics/jvm.memory.used
```

---

## 🐛 Troubleshooting

### Issue: Services can't connect to database

**Solution:**
1. Check if PostgreSQL containers are running:
   ```bash
   docker ps
   ```
2. Check container logs:
   ```bash
   docker logs postgres_item_db
   ```

### Issue: Port already in use

**Solution:**
1. Stop conflicting services or change ports in `docker-compose.yml`
2. Or stop all Docker containers:
   ```bash
   docker-compose down
   ```

### Issue: Services can't communicate

**Solution:**
1. Verify all services are on the same Docker network
2. Check service URLs in environment variables
3. Review logs: `docker-compose logs transaction-service`

### Issue: Build fails

**Solution:**
1. Clean Maven cache:
   ```bash
   cd ItemService
   mvnw clean
   ```
2. Rebuild Docker images:
   ```bash
   docker-compose build --no-cache
   ```

---

## 📁 Project Structure

```
CA2_MicroService/
├── docker-compose.yml
├── README.md
├── InventoryTrackingSystem/          # Monolithic Application
│   ├── src/main/java/.../
│   │   ├── entity/                   # Item, Supplier, Transaction
│   │   ├── dto/                      # Data Transfer Objects
│   │   ├── repository/               # JPA Repositories
│   │   ├── service/                  # Business Logic
│   │   └── controller/               # REST Controllers
│   ├── src/main/resources/
│   │   └── application.properties    # H2 Configuration
│   └── pom.xml
│
├── ItemService/                      # Item Microservice
│   ├── src/main/java/.../
│   │   ├── entity/Item.java
│   │   ├── dto/ItemDTO.java
│   │   ├── repository/ItemRepository.java
│   │   ├── service/ItemService.java
│   │   └── controller/ItemController.java
│   ├── src/main/resources/
│   │   └── application.properties    # PostgreSQL Config
│   ├── Dockerfile
│   └── pom.xml
│
├── SupplierService/                  # Supplier Microservice
│   ├── src/main/java/.../
│   │   ├── entity/Supplier.java
│   │   ├── dto/SupplierDTO.java
│   │   ├── repository/SupplierRepository.java
│   │   ├── service/SupplierService.java
│   │   └── controller/SupplierController.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── Dockerfile
│   └── pom.xml
│
└── TransactionService/               # Transaction Microservice
    ├── src/main/java/.../
    │   ├── entity/Transaction.java
    │   ├── dto/                      # TransactionDTO, ItemDTO, SupplierDTO
    │   ├── repository/TransactionRepository.java
    │   ├── service/TransactionService.java
    │   ├── controller/TransactionController.java
    │   ├── client/                   # REST clients for inter-service calls
    │   │   ├── ItemServiceClient.java
    │   │   └── SupplierServiceClient.java
    │   └── config/RestTemplateConfig.java
    ├── src/main/resources/
    │   └── application.properties
    ├── Dockerfile
    └── pom.xml
```

---

## 🎯 Key Learning Points

1. **Monolithic vs Microservices**: Understanding the transition and trade-offs
2. **Service Independence**: Each microservice has its own database
3. **Inter-service Communication**: REST-based synchronous communication
4. **Docker Containerization**: Packaging and deploying services
5. **Docker Compose**: Orchestrating multi-container applications
6. **Health Monitoring**: Using Spring Boot Actuator
7. **Database Management**: PostgreSQL with PGAdmin
8. **API Design**: RESTful principles and DTOs

---

## 📝 Next Steps / Enhancements

- [ ] Add authentication and authorization (Spring Security + JWT)
- [ ] Implement API Gateway (Spring Cloud Gateway)
- [ ] Add service discovery (Eureka)
- [ ] Implement circuit breakers (Resilience4j)
- [ ] Add distributed tracing (Sleuth + Zipkin)
- [ ] Implement event-driven communication (Kafka/RabbitMQ)
- [ ] Add caching (Redis)
- [ ] Implement rate limiting
- [ ] Add comprehensive unit and integration tests
- [ ] Create frontend application (React/Angular)

---

## 👥 Authors

Developed as part of Microservices Architecture learning project.

---

## 📄 License

This project is for educational purposes.

