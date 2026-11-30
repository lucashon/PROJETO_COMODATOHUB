package br.edu.ifal.comodatohub.view;

import br.edu.ifal.comodatohub.businessobject.UsuarioBO;
import br.edu.ifal.comodatohub.exception.NegocioException;
import br.edu.ifal.comodatohub.exception.PersistenciaException;
import br.edu.ifal.comodatohub.valueobject.Usuario;

/** Tela de login e menu principal. O menu muda conforme o perfil (polimorfismo). */
public class MenuPrincipalView {

    private final UsuarioBO usuarioBO = new UsuarioBO();

    public void iniciar() {
        System.out.println("==========================================");
        System.out.println("  ComodatoHub - Empréstimo de Equipamentos");
        System.out.println("==========================================");
        while (true) {
            Console.titulo("LOGIN (deixe o e-mail em branco para sair)");
            String email = Console.lerTexto("E-mail");
            if (email.isEmpty()) {
                System.out.println("Até logo!");
                return;
            }
            String senha = Console.lerTexto("Senha");
            try {
                Usuario logado = usuarioBO.autenticar(email, senha);
                menu(logado);
            } catch (NegocioException e) {
                System.out.println("[AVISO] " + e.getMessage());
            } catch (PersistenciaException e) {
                System.out.println("[ERRO] Falha no banco de dados: " + e.getMessage());
            }
        }
    }

    private void menu(Usuario logado) {
        EquipamentoView equipamentoView = new EquipamentoView(logado);
        UsuarioView usuarioView = new UsuarioView(logado);
        boolean admin = logado.podeGerenciarEquipamentos();

        while (true) {
            Console.titulo("MENU - " + logado.getNome() + " (" + logado.getPerfil() + ")");
            System.out.println("1 - Equipamentos disponíveis");
            if (admin) {
                System.out.println("2 - Gerenciar equipamentos");
                System.out.println("3 - Gerenciar usuários e setores");
            }
            System.out.println("0 - Sair (logout)");

            int op = Console.lerInt("Opção");
            switch (op) {
                case 1 -> equipamentoView.listarDisponiveis();
                case 2 -> equipamentoView.menu();
                case 3 -> usuarioView.menu();
                case 0 -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
