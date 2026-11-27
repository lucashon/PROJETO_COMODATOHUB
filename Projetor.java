// HERANÇA: Projetor também "é um" Equipamento.
public class Projetor extends Equipamento {

    public Projetor(String patrimonio, String descricao) {
        super(patrimonio, descricao);
    }

    // POLIMORFISMO: mesmo método, resposta diferente do Notebook.
    @Override
    public int getPrazoDias() {
        return 1;
    }
}
