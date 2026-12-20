# MindVault AI Frontend

A modern React + TypeScript + Tailwind CSS v4 frontend for the MindVault AI document intelligence platform.

## Getting Started

```bash
cd frontend/mindvault-web
npm install
npm run dev        # http://localhost:3000
npm run build      # production build → dist/
```

The dev server proxies `/api` → `http://localhost:8081` automatically.

Set `MINDVAULT_API_PROXY_TARGET` in the shell before starting Vite to override the target.
