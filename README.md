# 🛡️ Sistema de Cotação de Seguros - Backend API

API REST desenvolvida em Java com Spring Boot para gerenciamento de clientes, veículos e regras de cotação de seguros. O projeto aplica padrões modernos de arquitetura corporativa, como separação de camadas, uso de DTOs (Records), validações de dados e consultas avançadas otimizadas no banco de dados.

---

## 🚀 Tecnologias Utilizadas

* Java 17+
* Spring Boot (Web, Data JPA)
* PostgreSQL (Banco de dados relacional)
* Hibernate / JPA (Mapeamento Objeto-Relacional)
* Bean Validation (Validação de dados de entrada)
* Springdoc OpenAPI (Swagger) (Documentação interativa da API)

---

## ⚙️ Principais Funcionalidades

* Gestão de Clientes e Veículos: Cadastro, listagem, atualização e remoção com relacionamentos relacionais (@ManyToOne).
* Padrão DTO (Data Transfer Object): Utilização de Records para isolar as entidades do banco de dados e blindar a exposição de dados sensíveis.
* Busca Textual Avançada: Consulta customizada utilizando SQL nativo com a extensão unaccent do PostgreSQL, permitindo buscas por nome que ignoram maiúsculas, minúsculas e acentuação.
* Tratamento de Exceções e Validações: Garantia de integridade de dados na entrada com mensagens amigáveis.

---

## 🛠️ Como Executar o Projeto

### Pré-requisitos
Certifique-se de ter instalado em sua máquina:
* Java Development Kit (JDK) 17 ou superior
* PostgreSQL
* Maven

### 1. Configurar o Banco de Dados
Abra o seu gerenciador do PostgreSQL (como o DBeaver ou pgAdmin), crie o banco de dados e habilite a extensão de acentuação:
CREATE DATABASE cotacao_seguros;

-- Conecte-se ao banco criado e execute:
CREATE EXTENSION IF NOT EXISTS unaccent;

### 2. Configurar as Credenciais
Abra o arquivo src/main/resources/application.properties e ajuste o usuário e a senha do seu PostgreSQL:
spring.datasource.url=jdbc:postgresql://localhost:5432/cotacao_seguros
spring.datasource.username=postgres
spring.datasource.password=sua_senha_aqui

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

### 3. Rodar a Aplicação
Clone o repositório, abra na sua IDE (como o VS Code ou IntelliJ) e execute a classe principal CotacaoApplication.java, ou rode via terminal:
mvn spring-boot:run

---

## 📚 Documentação da API (Swagger)

Com a aplicação rodando, você pode testar todas as rotas diretamente pelo navegador através do Swagger UI:
👉 http://localhost:8080/swagger-ui/index.html

---

## 👨‍💻 Autor

Desenvolvido por André Ricardo Almirante.
