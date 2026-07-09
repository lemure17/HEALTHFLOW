# HealthFlow

Sistema de gestão de clínica desenvolvido com Spring Boot, Thymeleaf e JDBC puro (sem JPA/Hibernate), como projeto acadêmico.

## Sobre o projeto

O HealthFlow atende dois perfis de usuário:

- **Atendente:** CRUD de pacientes, médicos, medicamentos e consultas
- **Médico:** gerenciamento de consultas, prontuários médicos e receituários

## Stack técnica

- **Backend:** Spring Boot
- **Views:** Thymeleaf (server-side rendering)
- **Acesso a dados:** JDBC puro com `JdbcTemplate` (sem JPA/Hibernate)
- **Banco de dados:** MySQL

## Estrutura do banco de dados

7 tabelas principais:

- `paciente`
- `medico`
- `medicamento`
- `consulta`
- `prontuario`
- `receituario`
- `itemreceituario`

**Convenções de nomenclatura:**
- Chave primária: `codigo`
- Chave estrangeira: `<nome_da_tabela>_id`

## Arquitetura da aplicação

- 7 classes **Repository** (JdbcTemplate + RowMapper)
- 7 classes **Service** (camada fina, delegando para os repositories)
- 7 classes **Controller** (login baseado em sessão via CRM, sem Spring Security)
- Views Thymeleaf: `lista.html` e `form.html` para cada entidade

## Como rodar o projeto

1. Criar o banco de dados MySQL e selecioná-lo antes de rodar o schema
2. Executar o script `healthflow_schema.sql` (contém `DROP TABLE IF EXISTS` em ordem reversa de dependência, para recriação limpa)
3. Configurar a connection string com `allowPublicKeyRetrieval=true`
4. Rodar a aplicação Spring Boot
5. Acessar em `localhost:8080`

## Dependências principais (pom.xml)

- `spring-boot-starter-web`
- `spring-boot-starter-thymeleaf`
- JDBC API
- MySQL Driver
- `spring-boot-starter-test`

## Documentação adicional

- `healthflow_uml.pdf`: diagrama UML com entidades, relacionamentos e cardinalidades

## Status

Backend completo e funcional. Próximas evoluções: autenticação/autorização mais robusta e novas entidades conforme o projeto avançar.
