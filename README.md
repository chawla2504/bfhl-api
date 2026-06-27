# BFHL REST API

Java Spring Boot API for the Chitkara Java Assignment (27 June 2026).

## Endpoints

- `GET /health` - Health check
- `POST /bfhl` - Process input data array

## Local Run

```bash
./apache-maven-3.9.9/bin/mvn spring-boot:run
```

## Configuration

Update your details in `src/main/resources/application.properties`:

```properties
bfhl.full-name=your_full_name
bfhl.dob=ddmmyyyy
bfhl.email=your@email.com
bfhl.roll-number=YOURROLL
```
