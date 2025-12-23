# Camunda 7 + Spring Boot + Drools (embedded) demo

## Prereqs
- Java 17+
- Maven
- PostgreSQL running locally (macOS/Homebrew is fine)

## DB config (macOS/Homebrew default-friendly)
This app tries to connect to:

- DB: postgres (env: PGDATABASE)
- User: muhammadiqbal (env: PGUSER)
- Password: empty (env: PGPASSWORD)

Override without editing files:
```bash
export PGDATABASE=postgres
export PGUSER=muhammadiqbal
export PGPASSWORD=""
```

If your local Postgres doesn't have the `postgres` DB yet, you likely need to initialize Postgres (`initdb`) or create it.

## Run
```bash
mvn spring-boot:run
```

## Start the process
Simple helper endpoint:
```bash
curl -X POST "http://localhost:8080/api/start-approval?age=20"
curl -X POST "http://localhost:8080/api/start-approval?age=10"
```

## Camunda Webapps
- Cockpit: http://localhost:8080/camunda/app/cockpit/default/
- Tasklist: http://localhost:8080/camunda/app/tasklist/default/

Login:
- demo / demo

## What it does
- BPMN process key: `approval`
- ServiceTask calls Drools delegate `${evaluateRules}`
- Rule sets `approved=true` if age >= 18
