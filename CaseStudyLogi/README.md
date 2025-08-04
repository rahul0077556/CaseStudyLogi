# Food Delivery Assignment System

A Spring Boot application for managing food delivery assignments. The system assigns delivery drivers to customer orders based on timing and availability.

## Problem Description

- N customers want to order food
- M delivery drivers are available
- Each customer has order time (O) and travel time (T)
- Drivers can only deliver one order at a time
- Assign lowest index driver first
- If no drivers available, show "No Food :-("

## How to Run

### Prerequisites
- Java 24
- Maven

### Steps
1. Navigate to project directory
2. Run: `mvn spring-boot:run`
3. Open browser: http://localhost:8090

## Testing

### Web Interface
1. Go to http://localhost:8090
2. Click "Load Example" to load test data
3. Click "Assign Deliveries" to see results

### API Testing
```bash
# Test example scenario
curl -X POST http://localhost:8090/api/delivery/assign \
  -H "Content-Type: application/json" \
  -d '{
    "numberOfCustomers": 6,
    "numberOfDrivers": 2,
    "orders": [
      {"orderTime": 1, "travelTime": 10},
      {"orderTime": 4, "travelTime": 20},
      {"orderTime": 15, "travelTime": 5},
      {"orderTime": 22, "travelTime": 20},
      {"orderTime": 24, "travelTime": 10},
      {"orderTime": 25, "travelTime": 10}
    ]
  }'
```

### Unit Tests
```bash
mvn test
```

## Example

Input:
- Customers: 6, Drivers: 2
- Orders: (1,10), (4,20), (15,5), (22,20), (24,10), (25,10)

Output:
```
C1 - D1
C2 - D2
C3 - D1
C4 - D1
C5 - D2
C6 - No Food :-(
```

## Project Structure

```
src/main/java/com/example/CaseStudyLogi/
├── controller/DeliveryController.java
├── service/DeliveryService.java
├── repository/
│   ├── CustomerRepository.java
│   └── DriverRepository.java
├── model/
│   ├── Customer.java
│   └── Driver.java
└── dto/
    ├── DeliveryRequest.java
    └── DeliveryResponse.java
```

## API Endpoints

- POST `/api/delivery/assign` - Assign drivers to orders
- GET `/api/delivery/assignments` - Get current assignments
- DELETE `/api/delivery/clear` - Clear all data
- GET `/api/delivery/health` - Health check 