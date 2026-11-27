# ComodatoHub

Sistema de Gestão de Empréstimo de Equipamentos Corporativos.
Disciplina de Programação Orientada a Objetos (PROO), IFAL, professor Kenji Kamei.

**Integrantes:** Amanda Nicolly Silva Cauponi, Luan Honório Santos Aguiar e Lucas Honório Santos Aguiar.

## Etapa 2 de 6: camadas e banco de dados

O que mudou em relação à etapa 1:

- Projeto organizado com Maven e separado em camadas: `view`, `businessobject` (BO), `valueobject` (VO) e `dataaccessobject` (DAO).
- Banco de dados SQLite no lugar da lista em memória, com CRUD completo de equipamentos (cadastrar, listar, alterar e excluir).
- Conexão com o banco usando o padrão **Singleton** (`util/ConexaoBD`).
- Interface `Emprestavel`, implementada pela classe abstrata `Equipamento`.
- Camada BO com validações e exceções próprias (`NegocioException` e `PersistenciaException`).

## Como executar
Abra a pasta no IntelliJ ou no VS Code e execute a classe `Main`. Pelo terminal:

```bash
mvn -q compile exec:java
```

## Próxima etapa
Usuários com perfis, login, mais categorias de equipamento e padrão Factory.
