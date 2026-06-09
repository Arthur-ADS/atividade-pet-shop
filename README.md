# Pet Shop API

API RESTful desenvolvida com Java Spring Boot para um e-commerce de produtos para pets.

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.x
- Spring Data JPA
- PostgreSQL
- Maven
- Springdoc OpenAPI (Swagger)
- Lombok

## Pré-requisitos

- Java 21 instalado
- PostgreSQL instalado e rodando
- Maven instalado

## Configuração do banco de dados

Crie um banco de dados PostgreSQL chamado `petshop`:

```sql
CREATE DATABASE petshop;
```

## Configuração da aplicação

No arquivo `src/main/resources/application.properties`, ajuste as credenciais:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/petshop
spring.datasource.username=postgres
spring.datasource.password=sua_senha
```

## Como executar

```bash
./mvnw spring-boot:run
```

A aplicação iniciará em `http://localhost:8080`.

## Documentação dos endpoints

Acesse o Swagger UI em: http://localhost:8080/swagger-ui/index.html

## Endpoints disponíveis

| Recurso       | Base URL          |
|---------------|-------------------|
| Categorias    | /categorias       |
| Produtos      | /produtos         |
| Clientes      | /clientes         |
| Pedidos       | /pedidos          |
| Itens Pedido  | /itens-pedido     |

Cada recurso suporta as operações:
- `GET /` — listar todos
- `GET /{id}` — buscar por ID
- `POST /` — criar
- `PUT /{id}` — atualizar
- `DELETE /{id}` — deletar
