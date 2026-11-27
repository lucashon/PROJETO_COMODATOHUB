// Classe ABSTRATA: é o "molde" geral de todo equipamento.
// Não dá para criar um "Equipamento" direto, só um Notebook ou um Projetor.
public abstract class Equipamento {

    // Atributos PRIVADOS (encapsulamento): só a própria classe mexe neles.
    private String patrimonio;
    private String descricao;

    // CONSTRUTOR: obriga a informar os dados ao criar o objeto.
    public Equipamento(String patrimonio, String descricao) {
        this.patrimonio = patrimonio;
        this.descricao = descricao;
    }

    // Método ABSTRATO: cada tipo de equipamento diz o seu prazo.
    public abstract int getPrazoDias();

    public String getPatrimonio() {
        return patrimonio;
    }

    public String getDescricao() {
        return descricao;
    }

    // Texto mostrado quando o equipamento aparece na lista.
    @Override
    public String toString() {
        return patrimonio + " - " + descricao + " (prazo: " + getPrazoDias() + " dia(s))";
    }
}
