# Bajaj Trading SDK

A Wrapper SDK for Trading APIs built with Java Spring Boot - Campus Hiring Assignment

## 📋 Overview

This project simulates core trading workflows including:
- Fetching tradable instruments
- Placing and managing orders (BUY/SELL, MARKET/LIMIT)
- Viewing executed trades
- Checking portfolio holdings

### ✨ AI-Inspired Features

1. **Explainable Order Execution**: Every order includes an `executionReason` field that clearly explains why the order was executed or is pending
2. **Pre-Order Risk Flagging**: Orders with value > ₹50,000 are automatically flagged as `highRisk: true`

## 🚀 Quick Start

### Prerequisites

- **Java 17 or higher** ([Download](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.6+** ([Download](https://maven.apache.org/download.cgi))

### Installation

```bash
# Clone or navigate to the project directory
cd bajaj\ assignment

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

### Base URL
```
http://localhost:8080
```

### Interactive API Docs (Swagger)
Once the application is running, access the Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

## 📖 API Endpoints

### 1. Get Instruments
Fetch list of tradable instruments

**Endpoint**: `GET /api/v1/instruments`

**Example**:
```bash
curl http://localhost:8080/api/v1/instruments
```

**Response**:
```json
{
  "status": "success",
  "data": [
    {
      "symbol": "RELIANCE",
      "exchange": "NSE",
      "instrumentType": "EQUITY",
      "lastTradedPrice": 2450.50
    },
    {
      "symbol": "TCS",
      "exchange": "NSE",
      "instrumentType": "EQUITY",
      "lastTradedPrice": 3650.75
    }
  ]
}
```

---

### 2. Place Order
Place a new BUY or SELL order (MARKET or LIMIT)

**Endpoint**: `POST /api/v1/orders`

**Request Body**:
```json
{
  "symbol": "RELIANCE",
  "orderType": "BUY",
  "orderStyle": "MARKET",
  "quantity": 10
}
```

**Example**:
```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "symbol": "RELIANCE",
    "orderType": "BUY",
    "orderStyle": "MARKET",
    "quantity": 10
  }'
```

**Response**:
```json
{
  "status": "success",
  "data": {
    "orderId": "a7f3c8d2-4e5f-6789-b0c1-d2e3f4a5b6c7",
    "status": "NEW",
    "highRisk": false,
    "executionReason": "Market order will execute immediately at last traded price"
  }
}
```

**LIMIT Order Example**:
```bash
curl -X POST http://localhost:8080/api/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "symbol": "RELIANCE",
    "orderType": "BUY",
    "orderStyle": "LIMIT",
    "quantity": 25,
    "price": 2400.00
  }'
```

---

### 3. Get Order Status
Fetch order details and current status

**Endpoint**: `GET /api/v1/orders/{orderId}`

**Example**:
```bash
curl http://localhost:8080/api/v1/orders/a7f3c8d2-4e5f-6789-b0c1-d2e3f4a5b6c7
```

**Response**:
```json
{
  "status": "success",
  "data": {
    "orderId": "a7f3c8d2-4e5f-6789-b0c1-d2e3f4a5b6c7",
    "symbol": "RELIANCE",
    "orderType": "BUY",
    "orderStyle": "MARKET",
    "quantity": 10,
    "price": 2450.50,
    "status": "EXECUTED",
    "highRisk": false,
    "executionReason": "Market order executed immediately at last traded price",
    "timestamp": "2026-01-08T15:30:45"
  }
}
```

---

### 4. Get Trades
Fetch list of all executed trades

**Endpoint**: `GET /api/v1/trades`

**Example**:
```bash
curl http://localhost:8080/api/v1/trades
```

**Response**:
```json
{
  "status": "success",
  "data": [
    {
      "tradeId": "b8e4d3c2-5f6a-7890-c1d2-e3f4a5b6c7d8",
      "orderId": "a7f3c8d2-4e5f-6789-b0c1-d2e3f4a5b6c7",
      "symbol": "RELIANCE",
      "quantity": 10,
      "executionPrice": 2450.50,
      "timestamp": "2026-01-08T15:30:45"
    }
  ]
}
```

---

### 5. Get Portfolio
Fetch current portfolio holdings

**Endpoint**: `GET /api/v1/portfolio`

**Example**:
```bash
curl http://localhost:8080/api/v1/portfolio
```

**Response**:
```json
{
  "status": "success",
  "data": [
    {
      "symbol": "RELIANCE",
      "quantity": 10,
      "averagePrice": 2450.50,
      "currentValue": 24505.00
    }
  ]
}
```

## 🎯 Order Execution Simulation

### MARKET Orders
- Execute **immediately** at the last traded price
- Status progression: `NEW → EXECUTED`
- Execution reason: "Market order executed immediately at last traded price"

### LIMIT Orders
- Placed first with status `PLACED`
- Simulated execution after 2-5 seconds if price matches
- **BUY**: Executes if `limitPrice >= lastTradedPrice`
- **SELL**: Executes if `limitPrice <= lastTradedPrice`
- Status progression: `NEW → PLACED → EXECUTED` (if matched)

## ⚙️ Technical Implementation

### Technology Stack
- **Backend**: Java 17 + Spring Boot 3.2.1
- **API Format**: RESTful JSON
- **Storage**: In-memory (ConcurrentHashMap for thread-safety)
- **Documentation**: SpringDoc OpenAPI 3.0
- **Testing**: JUnit 5 + MockMvc + Mockito
- **Build Tool**: Maven

### Project Structure
```
src/
├── main/
│   ├── java/com/bajaj/trading/
│   │   ├── controller/      # REST controllers
│   │   ├── service/         # Business logic
│   │   ├── model/           # Entity/DTO models
│   │   ├── repository/      # In-memory storage
│   │   ├── exception/       # Error handling
│   │   ├── config/          # Swagger config
│   │   └── TradingSdkApplication.java
│   └── resources/
│       └── application.properties
└── test/java/               # Unit tests
```

### Key Features
✅ RESTful API design principles  
✅ Comprehensive input validation with Jakarta Validation  
✅ Centralized exception handling with `@RestControllerAdvice`  
✅ Thread-safe in-memory storage using `ConcurrentHashMap`  
✅ Asynchronous order execution simulation  
✅ SLF4J logging  
✅ Swagger/OpenAPI documentation  
✅ Unit tests for critical APIs  

## 📝 Assumptions

1. **No Authentication**: Authentication is mocked (not required for this assignment)
2. **In-Memory Storage**: Data resets on application restart (no persistence)
3. **Mock Data**: Pre-populated with 20 NSE/BSE stock instruments
4. **Simple Execution Logic**: Simulates order execution without real market connectivity
5. **No Real-Time Updates**: Prices are static (not fetched from live market)

## 🧪 Testing

### Run Unit Tests
```bash
mvn test
```

### Generate Code Coverage Report
```bash
mvn test jacoco:report
```

The coverage report will be available at `target/site/jacoco/index.html`

### Test Coverage
- ✅ Order validation (quantity > 0, price for LIMIT)
- ✅ High-risk order flagging (value > ₹50,000)
- ✅ Symbol validation
- ✅ Order execution simulation
- ✅ Portfolio calculation accuracy

## 🔍 Error Handling

### Validation Errors (400 Bad Request)
```json
{
  "status": "error",
  "message": "quantity: Quantity must be greater than 0",
  "code": "VALIDATION_ERROR"
}
```

### Resource Not Found (404)
```json
{
  "status": "error",
  "message": "Order not found: invalid-id",
  "code": "RESOURCE_NOT_FOUND"
}
```

### Internal Errors (500)
```json
{
  "status": "error",
  "message": "An unexpected error occurred",
  "code": "INTERNAL_ERROR"
}
```

## 📊 Sample Workflow

1. **Check available instruments**:
   ```bash
   curl http://localhost:8080/api/v1/instruments
   ```

2. **Place a MARKET order**:
   ```bash
   curl -X POST http://localhost:8080/api/v1/orders \
     -H "Content-Type: application/json" \
     -d '{"symbol":"TCS","orderType":"BUY","orderStyle":"MARKET","quantity":5}'
   ```

3. **Check order status** (use orderId from step 2):
   ```bash
   curl http://localhost:8080/api/v1/orders/{orderId}
   ```

4. **View executed trades**:
   ```bash
   curl http://localhost:8080/api/v1/trades
   ```

5. **Check portfolio**:
   ```bash
   curl http://localhost:8080/api/v1/portfolio
   ```

## 🎓 Evaluation Highlights

This implementation demonstrates:

- ✅ **Clear API Design**: RESTful principles with consistent response structure
- ✅ **Code Quality**: Clean separation of concerns (Controller → Service → Repository)
- ✅ **Error Handling**: Comprehensive validation and centralized exception handling
- ✅ **Documentation**: Auto-generated Swagger UI + detailed README
- ✅ **AI-Inspired Thinking**: Risk flagging and explainable execution
- ✅ **Industry Awareness**: Realistic trading workflows and terminology
- ✅ **Testing**: Unit tests with MockMvc and Mockito
- ✅ **Logging**: SLF4J for debugging and audit trails

## 📧 Contact

For questions or clarifications, please contact:
- **Email**: support@bajajbroking.com
- **Assignment**: Campus Hiring - Trading SDK

---

**Note**: This is a simulation/assignment project. No real market connectivity or live trading is involved.
