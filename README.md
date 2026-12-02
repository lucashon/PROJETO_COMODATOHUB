# ComodatoHub

Sistema de Gestão de Empréstimo de Equipamentos Corporativos.
Disciplina de Programação Orientada a Objetos (PROO), IFAL, professor Kenji Kamei.

**Integrantes:** Amanda Nicolly Silva Cauponi, Luan Honório Santos Aguiar e Lucas Honório Santos Aguiar.

## Etapa 5 de 6: testes unitários

O que mudou em relação à etapa 4:

- 35 testes automatizados com JUnit 5 em `src/test/java`:
  - regras de negócio de cada BO (incluindo o lançamento das exceções esperadas);
  - CRUD de cada DAO;
  - polimorfismo das subclasses.
- Os testes usam um banco SQLite em memória, então não alteram o banco real.

## Como executar
Abra a pasta no IntelliJ ou no VS Code e execute a classe `Main`. Pelo terminal:

```bash
mvn -q compile exec:java
```

Para rodar os testes:

```bash
mvn test
```

Usuários de exemplo (criados na primeira execução):

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | admin@empresa.com | admin123 |
| Gestor | gestor@empresa.com | gestor123 |
| Colaborador | colaborador@empresa.com | colab123 |

## Próxima etapa
Interface web em HTML e CSS.
