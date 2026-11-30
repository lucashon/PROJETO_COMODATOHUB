# ComodatoHub

Sistema de Gestão de Empréstimo de Equipamentos Corporativos.
Disciplina de Programação Orientada a Objetos (PROO), IFAL, professor Kenji Kamei.

**Integrantes:** Amanda Nicolly Silva Cauponi, Luan Honório Santos Aguiar e Lucas Honório Santos Aguiar.

## Etapa 3 de 6: usuários, login e padrão Factory

O que mudou em relação à etapa 2:

- Usuários com perfis: classe abstrata `Usuario` e as subclasses `Colaborador`, `Gestor` e `Administrador`.
- Login por e-mail e senha, com menu diferente para cada perfil.
- Setores (`Setor` agrega usuários) com CRUD completo.
- Novas categorias de equipamento: `Celular` e `KitFerramentas`.
- Padrão **Factory**: `EquipamentoFactory` e `UsuarioFactory` decidem qual subclasse criar.
- Interface `GenericDAO<T>` com o contrato de CRUD seguido por todos os DAOs.
- Classe abstrata `BaseBO` e novas exceções (acesso negado, dados inválidos, registro não encontrado).
- Controle de manutenção e baixa de equipamentos.

## Como executar
Abra a pasta no IntelliJ ou no VS Code e execute a classe `Main`. Pelo terminal:

```bash
mvn -q compile exec:java
```

> Se você já executou a etapa 2 nesta pasta, apague o arquivo `comodatohub.db` antes: a tabela de equipamentos ganhou colunas novas (marca e data de aquisição) e o banco antigo não tem essas colunas.

Usuários de exemplo (criados na primeira execução):

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | admin@empresa.com | admin123 |
| Gestor | gestor@empresa.com | gestor123 |
| Colaborador | colaborador@empresa.com | colab123 |

## Próxima etapa
Empréstimos e devoluções com as regras de negócio.
