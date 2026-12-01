# LogiTrack — Arquitetura de Microsserviços para Rastreamento de Entregas

Projeto estruturado em 5 microsserviços independentes com Spring Boot (Java 21), JWT/RBAC, MySQL, Apache Kafka, DynamoDB/SQS via LocalStack, Swagger/OpenAPI, testes unitários com JUnit 5 + Mockito e orquestração completa via Docker Compose.

## Microsserviços e Portas

| Serviço | Porta | Responsabilidade | Banco / Infra |
| :--- | :--- | :--- | :--- |
| `auth-service` | `8081` | Autenticação e emissão/validação de JWT | MySQL (`logitrack_auth`) |
| `user-service` | `8082` | Gestão de usuários e roles (`ADMIN`, `CLIENTE`, `ENTREGADOR`) | MySQL (`logitrack_users`) |
| `order-service` | `8083` | Criação, consulta, avanço de status (`CRIADO` -> `COLETADO` -> `EM_ROTA` -> `ENTREGUE`) e cancelamento | MySQL (`logitrack_orders`) + Kafka Producer |
| `delivery-service` | `8084` | Atribuição e gestão de entregas a partir do evento `order-created` | MySQL (`logitrack_deliveries`) + Kafka Consumer + LocalStack SQS |
| `tracking-service` | `8085` | Histórico de eventos de rastreamento por pedido | DynamoDB via LocalStack |

## Tópicos e Eventos Kafka

- **`order-created`**: publicado pelo `order-service` quando um pedido é criado; consumido pelo `delivery-service` para atribuir um entregador e pelo `tracking-service` para registrar o evento inicial.

## Como subir o ambiente completo

```bash
docker compose up -d --build
```

Swagger UI de cada serviço (após subir):
- `http://localhost:8081/swagger-ui.html` (`auth-service`)
- `http://localhost:8082/swagger-ui.html` (`user-service`)
- `http://localhost:8083/swagger-ui.html` (`order-service`)
- `http://localhost:8084/swagger-ui.html` (`delivery-service`)
- `http://localhost:8085/swagger-ui.html` (`tracking-service`)
