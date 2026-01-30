## Sistema de gerenciamento de tarefas (To-Do List)

API para gerenciar tarefas (CRUD).

## Tecnologias
- Spring Boot
- Spring MVC
- Spring Data JPA
- springdoc-openapi (OpenAPI 3)

## Boas práticas adotadas
- SOLID, DRY, KISS
- API REST
- Testes e tratamento de erros
- Documentação automática com OpenAPI/Swagger

## Como executar

- Clonar o repositório
- Construir o projeto:

`./mvnw clean package` (Linux/macOS) ou `mvnw.cmd clean package` (Windows)

- Executar a aplicação:

`java -jar target/todolist-0.0.1-SNAPSHOT.jar` ou `./mvnw spring-boot:run`

A API ficará disponível em `http://localhost:8080`.
Se estiver usando o springdoc, a UI do Swagger normalmente fica em `/swagger-ui.html` ou `/swagger-ui/index.html`.

## API Endpoints
para fazer as requisições HTTP abaixo, foi utilizada a ferramenta httpie:

- crir tarefa

http POST :8080/todos nome="Todo 1" descricao="Desc Todo 1" prioridade=1
[
    {
        "descricao":"Desc Todo 1"
        "id":8,
        "nome":"Todo 1",
        "prioridade": 1,
        "realizado":false
    }
]
