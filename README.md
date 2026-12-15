# Finance Manager API

API REST para gerenciamento financeiro pessoal com autenticação JWT.

## Tecnologias

- Java 25
- Spring Boot 4.2.0
- Spring Data JPA
- Spring Security
- JWT
- PostgreSQL
- Maven

## Funcionalidades

- Registro e login de usuários
- CRUD de transações financeiras
- Cálculo de saldo
- Autenticação JWT
- Isolamento de dados por usuário

## Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | /api/auth/registro | Registrar usuário |
| POST | /api/auth/login | Login e obter token |
| POST | /api/financas/transacoes | Criar transação |
| GET | /api/financas/transacoes | Listar transações |
| GET | /api/financas/saldo | Calcular saldo |
| DELETE | /api/financas/transacoes/{id} | Deletar transação |

## Como rodar

```bash
# Build
mvn clean package -DskipTests

# Run
java -jar target/finance-manager-api-0.0.1-SNAPSHOT.jar
```

## Configuração

Edite `src/main/resources/application.properties` com suas credenciais do banco:

```properties
spring.datasource.url=jdbc:postgresql://SEU_HOST:PORTA/DB
spring.datasource.username=USUARIO
spring.datasource.password=SENHA
jwt.secret=SUA_CHAVE_SECRETA
jwt.expiration=86400000
```

## Exemplo de uso

```bash
# Registro
curl -X POST http://localhost:8080/api/auth/registro \
  -H "Content-Type: application/json" \
  -d '{"nome":"João","email":"joao@email.com","senha":"123456"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"joao@email.com","senha":"123456"}'

# Criar transação (use o token do login)
curl -X POST http://localhost:8080/api/financas/transacoes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer SEU_TOKEN" \
  -d '{"descricao":"Salário","valor":5000.00,"tipo":"RECEITA"}'
```
