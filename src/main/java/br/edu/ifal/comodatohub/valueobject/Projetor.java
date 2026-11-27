package br.edu.ifal.comodatohub.valueobject;

/*
 * =====================================================================
 *  CLASSE CONCRETA Projetor - HERANÇA
 * =====================================================================
 *  Também É UM Equipamento (extends). A diferença para o Notebook
 *  está só no prazo: o projetor é usado em reuniões, então fica
 *  apenas 1 dia emprestado.
 *
 *  POLIMORFISMO: o mesmo método getPrazoMaximoDias() dá 30 no
 *  Notebook e 1 no Projetor. Quem chama não precisa saber qual é.
 * =====================================================================
 */
public class Projetor extends Equipamento {

    public Projetor(String patrimonio, String descricao) {
        super(patrimonio, descricao);
    }

    @Override
    public int getPrazoMaximoDias() {
        return 1; // regra do projetor
    }

    @Override
    public String getCategoria() {
        return "PROJETOR";
    }
}
