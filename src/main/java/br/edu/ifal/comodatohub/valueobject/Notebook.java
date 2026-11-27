package br.edu.ifal.comodatohub.valueobject;

/*
 * =====================================================================
 *  CLASSE CONCRETA Notebook - HERANÇA
 * =====================================================================
 *  "extends Equipamento" = HERANÇA. O Notebook É UM Equipamento:
 *  ganha automaticamente id, patrimônio, descrição, status e os
 *  métodos emprestar/devolver, sem precisar escrever de novo.
 *
 *  POLIMORFISMO: ele SOBRESCREVE (@Override) os métodos abstratos
 *  com as regras dele. O notebook pode ficar 30 dias emprestado.
 * =====================================================================
 */
public class Notebook extends Equipamento {

    public Notebook(String patrimonio, String descricao) {
        super(patrimonio, descricao); // "super" chama o construtor da classe mãe
    }

    @Override
    public int getPrazoMaximoDias() {
        return 30; // regra do notebook
    }

    @Override
    public String getCategoria() {
        return "NOTEBOOK";
    }
}
