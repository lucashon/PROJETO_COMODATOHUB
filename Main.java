import java.util.Scanner;

// Tela do sistema: um menu simples no terminal.
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        EquipamentoDAO dao = new EquipamentoDAO();

        while (true) {
            System.out.println("\n=== ComodatoHub ===");
            System.out.println("1 - Cadastrar equipamento");
            System.out.println("2 - Listar equipamentos");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            String opcao = teclado.nextLine();

            if (opcao.equals("1")) {
                System.out.print("Tipo (1 = Notebook, 2 = Projetor): ");
                String tipo = teclado.nextLine();
                System.out.print("Patrimônio: ");
                String patrimonio = teclado.nextLine();
                System.out.print("Descrição: ");
                String descricao = teclado.nextLine();

                // Variável do tipo Equipamento; o objeto é Notebook ou Projetor.
                Equipamento e;
                if (tipo.equals("1")) {
                    e = new Notebook(patrimonio, descricao);
                } else {
                    e = new Projetor(patrimonio, descricao);
                }
                dao.salvar(e);
                System.out.println("Cadastrado!");

            } else if (opcao.equals("2")) {
                for (Equipamento e : dao.listar()) {
                    System.out.println(e);
                }

            } else if (opcao.equals("0")) {
                System.out.println("Até logo!");
                break;
            }
        }
    }
}
