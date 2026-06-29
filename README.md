# CrudManager - Sistema de Gerenciamento de Chamados

Aplicação web full-stack para gerenciamento de chamados de suporte, desenvolvida com Spring Boot e Thymeleaf.

## Funcionalidades

- **CRUD de Usuários** — Cadastro de usuários com nome, e-mail, senha (BCrypt), gênero e endereço
- **CRUD de Técnicos** — Cadastro de técnicos com nome, e-mail e especialidade
- **CRUD de Chamados** — Abertura e gerenciamento de chamados vinculados a usuários e técnicos, com status e urgência
- **Autenticação** — Login com Spring Security, senhas criptografadas com BCrypt
- **Busca e Paginação** — Pesquisa textual e paginação (5 itens/página) em todas as listagens
- **Proteção de Exclusão** — Bloqueia exclusão de usuários/técnicos com chamados abertos (não resolvidos)
- **Interface Responsiva** — Bootstrap 4.5, Font Awesome, jQuery UI
- **Seed de Dados** — Dados iniciais carregados automaticamente na primeira execução

## Tecnologias

| Camada | Tecnologia |
|--------|-------------|
| Backend | Java 17, Spring Boot 3.5, Spring MVC, Spring Data JPA, Spring Security 6 |
| Frontend | Thymeleaf, HTML5, Bootstrap 4.5, jQuery, Font Awesome |
| Banco | H2 (em-memória) |
| Build | Maven 3.9 + Maven Wrapper |

## Pré-requisitos

- Java 17+
- Maven 3.9+ (ou use o wrapper `mvnw`)

## Como executar

```bash
# Com o Maven Wrapper (Windows)
mvnw.cmd spring-boot:run

# Com o Maven instalado
mvn spring-boot:run
```

Acesse: [http://localhost:8080](http://localhost:8080)

## Credenciais de teste

| E-mail | Senha |
|--------|-------|
| emerson@mail.com | 123 |
| lu@mail.com | 123 |
| ana@mail.com | 123 |

## Console H2

Acesse `http://localhost:8080/h2-console` com `jdbc:h2:mem:testdb`.

## Estrutura do projeto

```
src/
├── main/java/.../crudmanager/spring/
│   ├── controllers/     # Controladores MVC
│   ├── model/
│   │   ├── entities/    # Entidades JPA (User, Technician, Ticket, Address)
│   │   ├── repositories/# Repositórios Spring Data JPA
│   │   └── utils/       # Inicializadores de banco de dados
│   └── security/        # Configuração de segurança e UserDetailsService
├── main/resources/
│   ├── templates/       # Templates Thymeleaf
│   └── application.properties
└── test/               # Testes unitários
```

## Licença

Projeto acadêmico — IFSULDEMINAS.
