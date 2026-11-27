// HERANÇA: Notebook "é um" Equipamento (extends).
public class Notebook extends Equipamento {

    public Notebook(String patrimonio, String descricao) {
        super(patrimonio, descricao); // chama o construtor da classe mãe
    }

    // POLIMORFISMO: sobrescreve o prazo com a regra do notebook.
    @Override
    public int getPrazoDias() {
        return 30;
    }
}
