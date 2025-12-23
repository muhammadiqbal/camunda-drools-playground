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


***

## ▶️ Running the Drools Demo (Shell Script)

This project includes a shell script to demonstrate how Drools rules are executed in the application.

##Prerequisites

Java 11+

Maven

Bash-compatible shell (macOS / Linux)


## Steps to Run the Demo

Clone the repository

git clone https://github.com/muhammadiqbal/camunda-drools-playground.git
cd camunda-drools-playground


## Make the script executable

chmod +x run-drools-demo.sh


## Run the Drools demo

./run-drools-demo.sh


## What This Script Does

Builds the Spring Boot application

Starts the application locally

Executes predefined Drools use cases

Prints:

Fired rules

Rule evaluation results

Decision outputs in the console

This allows you to quickly understand how Drools forward-chaining rules are evaluated and fired without manually calling APIs.

Expected Output (Example)
```bash
============================================================
CASE: 20_simple_one_txn
POST http://localhost:8080/api/start-approval
PAYLOAD: {"age":30,"incomeMonthly":10000000,"country":"ID","transactions":[{"amount":100000,"category":"TRANSPORT","channel":"CARD","timestamp":"2025-12-12T08:30:00"}]}
------------------------------------------------------------
{"processInstanceId":"55e2ed9c-dbee-11f0-ae6c-0e3c3765b100","definitionId":"approval:1:196301cb-db54-11f0-aede-c2ef128be984"}
HTTP_STATUS:200

``` 

## Notes

You can modify Drools rules under src/main/resources/rules/

The shell script can be extended to test additional scenarios