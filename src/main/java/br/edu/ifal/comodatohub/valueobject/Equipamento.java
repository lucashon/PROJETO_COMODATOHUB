package br.edu.ifal.comodatohub.valueobject;

/*
 * =====================================================================
 *  CAMADA VO (VALUE OBJECT) - CLASSE ABSTRATA Equipamento
 * =====================================================================
 *  O que é: a "classe mãe" de todos os equipamentos. Guarda o que
 *  todo equipamento tem em comum: id, patrimônio, descrição e status.
 *
 *  ABSTRATA: não dá para fazer "new Equipamento()", porque na empresa
 *  não existe um "equipamento genérico". Só existem Notebook, Projetor...
 *
 *  INTERFACE: ela "assina o contrato" Emprestavel (implements).
 *
 *  ENCAPSULAMENTO: os atributos são PRIVATE. Ninguém mexe neles
 *  direto; só pelos métodos get (ler) e set (alterar).
 *
 *  Comparação: é o PRATO do restaurante, o dado que passa entre
 *  o garçom (View), o gerente (BO) e o estoquista (DAO).
 * =====================================================================
 */
public abstract class Equipamento implements Emprestavel {

    // ----- atributos (todos privados = encapsulamento) -----
    private int id;
    private String patrimonio;
    private String descricao;
    private StatusEquipamento status = StatusEquipamento.DISPONIVEL; // todo equipamento começa disponível

    // CONSTRUTOR: obriga a informar patrimônio e descrição ao criar o objeto.
    // É "protected" porque só as classes filhas (Notebook, Projetor) usam.
    protected Equipamento(String patrimonio, String descricao) {
        this.patrimonio = patrimonio;
        this.descricao = descricao;
    }

    // ----- métodos ABSTRATOS: cada filha é OBRIGADA a escrever o seu -----

    /** Prazo de devolução em dias. Cada tipo de equipamento tem o seu. */
    public abstract int getPrazoMaximoDias();

    /** Nome da categoria (NOTEBOOK, PROJETOR...). */
    public abstract String getCategoria();

    // ----- métodos do contrato Emprestavel -----

    @Override
    public void emprestar() {
        status = StatusEquipamento.EMPRESTADO;
    }

    @Override
    public void devolver() {
        status = StatusEquipamento.DISPONIVEL;
    }

    @Override
    public boolean estaDisponivel() {
        return status == StatusEquipamento.DISPONIVEL;
    }

    // ----- getters e setters -----
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getPatrimonio() { return patrimonio; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public StatusEquipamento getStatus() { return status; }
    public void setStatus(StatusEquipamento status) { this.status = status; }

    /** Texto mostrado quando o equipamento é impresso na tela. */
    @Override
    public String toString() {
        return id + " - [" + getCategoria() + "] " + descricao + " (patrimônio " + patrimonio + ") - "
                + status + " - prazo: " + getPrazoMaximoDias() + " dia(s)";
    }
}
