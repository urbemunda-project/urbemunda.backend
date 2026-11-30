[English](README.md) | Italiano

# UrbeMunda – Backend

Backend UrbeMunda, una web app per segnalare i rifiuti in città e aiutare i servizi di raccolta a gestire le segnalazioni.

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white)
![REST API](https://img.shields.io/badge/REST%20API-555555)

**Autori:** Eglantin Jani ([@eglantinjani](https://github.com/eglantinjani)), Salvatore Gesualdo ([@salvatoregesualdo](https://github.com/salvatoregesualdo)), Gledjan Meta ([@GledianMeta](https://github.com/GledianMeta)), Pietro Pappalepore ([@Darkheart298](https://github.com/Darkheart298))

**Periodo:** novembre 2022 – gennaio 2023

## Contesto

Progetto sviluppato in team per il corso **Software Engineering**.

## Funzionalità

- Registrazione e login, anche con Google
- Segnalazioni con foto, posizione, tipo e dimensione del rifiuto
- Segnalazioni vicine raggruppate in zone sulla mappa
- Gestione delle segnalazioni e dei tipi di rifiuto per gli amministratori
- Classifica degli utenti per numero di segnalazioni

## Installazione

Requisiti: Java 11 e MySQL.

```bash
git clone https://github.com/urbemunda-project/urbemunda.backend.git
cd urbemunda.backend
```

Crea il database `comunepulito` e inserisci la password di MySQL in `src/main/resources/application.properties`.

## Uso

```bash
./mvnw spring-boot:run
```

Il server parte su `http://localhost:8080`. L'interfaccia è in [urbemunda.frontend](https://github.com/urbemunda-project/urbemunda.frontend).

## Dati

Database MySQL con utenti, segnalazioni, zone, tipi e dimensioni dei rifiuti. Le tabelle si creano all'avvio.

## Versioni

| Branch | Contenuto |
|---|---|
| [`main`](../../tree/main) | Versione finale |
| [`exam`](../../tree/exam) | Versione presentata all'esame |

## Struttura

```
urbemunda.backend/
├── src/main/java/com/urbemunda/
│   ├── controller/     # API REST
│   ├── entity/         # tabelle del database
│   ├── service/        # logica
│   ├── security/       # JWT e CORS
│   └── validation/     # controlli sui dati
├── src/main/resources/application.properties
└── pom.xml
```

## Licenza

MIT
