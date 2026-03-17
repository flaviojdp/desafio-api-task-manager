# API Task Manager

Sistema simplificado de gerenciamento de tarefas desenvolvido como desafio técnico.

## Instruções para Rodar o Projeto

### Pré-requisitos
- Java 17
- Maven

### Passos
1. Clone o repositório.
2. Navegue até a pasta raiz do projeto.
3. Execute o comando para compilar e rodar a aplicação:
   ```bash
   mvn spring-boot:run
   ```
4. A aplicação estará disponível em `http://localhost:9999`.

### Acesso à Documentação da API
- **Swagger UI**: [http://localhost:9999/swagger-ui.html](http://localhost:9999/swagger-ui.html)
- **OpenAPI JSON**: [http://localhost:9999/v3/api-docs](http://localhost:9999/v3/api-docs)

### Banco de Dados
- O projeto utiliza banco de dados em memória **H2**.
- Console do H2: [http://localhost:9999/h2-console](http://localhost:9999/h2-console)
  - JDBC URL: `jdbc:h2:mem:testdb`
  - User Name: `sa`
  - Password: (vazio)

## Decisões Técnicas e Trade-offs

- **Arquitetura Limpa (Clean Architecture)**: O projeto foi estruturado seguindo princípios de Clean Architecture, separando as camadas de Domínio, Aplicação, Interface e Infraestrutura. Isso facilita a manutenção e testes, mas adiciona complexidade inicial com mais classes e conversões (Mappers).
- **H2 Database**: Escolhido pela simplicidade de configuração e execução sem necessidade de instalação externa, ideal para testes e desenvolvimento rápido. O trade-off é a perda de dados ao reiniciar a aplicação.
- **Spring Boot 3 & Java 17**: Utilização das versões mais recentes para aproveitar recursos modernos e melhor performance.
- **Liquibase**: Utilizado para gerenciamento de migrações de banco de dados, garantindo consistência do esquema.
- **Uso de IA (Gemini Code Assist)**: Para acelerar o desenvolvimento, criei uma base sólida (`UserController` e `CreateUserUseCase`) e utilizei a IA para replicar padrões para outras entidades (`Project`, `Task`), gerar testes unitários e configurar o Swagger. Isso permitiu focar nas regras de negócio e garantir consistência no código em menos tempo.

## O que eu faria diferente com mais tempo

- **Autenticação e Segurança**: Implementaria autenticação via **JWT (JSON Web Token)** e controle de acesso baseado em roles com Spring Security para proteger os endpoints.
- **Frontend**: Desenvolveria uma interface de usuário utilizando **Angular** para consumir a API.
- **Testes de Integração**: Adicionaria testes de integração para validar o fluxo completo da API e a interação com o banco de dados.
- **Observabilidade**: Implementaria logs estruturados e métricas com Actuator e Prometheus/Grafana.