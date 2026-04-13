# AI Capability Operating System (AI OS)

A simple, minimal AI OS that orchestrates AI tools.

## Architecture

- **Orchestrator**: Java Spring Boot application (port 8080)
- **Tool Service**: Python FastAPI application (port 8001)

## Tools Available

1. **web_scraper**: Scrapes web content using Playwright
2. **writing_ai**: Generates text on a given topic
3. **code_ai**: Generates code skeletons

## Running with Docker

```bash
docker-compose up --build
```

## API Usage

Send a POST request to `/chat` endpoint:

```bash
curl -X POST http://localhost:8080/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Write an article about AI"}'
```
