# Mindvault Web

Frontend application for **Mindvault — AI-Powered Knowledge Intelligence Platform**.

Built with React, TypeScript, Vite, Tailwind CSS, and Zustand.

## Features

- User registration and JWT-based authentication
- Document upload and management
- Conversational AI interface
- Semantic document search
- Vector chunk exploration
- Streaming AI responses

AI-powered features require a configured backend and valid OpenAI API credits.

## Getting Started

Run the following commands from the repository root:

```bash
cd frontend/mindvault-web
npm ci
npm run dev
```

The application is available at http://localhost:3000.

## Production Build

```bash
npm run build
```

Build output is generated in the `dist/` directory.

## Code Quality

```bash
npm run lint
```

## Backend Integration

The Vite development server proxies `/api` requests to the Spring Boot backend running at:

http://localhost:8081

Set the `MINDVAULT_API_PROXY_TARGET` environment variable before starting Vite to override the default backend URL.
