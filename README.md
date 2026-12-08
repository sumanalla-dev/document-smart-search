# document-smart-search
AI-powered document search with semantic retrieval, vector databases, embeddings, and LLM-based RAG using Java and Spring Boot.

## Run with Docker

Build the image from the project root:

```sh
docker build -t document-smart-search .
```

Run the application:

```sh
docker run --rm --name document-smart-search -p 8080:8080 document-smart-search
```

The Actuator health endpoint is available at <http://localhost:8080/actuator/health>.
