# Zubia 🤖

Assistente pessoal baseado em IA utilizando **Spring Boot**, **Spring AI**, **Ollama** e **PostgreSQL**.

O objetivo do projeto é fornecer um assistente capaz de:

* Conversar utilizando modelos locais executados pelo Ollama.
* Manter histórico de conversas.
* Armazenar memórias de longo prazo.
* Criar e gerenciar tarefas.
* Agendar lembretes e rotinas.
* Executar ações através de Tools do Spring AI.

## Tecnologias

* Java 21+
* Spring Boot 3
* Spring AI
* Ollama
* PostgreSQL
* Spring Data JPA
* Quartz Scheduler
* Lombok
* Maven

---

## Arquitetura

```text
Usuário
    ↓
Spring Boot API
    ↓
Spring AI ChatClient
    ↓
ChatMemory
    ↓
Ollama
    ↓
Tools
    ├── TaskTools
    ├── MemoryTools
    └── Future Tools
            ↓
        PostgreSQL
            ↓
        Scheduler
```

---

## Funcionalidades

### Chat com IA Local

O assistente utiliza modelos executados localmente pelo Ollama.

Exemplo:

```text
Usuário:
Qual é a capital do Brasil?

Resposta:
A capital do Brasil é Brasília.
```

---

### Memória de Conversa

Utiliza ChatMemory do Spring AI persistida no PostgreSQL.

Exemplo:

```text
Usuário:
Meu nome é Alisson.

Usuário:
Qual é meu nome?

Assistente:
Seu nome é Alisson.
```

---

### Tarefas

Criação de tarefas através de Tools.

Exemplo:

```text
Usuário:
Me lembre de beber água amanhã às 10h.
```

O agente poderá criar uma tarefa automaticamente.

---

### Memória de Longo Prazo

Armazena informações relevantes do usuário.

Exemplo:

```text
Usuário:
Trabalho na Localiza.

Assistente:
Informação armazenada.
```

Posteriormente:

```text
Usuário:
Onde eu trabalho?

Assistente:
Você trabalha na Localiza.
```

---

## Estrutura do Projeto

```text
src/main/java

├── controller
│   └── ChatController
│
├── service
│   ├── ChatService
│   ├── TaskService
│   └── MemoryService
│
├── tools
│   ├── TaskTools
│   └── MemoryTools
│
├── entity
│   ├── Task
│   └── Memory
│
├── repository
│   ├── TaskRepository
│   └── MemoryRepository
│
├── scheduler
│   └── ReminderJob
│
└── config
    └── AiConfig
```

---

## Pré-requisitos

* Java 21+
* Maven 3.9+
* PostgreSQL
* Ollama

---

## Instalação

### 1. Clonar o projeto

```bash
git clone https://github.com/seu-usuario/zubia.git

cd zubia
```

### 2. Criar banco de dados

```sql
CREATE DATABASE assistant;
```

### 3. Configurar application.yml

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/assistant
    username: postgres
    password: postgres

  jpa:
    hibernate:
      ddl-auto: update

  ai:
    ollama:
      base-url: http://localhost:11434

      chat:
        options:
          model: qwen3:1.7b
          temperature: 0.7

    chat:
      memory:
        repository:
          jdbc:
            initialize-schema: always
```

---

### 4. Instalar modelo no Ollama

```bash
ollama pull qwen3:1.7b
```

Verificar:

```bash
ollama list
```

---

### 5. Executar aplicação

```bash
mvn spring-boot:run
```

Ou:

```bash
mvn clean package

java -jar target/zubia-0.0.1-SNAPSHOT.jar
```

---

## Endpoint

### Chat

**POST** `/chat`

```
curl --location 'localhost:8080/chat' \
--header 'Content-Type: application/json' \
--data '{
  "conversationId": "6f7af027-0448-42e8-aa30-6ea85c147eb8",
  "message": "Olá, quem é você?"
}'
```

Request:

```json
{
  "conversationId": "alisson",
  "message": "Olá, quem é você?"
}
```

Response:

```json
{
  "response": "Olá! Sou o Zubia, seu assistente pessoal."
}
```

---

## Roadmap

### Concluído

* [x] Integração Spring AI
* [x] Integração Ollama
* [x] Persistência PostgreSQL
* [x] ChatMemory persistida
* [x] Tools básicas

### Em Desenvolvimento

* [ ] Scheduler persistente
* [ ] Memória semântica
* [ ] Extração automática de fatos
* [ ] Agente autônomo
* [ ] Integração Telegram
* [ ] Integração WhatsApp
* [ ] Dashboard Web

---

## Objetivo

O Zubia busca ser um assistente pessoal local, privado e extensível, capaz de executar ações reais e manter contexto ao longo do tempo, utilizando modelos de IA executados localmente sem dependência de serviços externos.
