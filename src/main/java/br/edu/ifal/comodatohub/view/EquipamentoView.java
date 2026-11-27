package br.edu.ifal.comodatohub.view;

import br.edu.ifal.comodatohub.businessobject.EquipamentoBO;
import br.edu.ifal.comodatohub.exception.NegocioException;
import br.edu.ifal.comodatohub.exception.PersistenciaException;
import br.edu.ifal.comodatohub.valueobject.Equipamento;

import java.util.List;
import java.util.Scanner;

/*
 * =====================================================================
 *  CAMADA VIEW (VISÃO) - A TELA DO SISTEMA
 * =====================================================================
 *  O que faz: mostra o menu, lê o que o usuário digita e exibe as
 *  mensagens.
 *
 *  O que NÃO faz: não tem regra de negócio e não tem SQL.
 *  Quando precisa de algo, ela pede para o BO.
 *
 *  Comparação: é o GARÇOM do restaurante. Anota o pedido do cliente
 *  e leva para dentro, mas não cozinha nada.
 * =====================================================================
 */
public class EquipamentoView {

    // Scanner: lê o que o usuário digita no teclado
    private final Scanner entrada = new Scanner(System.in);

    // a tela só conversa com o BO (nunca direto com o DAO ou o banco)
    private final EquipamentoBO bo = new EquipamentoBO();

    /** Mostra o menu e repete até o usuário escolher "0 - Sair". */
    public void menu() {
        while (true) {
            System.out.println();
            System.out.println("=== ComodatoHub - Equipamentos ===");
            System.out.println("1 - Listar");
            System.out.println("2 - Cadastrar");
            System.out.println("3 - Alterar descrição");
            System.out.println("4 - Excluir");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            String opcao = entrada.nextLine().trim();

            // TRY-CATCH: se algo der errado, mostramos uma mensagem
            // em vez de deixar o programa fechar com erro
            try {
                switch (opcao) {
                    case "1" -> listar();
                    case "2" -> cadastrar();
                    case "3" -> alterar();
                    case "4" -> excluir();
                    case "0" -> { return; }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (NegocioException e) {
                // erro de REGRA (ex.: campo vazio, categoria inválida)
                System.out.println("[AVISO] " + e.getMessage());
            } catch (PersistenciaException e) {
                // erro no BANCO DE DADOS
                System.out.println("[ERRO] " + e.getMessage());
            } catch (NumberFormatException e) {
                // usuário digitou letra onde era para digitar número
                System.out.println("[AVISO] Digite um número válido.");
            }
        }
    }

    /** Opção 1: pede a lista ao BO e mostra cada equipamento. */
    private void listar() throws PersistenciaException {
        List<Equipamento> lista = bo.listar();
        if (lista.isEmpty()) {
            System.out.println("Nenhum equipamento cadastrado.");
        }
        // para cada equipamento da lista, imprime o toString() dele
        lista.forEach(System.out::println);
    }

    /** Opção 2: lê os dados digitados e manda o BO cadastrar. */
    private void cadastrar() throws NegocioException, PersistenciaException {
        System.out.print("Categoria (NOTEBOOK ou PROJETOR): ");
        String categoria = entrada.nextLine();
        System.out.print("Patrimônio: ");
        String patrimonio = entrada.nextLine();
        System.out.print("Descrição: ");
        String descricao = entrada.nextLine();
        bo.cadastrar(categoria, patrimonio, descricao); // o BO valida antes de salvar
        System.out.println("Equipamento cadastrado!");
    }

    /** Opção 3: lê o ID e a nova descrição e manda o BO alterar. */
    private void alterar() throws NegocioException, PersistenciaException {
        System.out.print("ID do equipamento: ");
        int id = Integer.parseInt(entrada.nextLine().trim()); // converte texto em número
        System.out.print("Nova descrição: ");
        bo.alterarDescricao(id, entrada.nextLine());
        System.out.println("Equipamento atualizado!");
    }

    /** Opção 4: lê o ID e manda o BO excluir. */
    private void excluir() throws NegocioException, PersistenciaException {
        System.out.print("ID do equipamento: ");
        bo.excluir(Integer.parseInt(entrada.nextLine().trim()));
        System.out.println("Equipamento excluído!");
    }
}
