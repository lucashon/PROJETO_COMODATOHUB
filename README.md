# ComodatoHub

Sistema de Gestão de Empréstimo de Equipamentos Corporativos.
Disciplina de Programação Orientada a Objetos (PROO), IFAL, professor Kenji Kamei.

**Integrantes:** Amanda Nicolly Silva Cauponi, Luan Honório Santos Aguiar e Lucas Honório Santos Aguiar.

## Etapa 4 de 6: empréstimos e regras de negócio

O que mudou em relação à etapa 3:

- Classe `Emprestimo` (associada a Usuario e Equipamento) e `Ocorrencia` (composição: só existe dentro do empréstimo).
- Fluxo completo: solicitar, cancelar, confirmar retirada, renovar e devolver.
- `EmprestimoBO` com as regras RN01 a RN08 (limite por perfil, bloqueio por atraso, renovação única, avaria vai para manutenção etc.).
- Exceções específicas para cada regra (`EquipamentoIndisponivelException`, `LimiteEmprestimosExcedidoException`, `UsuarioComPendenciaException`, `RenovacaoNaoPermitidaException`).
- Relatórios: empréstimos atrasados, histórico do equipamento e ranking por categoria (uso de `Map`).

## Como executar
Abra a pasta no IntelliJ ou no VS Code e execute a classe `Main`. Pelo terminal:

```bash
mvn -q compile exec:java
```

Usuários de exemplo (criados na primeira execução):

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | admin@empresa.com | admin123 |
| Gestor | gestor@empresa.com | gestor123 |
| Colaborador | colaborador@empresa.com | colab123 |

## Próxima etapa
Testes unitários com JUnit.
