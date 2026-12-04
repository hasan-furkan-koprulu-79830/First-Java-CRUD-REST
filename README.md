# First-Java-CRUD-REST

**Student:** Hasan Furkan Koprulu

**Student ID:** 79830

A small customer management application built with Spring Boot and Vaadin.
The Vaadin page and the REST API both use the same `CustomerRepository`, so
they always show the same data.

## Requirements

- Java 21
- Maven

## How to run

```bash
mvn spring-boot:run
```

Then open:

- GUI: http://localhost:8080
- API: http://localhost:8080/api/customers

## API endpoints

| Method | Path | Description | Status codes |
|---|---|---|---|
| GET | `/api/customers` | List all customers. Optional `name` parameter filters by first or last name (ignore case). | 200 |
| GET | `/api/customers/{id}` | Get one customer. | 200, 404 |
| POST | `/api/customers` | Create a customer. First name and last name are required. | 201, 400 |
| PUT | `/api/customers/{id}` | Update a customer. First name and last name are required. | 200, 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer. | 204, 404 |
| GET | `/api/info` | Application name, version and student id. | 200 |
| GET | `/api/customers/statistics` | Number of customers and the partner's student id. | 200 |

## Example requests

### Get all customers

```bash
curl http://localhost:8080/api/customers
```

```json
[
  {
    "id": 1,
    "firstName": "Jack",
    "lastName": "Bauer",
    "email": "jack.bauer@example.com"
  },
  {
    "id": 2,
    "firstName": "Chloe",
    "lastName": "O'Brian",
    "email": "chloe.obrian@example.com"
  }
]
```

### Get one customer

```bash
curl http://localhost:8080/api/customers/1
```

```json
{
  "id": 1,
  "firstName": "Jack",
  "lastName": "Bauer",
  "email": "jack.bauer@example.com"
}
```

### Filter customers by name

```bash
curl "http://localhost:8080/api/customers?name=Bauer"
```

```json
[
  {
    "id": 1,
    "firstName": "Jack",
    "lastName": "Bauer",
    "email": "jack.bauer@example.com"
  },
  {
    "id": 3,
    "firstName": "Kim",
    "lastName": "Bauer",
    "email": "kim.bauer@example.com"
  }
]
```

### Create a customer

```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName": "Anna", "lastName": "Smith", "email": "anna.smith@example.com"}'
```

```json
{
  "id": 7,
  "firstName": "Anna",
  "lastName": "Smith",
  "email": "anna.smith@example.com"
}
```

### Update a customer

```bash
curl -X PUT http://localhost:8080/api/customers/7 \
  -H "Content-Type: application/json" \
  -d '{"firstName": "Anna", "lastName": "Miller", "email": "anna.miller@example.com"}'
```

```json
{
  "id": 7,
  "firstName": "Anna",
  "lastName": "Miller",
  "email": "anna.miller@example.com"
}
```

### Delete a customer

```bash
curl -X DELETE http://localhost:8080/api/customers/7
```

The response is `204 No Content` with an empty body.

### 404 example

```bash
curl -i http://localhost:8080/api/customers/99
```

```json
{
  "error": "Customer with id 99 not found"
}
```

### 400 example

```bash
curl -i -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName": "Anna"}'
```

```json
{
  "error": "First name and last name are required"
}
```

### Application info

```bash
curl http://localhost:8080/api/info
```

```json
{
  "studentId": "79830",
  "applicationName": "First-Java-CRUD-REST",
  "version": "1.0.0"
}
```

### Customer statistics

```bash
curl http://localhost:8080/api/customers/statistics
```

```json
{
  "totalCustomers": 6,
  "contributorStudentId": "79881"
}
```

## Screenshots

![app-running](doc/app-running.png)

![get-all](doc/get-all.png)

![get-by-id](doc/get-by-id.png)

![post](doc/post.png)

![put](doc/put.png)

![delete](doc/delete.png)

![filter](doc/filter.png)

![error-404](doc/error-404.png)

![statistics](doc/statistics.png)


## Team collaboration

My partner is Berkay Boyar (student ID 79881).

- Partner's Pull Request in this repository: https://github.com/hasan-furkan-koprulu-79830/First-Java-CRUD-REST/pull/1
- My Pull Request in my partner's repository: https://github.com/berkay-boyar-79881/First-Java-CRUD-REST/pull/1
