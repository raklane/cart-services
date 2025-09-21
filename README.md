# Cart Service

A Spring Boot microservice that provides shopping cart functionality with REST APIs.

## Features

- Create and manage shopping carts
- Add/update/remove items from carts
- Cart checkout process
- In-memory H2 database for development
- RESTful API with Swagger documentation
- JPA/Hibernate for data persistence

## Technology Stack

- Java 17
- Spring Boot 3.1.4
- Spring Data JPA
- H2 Database
- Lombok
- Swagger/OpenAPI 3.0

## API Endpoints

### Cart Operations

```
POST    /api/carts                      - Create a new cart
GET     /api/carts/{id}                 - Get cart by ID
DELETE  /api/carts/{id}                 - Delete cart
POST    /api/carts/{id}/checkout        - Checkout cart
```

### Cart Item Operations

```
POST    /api/carts/{id}/items           - Add item to cart
PUT     /api/carts/{id}/items/{itemId}  - Update item quantity
DELETE  /api/carts/{id}/items/{itemId}  - Remove item from cart
```

## Quick Start

1. Clone the repository
2. Build the project:
   ```bash
   ./mvnw clean install
   ```
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Access the API documentation:
   - Swagger UI: http://localhost:8080/swagger-ui.html
   - API Docs: http://localhost:8080/v3/api-docs

## Database

The service uses H2 in-memory database. You can access the H2 console at:
- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:cartdb
- Username: sa
- Password: (empty)

## Project Structure

```
src/main/java/com/rakesh/cartservice/
├── CartServiceApplication.java       # Application entry point
├── controller/                       # REST controllers
│   └── CartController.java
├── model/                           # Domain entities
│   ├── Cart.java
│   └── CartItem.java
├── repository/                      # JPA repositories
│   └── CartRepository.java
└── service/                        # Business logic
    └── CartService.java
```

## Features Details

### Cart Management
- Create new shopping carts
- Retrieve cart details by ID
- Delete carts
- Checkout process

### Cart Items
- Add items with product ID, quantity, and unit price
- Update item quantities
- Remove items from cart
- Automatic subtotal calculation
- Total amount tracking

## Error Handling

The service includes comprehensive error handling for:
- Cart not found
- Invalid item operations
- Invalid quantities
- Checkout validation

## Development

To run tests:
```bash
./mvnw test
```

To build and run with debug logging:
```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments=--logging.level.com.rakesh=DEBUG
```

## API Examples

### Create a Cart
```bash
curl -X POST http://localhost:8080/api/carts
```

### Add Item to Cart
```bash
curl -X POST 'http://localhost:8080/api/carts/1/items?productId=123&quantity=2&unitPrice=9.99'
```

### Update Item Quantity
```bash
curl -X PUT 'http://localhost:8080/api/carts/1/items/123?quantity=3'
```

### Checkout Cart
```bash
curl -X POST http://localhost:8080/api/carts/1/checkout
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.
