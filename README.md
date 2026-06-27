# 🌿 API Plantas

API RESTful para gerenciamento de **plantas** e seus **tratamentos de manutenção**, desenvolvida com Spring Boot 3 como projeto de treinamento. Implementa autenticação via JWT, documentação interativa com Swagger e persistência em PostgreSQL.

---

## 🛠️ Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 25 |
| Spring Boot | 3.5.15 |
| Spring Security | (incluso no Boot) |
| Spring Data JPA / Hibernate | (incluso no Boot) |
| PostgreSQL | 18 |
| Lombok | (incluso no Boot) |
| Auth0 Java JWT | 4.4.0 |
| SpringDoc OpenAPI (Swagger UI) | 2.8.5 |

---

## 📋 Pré-requisitos

Antes de rodar o projeto, você precisa ter instalado:

- **JDK 25**
- **Maven 3.9+** (ou use o wrapper `./mvnw` incluído no projeto)
- **PostgreSQL 18** rodando localmente na porta `5432`

---

## ⚙️ Configuração do Banco de Dados

### 1. Criar o banco de dados

Conecte-se ao PostgreSQL e crie o banco:

```sql
CREATE DATABASE plantas;
```

### 2. Executar o script de criação das tabelas e carga inicial

O projeto inclui o script completo em `scripts/scriptbd`. Execute-o no banco recém-criado:

```bash
psql -U postgres -d plantas -f scripts/scriptbd
```

O script cria as tabelas `tb_plantas` e `tb_tratamentos` e já insere dados de exemplo (5 plantas e 13 tratamentos com custos).

### Modelo de dados

```
tb_plantas
├── id              BIGINT (PK, auto)
├── nome_comum      VARCHAR(80)
└── nome_cientifico VARCHAR(100)

tb_tratamentos
├── id              BIGINT (PK, auto)
├── descricao       VARCHAR(150)
├── custo           NUMERIC(12,2)
└── id_planta       BIGINT (FK → tb_planta.id, CASCADE DELETE)
```

---

## 🔧 Configuração da Aplicação

As configurações estão em `src/main/resources/application.yaml`. Os principais pontos de atenção são:

```yaml
server:
  port: 7777                         # A API sobe na porta 7777

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/plantas
    username: postgres
    password: ceub123456             # ⚠️ Altere se necessário

api:
  security:
    token:
      secret: ${JWT_SECRET:chave-secreta-e-robusta-para-o-treinamento-2026}
      # Para produção, defina a variável de ambiente JWT_SECRET
```

> **Dica:** em produção, nunca use a senha/secret padrão. Defina a variável de ambiente `JWT_SECRET` com um valor seguro antes de subir a aplicação.

---

## ▶️ Como Executar

### Via Maven Wrapper (recomendado)

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

### Via Maven instalado

```bash
mvn spring-boot:run
```

### Via JAR (após build)

```bash
mvn clean package -DskipTests
java -jar target/api-plantas-0.0.1-SNAPSHOT.jar
```

A API estará disponível em: **`http://localhost:7777`**

---

## 🔐 Autenticação

A API usa **JWT (Bearer Token)**. Todas as rotas de plantas e tratamentos são protegidas — é necessário se autenticar primeiro.

### 1. Obter o token

```http
POST /auth/login
Content-Type: application/json

{
  "login": "seu_usuario",
  "senha": "sua_senha"
}
```

**Resposta:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### 2. Usar o token nas requisições

Inclua o header em todas as chamadas autenticadas:

```
Authorization: Bearer <token>
```

---

## 📡 Endpoints

### Plantas

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/plantas` | Lista todas as plantas |
| `GET` | `/plantas/{id}` | Busca uma planta por ID |
| `POST` | `/plantas` | Cadastra uma nova planta |
| `PUT` | `/plantas/{id}` | Atualiza uma planta |
| `DELETE` | `/plantas/{id}` | Remove uma planta (e seus tratamentos, em cascata) |

**Exemplo — cadastrar planta:**

```http
POST /plantas
Authorization: Bearer <token>
Content-Type: application/json

{
  "nomeComum": "Manjericão",
  "nomeCientifico": "Ocimum basilicum"
}
```

---

### Tratamentos

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/tratamentos` | Lista todos os tratamentos |
| `GET` | `/tratamentos/{id}` | Busca um tratamento por ID |
| `POST` | `/tratamentos` | Cadastra um novo tratamento |
| `PUT` | `/tratamentos/{id}` | Atualiza um tratamento |
| `DELETE` | `/tratamentos/{id}` | Remove um tratamento |

**Exemplo — cadastrar tratamento:**

```http
POST /tratamentos
Authorization: Bearer <token>
Content-Type: application/json

{
  "descricao": "Irrigação por gotejamento diário",
  "custo": 35.00,
  "idPlanta": 1
}
```

---

## 📖 Documentação Interativa (Swagger UI)

Com a aplicação rodando, acesse:

**[http://localhost:7777/swagger-ui.html](http://localhost:7777/swagger-ui.html)**

O Swagger permite visualizar todos os endpoints, seus schemas de entrada/saída e testá-los diretamente no navegador. Para endpoints protegidos, clique em **Authorize** e informe `Bearer <seu_token>`.

O JSON da especificação OpenAPI está disponível em:
`http://localhost:7777/v3/api-docs`

---

## 📁 Estrutura do Projeto

```
api-plantas/
├── scripts/
│   └── scriptbd                    # Script SQL de criação e carga inicial
├── src/
│   └── main/
│       ├── java/br/com/treinamento/
│       │   ├── config/
│       │   │   ├── OpenApiConfig.java      # Configuração do Swagger
│       │   │   └── SecurityConfig.java     # Configuração do Spring Security
│       │   ├── context/
│       │   │   └── UsuarioLogadoContext.java
│       │   ├── controller/
│       │   │   ├── AutenticacaoController.java
│       │   │   ├── PlantasController.java  # Endpoints de lista
│       │   │   ├── PlantaController.java   # Endpoints de item único
│       │   │   └── TratamentosController.java
│       │   ├── dto/                        # Objetos de transferência de dados
│       │   ├── exception/                  # Tratamento global de erros
│       │   ├── model/                      # Entidades JPA (Plantas, Tratamentos)
│       │   ├── repository/                 # Interfaces Spring Data
│       │   ├── security/                   # Filtro JWT e TokenService
│       │   └── service/                    # Regras de negócio
│       └── resources/
│           └── application.yaml
└── pom.xml
```

---

## 🚨 Observações

- O `ddl-auto` está configurado como `validate` — o Hibernate **não cria nem altera** as tabelas automaticamente. O banco deve ser criado manualmente via `scripts/scriptbd` antes de subir a aplicação.
- Os logs SQL ficam habilitados por padrão (`show-sql: true`) para facilitar o acompanhamento durante o treinamento.
- O projeto é um **esqueleto de treinamento**: as classes de model, DTO, service e controller precisam ser implementadas seguindo os exercícios do workshop.
