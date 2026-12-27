# eCommerceAgents

eCommerceAgents is a Spring Boot application that demonstrates how to build an AI-powered
e-commerce support system with Spring AI. It uses specialized agents for orders, products,
and returns, and exposes REST endpoints for direct chat, routing, supervisor orchestration,
and return eligibility processing.

The application uses Groq as an OpenAI-compatible chat provider. Order and product information
is stored in-memory, so no database setup is required.

## Features

- General chat with an AI model
- Order lookup by order ID
- Product lookup by product name
- Automatic classification of customer questions
- Routing to order, product, or return specialists
- Supervisor agent that can delegate one customer request to multiple specialists
- Structured return pipeline with intake, reason classification, and eligibility rules
- Reusable Spring AI tools backed by in-memory repositories

## Technology Stack

- Java 21
- Spring Boot 4.1.3
- Spring AI 2.0.3
- Maven
- Groq OpenAI-compatible API
- REST endpoints with JSON and plain-text responses

## Project Structure

```text
springai/
├── src/main/java/com/basics/springai/
│   ├── Agent/               # Order, product, return, and triage agents
│   ├── Controller/          # REST controllers for chat and agent endpoints
│   ├── Entity/              # Order, product, customer, category, and triage models
│   ├── Repository/          # In-memory order and product repositories
│   ├── Superviser/          # Supervisor agent and specialist tools
│   ├── Tools/               # Spring AI tools exposed to agents
│   └── pipeline/            # Structured return request pipeline
├── src/main/resources/
│   └── application.yaml     # Server and AI provider configuration
└── pom.xml
```

Postman collection files are included in the `postman/` directory for API testing.

## Prerequisites

- JDK 21 or newer
- Maven 3.9+ or the included Maven Wrapper
- A Groq API key

## Configuration

Set `OPENAI_API_KEY` to a valid Groq API key before starting the application.

PowerShell:

```powershell
$env:OPENAI_API_KEY="your-groq-api-key"
```

Command Prompt:

```bat
set OPENAI_API_KEY=your-groq-api-key
```

Linux/macOS:

```bash
export OPENAI_API_KEY="your-groq-api-key"
```

The application is configured in `springai/src/main/resources/application.yaml`:

```yaml
spring:
  ai:
    model:
      chat: openai
    openai:
      api-key: ${OPENAI_API_KEY}
      base-url: https://api.groq.com/openai/v1
      chat:
        model: openai/gpt-oss-120b

server:
  port: 9090
```

## Run the Application

From the repository root:

```bash
cd springai
./mvnw spring-boot:run
```

On Windows, use:

```bat
cd springai
mvnw.cmd spring-boot:run
```

The server starts at `http://localhost:9090`.

## REST API

All endpoints accept URL query parameters.

| Method | Endpoint | Parameters | Description |
|---|---|---|---|
| GET | `/api/chat` | `prompt` | Sends a prompt to the configured chat model |
| GET | `/api/checkOrder` | `prompt` | Uses the order tool to answer an order-related prompt |
| GET | `/api/query` | `param` | Sends a prompt directly to the order agent |
| GET | `/api/router/ask` | `query` | Classifies and routes a question to a specialist |
| GET | `/api/superviser/ask` | `question` | Uses the supervisor to coordinate one or more specialists |
| GET | `/api/pipeline/return` | `message` | Processes a structured return request |

### Chat Example

```bash
curl "http://localhost:9090/api/chat?prompt=What%20is%20Spring%20AI%3F"
```

### Order Example

```bash
curl "http://localhost:9090/api/checkOrder?prompt=What%20is%20the%20status%20of%20order%20101%3F"
```

### Router Example

```bash
curl "http://localhost:9090/api/router/ask?query=What%20is%20the%20delivery%20status%20of%20order%20101%3F"
```

### Supervisor Example

```bash
curl "http://localhost:9090/api/superviser/ask?question=Can%20I%20return%20order%20103%20and%20what%20is%20its%20status%3F"
```

### Return Pipeline Example

```bash
curl "http://localhost:9090/api/pipeline/return?message=I%20want%20to%20return%20order%20103%20because%20the%20headphones%20are%20damaged"
```

## How It Works

### Specialist Routing

`TriageAgent` classifies a request as `ORDER`, `RETURNS`, `PRODUCTS`, or `UNKNOWN`.
`TriageController` then delegates the request to the matching specialist agent.

### Supervisor Orchestration

`SuperviserAgent` has access to order, product, and return agents through
`SuperviserTools`. It decides which specialist tools are needed, calls them when appropriate,
and combines the responses into one customer-facing answer.

### Return Pipeline

The `/api/pipeline/return` endpoint processes a return in stages:

1. `IntakeAgent` extracts the order ID, item, and customer reason.
2. `OrderRepository` validates the order ID.
3. `ReasonAgent` classifies the reason as faulty or change of mind.
4. `ReturnRules` calculates the resolution:
   - Refund when the order was delivered within 30 days
   - Warranty replacement or repair for a faulty item within 365 days
   - Not eligible outside the applicable return or warranty window

## Sample Data

The in-memory repositories contain sample orders and products.

Example order IDs:

- `101` - Laptop
- `102` - Mobile
- `103` - Headphones
- `104` - Smart Watch
- `120` - Digital Camera

Example product names:

- `Laptop`
- `Mobile`
- `Headphones`
- `Keyboard`
- `Mouse`

Restarting the application resets repository data to the values defined in the Java source.

## Testing

Run the test suite with:

```bash
cd springai
./mvnw test
```

On Windows:

```bat
cd springai
mvnw.cmd test
```