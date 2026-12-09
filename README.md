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

## Deploy to Docker Desktop Kubernetes

Enable Kubernetes in Docker Desktop under **Settings > Kubernetes**. Then build the image and apply the manifests:

```sh
docker build -t document-smart-search:latest .
kubectl apply -f k8s/
kubectl get pods,services
```

The Deployment uses the local image (`imagePullPolicy: Never`), so build it before applying the manifests. To access the app from your computer:

```sh
kubectl port-forward service/document-smart-search 8080:8080
```

The health endpoint is then available at <http://localhost:8080/actuator/health>. For a remote Kubernetes cluster, publish the image to a registry and update the Deployment image and pull policy.
