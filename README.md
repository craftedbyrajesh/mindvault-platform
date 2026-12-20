# Mindvault — AI-Powered Knowledge Intelligence Platform

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Spring AI](https://img.shields.io/badge/Spring%20AI-2.0-6DB33F?style=flat-square)
![React](https://img.shields.io/badge/React-19-61DAFB?style=flat-square&logo=react&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat-square&logo=typescript&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=flat-square&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white)

Mindvault is a full-stack document intelligence and conversational knowledge platform built around **Retrieval-Augmented Generation (RAG)**. It is designed to turn uploaded documents into searchable knowledge, retrieve relevant passages using vector similarity, and generate context-aware responses with source citations.

The project combines a Spring Boot REST API, Spring AI, PostgreSQL with pgvector, and a React frontend. It demonstrates Java backend development, authentication, document processing, AI integration, and database-backed chat memory in a single application.

> **Development status:** Local PostgreSQL, backend startup, frontend startup, and authenticated dashboard access have been verified. Document indexing, semantic search, and AI chat are implemented but still require successful end-to-end verification with available OpenAI API credits. This is a portfolio learning project, not a production deployment.

## Contents

- [Core features](#core-features)
- [System architecture](#system-architecture)
- [RAG pipeline](#rag-pipeline)
- [Technology stack](#technology-stack)
- [Project structure](#project-structure)
- [Getting started](#getting-started)
- [REST API](#rest-api)
- [Screenshots](#screenshots)
- [Verification and roadmap](#verification-and-roadmap)
- [Licensing](#licensing)

## Core features

| Capability | Description |
| --- | --- |
| Authentication | User registration and JWT-based login with Spring Security and BCrypt password encoding. |
| Document management | Upload and manage PDF, DOCX, TXT, Markdown, and CSV files. |
| Document ingestion | Extract text, split it into chunks, enrich chunk metadata, and generate embeddings. |
| Semantic search | Retrieve relevant document chunks using cosine similarity in pgvector. |
| Document-aware Q&A | Generate contextual answers from retrieved passages, with citation metadata where available. |
| Streaming chat | Deliver incremental AI responses through Server-Sent Events (SSE). |
| Conversation memory | Persist backend chat memory with Spring Data JPA; the frontend currently uses browser storage for its conversation list. |
| Interactive frontend | React-based chat workspace, document sidebar, search, upload dialog, and chunk exploration. |
| API documentation | Swagger UI and OpenAPI specifications for exploring REST endpoints. |

## System architecture

```mermaid
flowchart LR
    User["User"] --> Web["React + TypeScript frontend"]
    Web -->|"REST / SSE via Vite proxy"| API["Spring Boot REST API"]
    API --> Security["Spring Security / JWT"]
    Security --> Services["Document and RAG services"]
    Services --> Parser["PDF / Apache Tika readers"]
    Parser --> Splitter["Token-based text chunking"]
    Splitter --> AI["Spring AI / OpenAI"]
    Services --> AI
    AI -->|"Generated embeddings"| Vector["pgvector vector_store"]
    Services -->|"Similarity retrieval"| Vector
    Services --> JPA["Spring Data JPA / Hibernate"]
    JPA --> DB["PostgreSQL: users, documents, conversations, messages"]
    DB --- Vector
    AI -->|"Generated answers"| Services
```

The application uses a layered Spring Boot architecture with separate controllers, services, repositories, entities, DTOs, and configuration classes. PostgreSQL stores both relational application data and vector embeddings.

### Local services

| Component | Address | Responsibility |
| --- | --- | --- |
| Mindvault Web | `http://localhost:3000` | React user interface |
| Mindvault API | `http://localhost:8081` | REST API and RAG orchestration |
| Swagger UI | `http://localhost:8081/swagger-ui.html` | Interactive API documentation |
| PostgreSQL + pgvector | `localhost:5434` | Relational and vector storage |

## RAG pipeline

### 1. Document ingestion

```mermaid
flowchart TD
    A["Upload document"] --> B["Extract text with PDF reader or Tika"]
    B --> C["Split text into token-based chunks"]
    C --> D["Attach document and user metadata"]
    D --> E["Generate embeddings with OpenAI"]
    E --> F["Store vectors in PostgreSQL / pgvector"]
    F --> G["Update document indexing status"]
```

### 2. Retrieval and generation

```mermaid
flowchart TD
    A["User question"] --> B["Generate query embedding"]
    B --> C["Vector similarity search with user/document scope"]
    C --> D["Retrieve top matching chunks"]
    D --> E["Build document context and include chat memory"]
    E --> F["OpenAI chat model"]
    F --> G["Context-aware response with available citations"]
    G --> H["Persist backend conversation memory"]
```

Default development configuration:

| Setting | Value |
| --- | --- |
| Chat model | `gpt-4o-mini` |
| Embedding model | `text-embedding-3-small` |
| Embedding dimensions | 1536 |
| Similarity metric | Cosine distance |
| Vector index | HNSW |
| Chunk size | 700 |
| Default retrieval limit | Top 5 chunks |
| Maximum individual upload | 25 MB |

Model choices and retrieval settings are configurable. A change to the embedding model may require re-indexing documents and updating vector dimensions.

## Technology stack

| Layer | Technologies |
| --- | --- |
| Backend | Java 21, Spring Boot 4.1, Spring MVC |
| AI and RAG | Spring AI 2.0, OpenAI, token-based text splitting |
| Document parsing | Spring AI PDF reader, Apache Tika |
| Persistence | PostgreSQL 16, pgvector, Spring Data JPA, Hibernate |
| Security | Spring Security, JJWT, BCrypt |
| Frontend | React 19, TypeScript, Vite, Tailwind CSS 4 |
| State and API client | Zustand, Axios |
| Documentation | Springdoc OpenAPI, Swagger UI |
| Build and infrastructure | Maven Wrapper, npm, Docker Compose |

## Project structure

```text
mindvault-platform/
├── docs/
├── frontend/
│   └── mindvault-web/
│       ├── public/
│       ├── src/
│       │   ├── components/
│       │   ├── pages/
│       │   ├── services/
│       │   ├── store/
│       │   └── types/
│       ├── package.json
│       └── vite.config.ts
├── src/
│   ├── main/
│   │   ├── java/com/mindvault/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── MindvaultApplication.java
│   │   └── resources/
│   │       ├── application.yaml
│   │       └── application-dev.yml
│   └── test/java/com/mindvault/
├── .env.example
├── docker-compose.yml
├── init.sql
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Getting started

### Prerequisites

- JDK 21
- Node.js 22.12+ (or another Node.js release supported by the locked Vite version) and npm
- Docker Desktop with Docker Compose
- An OpenAI API key with available API credits for embedding generation and chat
- Git

The commands below are for Windows PowerShell. Run them from the repository root unless otherwise specified.

### 1. Clone the repository

```powershell
git clone https://github.com/craftedbyrajesh/mindvault-platform.git
cd mindvault-platform
```

If the repository is private, authenticate with GitHub using an account that has access.

### 2. Configure environment variables

Create a local `.env` from the example, without overwriting an existing file:

```powershell
if (-not (Test-Path .env)) { Copy-Item .env.example .env }
```

Open the root `.env` and supply your own values:

```dotenv
DB_PASSWORD=
OPENAI_API_KEY=
JWT_SECRET=
```

| Variable | Purpose |
| --- | --- |
| `DB_PASSWORD` | PostgreSQL password; match the existing database password if reusing a volume. |
| `OPENAI_API_KEY` | Your private OpenAI API credential. |
| `JWT_SECRET` | A strong, unique signing secret of at least 32 bytes. |

The Spring Boot configuration imports the root `.env` file when the application runs from the project root. Docker Compose also reads the database password from it.

Never commit your populated `.env`. Only the empty `.env.example` belongs in version control. Do not upload private documents to a development deployment without considering that document text is sent to the configured AI provider.

### 3. Start PostgreSQL

```powershell
docker compose up -d postgres
docker compose ps
```

Wait for `mindvault-postgres` to report a healthy status.

The current development configuration retains the database name `docmind` and Compose volume key `ytpgdata` for storage compatibility. Do not delete volumes or rename storage identifiers without planning a migration.

### 4. Start the backend

Import the root Maven project into IntelliJ IDEA with JDK 21. Run:

```text
src/main/java/com/mindvault/MindvaultApplication.java
```

Alternatively, start the API from the project root:

```powershell
.\mvnw.cmd spring-boot:run
```

The API is available at `http://localhost:8081`.

**Windows time zone troubleshooting:** If PostgreSQL reports that `Asia/Calcutta` is an invalid time zone, add `-Duser.timezone=Asia/Kolkata` to the application's IntelliJ run configuration VM options and restart the backend.

### 5. Start the frontend

Open a second terminal, keeping the database and backend running:

```powershell
cd frontend\mindvault-web
npm ci
npm run dev
```

Open [http://localhost:3000](http://localhost:3000). Register a test account and sign in. The Vite development proxy forwards `/api` requests to `http://localhost:8081` by default.

Set `MINDVAULT_API_PROXY_TARGET` before starting Vite if the backend runs at a different address.

### 6. Test the application

1. Register and sign in with a test account.
2. Upload a small, non-sensitive document.
3. Wait until the document is successfully indexed.
4. Search for a concept from the document.
5. Ask a document-grounded question and review its response and available citations.
6. Verify streaming responses and user-scoped retrieval.

If the API returns HTTP 401 from OpenAI, check the API credential. If it returns HTTP 429 with no remaining credits, review your API balance before retrying. A ChatGPT subscription does not itself provide the API quota required by this application.

## REST API

**Base URL:** `http://localhost:8081/api/v1`

Protected endpoints expect an `Authorization: Bearer <token>` header. The registration and login endpoints are public.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| POST | `/auth/register` | Register a user |
| POST | `/auth/login` | Authenticate and obtain JWT |
| POST | `/documents/upload` | Upload and index one document |
| POST | `/documents/upload-multiple` | Upload multiple documents |
| GET | `/documents/user` | List the signed-in user's documents |
| GET | `/documents` | List all documents (admin method) |
| GET | `/documents/{id}` | Get document metadata |
| DELETE | `/documents/{id}` | Delete a document and its vectors |
| POST | `/chat/query` | Ask a question |
| POST | `/chat/stream` | Stream AI answer tokens |
| POST | `/chat/search/similarity` | Search similar document chunks |

Document uploads use multipart form data: `file` for one file and `files` for multiple files.

Explore the request and response schemas in [Swagger UI](http://localhost:8081/swagger-ui.html) once the backend is running.

## Screenshots

Reference images illustrating the interface and intended workflows.
These are not verified results from the current deployment.

### Dashboard

![Dashboard](frontend/screenshots/Screenshot%202026-08-08%20at%205.21.41%E2%80%AFPM.png)

### Conversational AI

![AI Chat](frontend/screenshots/Screenshot%202026-08-08%20at%205.22.02%E2%80%AFPM.png)

### Semantic Search

![Semantic Search](frontend/screenshots/Screenshot%202026-08-08%20at%205.22.12%E2%80%AFPM.png)

### Document Chunks

![Document Chunks](frontend/screenshots/Screenshot%202026-08-08%20at%205.22.23%E2%80%AFPM.png)

## Verification and roadmap

### Local verification completed

- PostgreSQL/pgvector starts successfully in Docker.
- Spring Boot starts and initializes its database connection and vector store.
- React frontend renders and an authenticated dashboard is accessible.
- Maven compilation succeeded during the backend refactor; the uploaded test class contains no executable tests.
- Git repository initialized and development code pushed to GitHub.

### Build and development checks

From the repository root:

```powershell
.\mvnw.cmd clean verify
docker compose config --quiet
```

From the frontend directory:

```powershell
cd frontend\mindvault-web
npm ci
npm run build
npm run lint
```

A successful Maven build alone does not establish automated test coverage. Run the application and functional checks as described above.

### Planned improvements

- [ ] Complete successful document indexing, semantic search, and streaming RAG tests with available API credits.
- [ ] Correct the upload dialog's false-success notification on failed indexing.
- [ ] Enforce and test document and conversation ownership checks consistently.
- [ ] Connect the frontend conversation list to authenticated backend history endpoints.
- [ ] Add unit and integration tests, including cross-user isolation tests.
- [ ] Harden production configuration, CORS, secret handling, and sensitive logging.
- [ ] Containerize the backend and frontend, and introduce GitHub Actions CI/CD.
- [ ] Add verified application screenshots and update architecture documentation.

