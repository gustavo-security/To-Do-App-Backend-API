# 📝 To-Do API — Backend

API REST desenvolvida em **Java com Spring Boot** para gerenciamento de tarefas (To-Do).  
O projeto foi criado com foco em prática de **backend**, arquitetura REST e operações CRUD, de forma **independente de frontend**.

Esta API pode ser consumida por qualquer aplicação cliente (web, mobile, etc.).

---

## 🚀 Funcionalidades

- Criar tarefas
- Listar todas as tarefas
- Atualizar tarefas
- Remover tarefas
- Persistência de dados no backend
- API REST seguindo boas práticas

---

## 🛠️ Tecnologias Utilizadas

- **Java** — Linguagem principal
- **Spring Boot** — Framework backend
- **Spring Web** — Criação de endpoints REST
- **Maven** — Gerenciamento de dependências
- **Banco de dados** — Persistência local (JSON)

---

## 📂 Estrutura do Projeto

```text
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── todo/
│   │           ├── controller/
│   │           ├── service/
│   │           ├── repository/
│   │           └── model/
│   └── resources/
│       └── application.properties
└── test/
```
## 📌 Endpoints Principais

🔹 Criar tarefa
```http
POST /tasks
```
🔹 Listar tarefas
```http
GET /tasks
```
🔹 Atualizar tarefa
```http
PUT /tasks/{id}
```
🔹 Remover tarefa
```http
DELETE /tasks/{id}
```

## ▶️ Como Executar o Projeto

1.	Clone o repositório:
  ```bash
  git clone https://github.com/gustavo-security/To-Do-App-Backend-API.git
```
2.	Acesse a pasta do projeto:
  ```bash
 cd To-Do-App-Backend-API
```

3.	Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
 ou, no Windows:
```bash
mvn spring-boot:run
```
4.	A API ficará disponível em:
```bash
http://localhost:8080
```

## 🧪 Testando a API

A API pode ser testada utilizando ferramentas como:
	-	Postman
	-	Insomnia
	-	curl

Exemplo de requisição:
```bash
GET http://localhost:8080/tasks
```

## 🧠 Conceitos Praticados

- Arquitetura REST
- CRUD (Create, Read, Update, Delete)
- Separação de responsabilidades
- Camadas Controller / Service / Repository
- Manipulação de requisições HTTP
- Organização de projeto backend

---

## 📌 Status do Projeto

- ✔ Funcional<br>
- 🚧 Em evolução

**Possíveis melhorias futuras:**

- Integração com frontend
- Validação de dados
- Persistência com banco relacional (MySQL/PostgreSQL)
- Autenticação e autorização (JWT)
- Documentação com Swagger

---

## 👤 Autor

**Gustavo Sales**<br>
Estudante de Ciência da Computação


