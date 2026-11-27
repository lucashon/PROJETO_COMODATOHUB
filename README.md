# ComodatoHub

Sistema de Gestão de Empréstimo de Equipamentos Corporativos.
Disciplina de Programação Orientada a Objetos (PROO), IFAL, professor Kenji Kamei.

**Integrantes:** Amanda Nicolly Silva Cauponi, Luan Honório Santos Aguiar e Lucas Honório Santos Aguiar.

## Etapa 1 de 6: primeira versão

Programa de terminal para cadastrar e listar equipamentos, com os dados guardados em uma lista na memória.

- `Equipamento`: classe abstrata com patrimônio e descrição.
- `Notebook` e `Projetor`: herdam de Equipamento, cada um com seu prazo (polimorfismo).
- `EquipamentoDAO`: guarda e lista os equipamentos (padrão DAO).
- `Main`: menu no terminal.

## Como executar
Dentro desta pasta:

```bash
javac *.java
java Main
```
