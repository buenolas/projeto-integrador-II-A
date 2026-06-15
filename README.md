# Agenda Telefonica em Java

Projeto Integrador II-A: aplicacao de console em Java para gerenciar contatos telefonicos com CRUD completo e persistencia em MySQL.

## Requisitos

- Java 8 ou superior
- Maven 3.8 ou superior
- MySQL Server

## Configuracao do banco

1. Abra o MySQL.
2. Execute o script `database.sql`.
3. Confirme que o banco `agenda_telefonica` e a tabela `contatos` foram criados.

Por padrao, a aplicacao usa:

- URL: `jdbc:mysql://localhost:3306/agenda_telefonica`
- Usuario: `root`
- Senha: vazia

Tambem e possivel configurar por variaveis de ambiente:

- `AGENDA_DB_URL`
- `AGENDA_DB_USER`
- `AGENDA_DB_PASSWORD`

## Como executar

```bash
mvn compile exec:java
```

## Como executar com Docker

Suba o MySQL:

```bash
docker compose up -d mysql
```

Execute a aplicacao Java em modo interativo:

```bash
docker compose run --rm app
```

Para encerrar e apagar os dados do banco Docker:

```bash
docker compose down -v
```

## Funcionalidades

- Adicionar contato
- Remover contato por nome
- Buscar contato por nome
- Atualizar contato
- Listar todos os contatos
- Sair do programa

## Estrutura principal

- `Contato`: representa os dados de um contato.
- `ConexaoBanco`: centraliza a conexao com o MySQL.
- `AgendaTelefonica`: implementa as operacoes CRUD usando JDBC.
- `AgendaTeste`: classe com metodo `main` e menu de interacao com o usuario.
