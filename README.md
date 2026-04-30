# UUID v7 Demo — Spring Boot + Netflix DGS + PostgreSQL

## Stack
- Java 21 + Spring Boot 3.2
- Netflix DGS (schema-first GraphQL)
- Spring Data JPA + Hibernate
- PostgreSQL 16
- Flyway (migrations)
- uuid-creator 6.1.1 (UUID v7)

## Why UUID v7?
UUID v7 embeds a **Unix millisecond timestamp** in its most significant bits.
This means `ORDER BY id` gives chronological insertion order with no extra index needed,
while still being globally unique and collision-resistant.

---

## Quick Start

### 1. Start PostgreSQL
```bash
docker compose up -d
```

### 2. Run the app
```bash
./mvnw spring-boot:run
```

### 3. Open GraphiQL
http://localhost:8080/graphiql

---

## Sample GraphQL Operations

### Create an event
```graphql
mutation {
  createEvent(input: {
    title: "Spring Boot Conference"
    description: "Annual Java developer conference"
    location: "Berlin"
    eventDate: "2025-09-15T09:00:00"
    organizer: "JUG Berlin"
  }) {
    id
    title
    createdAt
  }
}
```

### Query all events (chronological order via UUID v7)
```graphql
query {
  events {
    id
    title
    location
    eventDate
    organizer
    createdAt
  }
}
```

### Query single event
```graphql
query {
  event(id: "YOUR-UUID-HERE") {
    id
    title
    description
  }
}
```

### Query by organizer
```graphql
query {
  eventsByOrganizer(organizer: "JUG Berlin") {
    id
    title
    eventDate
  }
}
```

---

## UUID v7 Ordering Demo

Run the unit test to see UUID v7 chronological ordering without a database:
```bash
./mvnw test -Dtest=UuidV7OrderingTest
```

Or insert several events via mutation and observe that the returned `id` values
increase lexicographically — earlier events always have a lower UUID.

---

## Project Structure
```
src/main/java/com/demo/uuiddemo/
├── UuidDemoApplication.java
├── config/
│   ├── DgsConfig.java          # DGS wiring config
│   └── EventTypeResolver.java  # UUID/date -> String serialisation
├── entity/
│   └── Event.java              # JPA entity with UUID v7 id
├── repository/
│   └── EventRepository.java    # ORDER BY id (= ORDER BY time)
├── service/
│   └── EventService.java       # UuidCreator.getTimeOrderedEpoch() here
└── resolver/
    ├── EventResolver.java      # @DgsQuery / @DgsMutation
    └── input/
        └── CreateEventInput.java
```
