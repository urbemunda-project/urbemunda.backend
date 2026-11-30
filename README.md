English | [Italiano](README.it.md)

# UrbeMunda – Backend

UrbeMunda backend: a web app for users to report waste and for waste collection services to manage those reports.

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white)
![REST API](https://img.shields.io/badge/REST%20API-555555)

**Authors:** Eglantin Jani ([@eglantinjani](https://github.com/eglantinjani)), Salvatore Gesualdo ([@salvatoregesualdo](https://github.com/salvatoregesualdo)), Gledjan Meta ([@GledianMeta](https://github.com/GledianMeta)), Pietro Pappalepore ([@Darkheart298](https://github.com/Darkheart298))

**Period:** November 2022 – January 2023

## Context

Web app developed with my team for the **Software Engineering** course.

## Features

- Sign-up and login, also with Google
- Reports with photo, location, waste type and size
- Nearby reports grouped into areas on the map
- Report and waste type management for admins
- User ranking by number of reports

## Installation

Requirements: Java 11 and MySQL.

```bash
git clone https://github.com/urbemunda-project/urbemunda.backend.git
cd urbemunda.backend
```

Create the `comunepulito` database and fill in your MySQL password in `src/main/resources/application.properties`.

## Usage

```bash
./mvnw spring-boot:run
```

The server runs on `http://localhost:8080`. The interface is in [urbemunda.frontend](https://github.com/urbemunda-project/urbemunda.frontend).

## Data

MySQL database with users, reports, areas, waste types and sizes. Tables are created on startup.

## Versions

| Branch | Content |
|---|---|
| [`main`](../../tree/main) | Final version |
| [`exam`](../../tree/exam) | Version presented at the exam |

## Structure

```
urbemunda.backend/
├── src/main/java/com/urbemunda/
│   ├── controller/     # REST API
│   ├── entity/         # database tables
│   ├── service/        # business logic
│   ├── security/       # JWT and CORS
│   └── validation/     # input validation
├── src/main/resources/application.properties
└── pom.xml
```

## License

MIT
