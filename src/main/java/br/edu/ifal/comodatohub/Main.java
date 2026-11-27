package br.edu.ifal.comodatohub;

import br.edu.ifal.comodatohub.view.EquipamentoView;

/*
 * =====================================================================
 *  CLASSE Main - PONTO DE PARTIDA DO SISTEMA
 * =====================================================================
 *  É a classe que executamos para abrir o programa.
 *  Ela só cria a tela (View) e mostra o menu. Todo o resto acontece
 *  a partir das escolhas que o usuário faz no menu.
 *
 *  Caminho de qualquer operação no sistema:
 *
 *      View  -->  BO  -->  DAO  -->  Banco de dados
 *     (tela)   (regras)  (SQL)      (arquivo .db)
 * =====================================================================
 */
public class Main {

    public static void main(String[] args) {
        // cria a tela de equipamentos e abre o menu
        new EquipamentoView().menu();
        System.out.println("Até logo!");
    }
}
