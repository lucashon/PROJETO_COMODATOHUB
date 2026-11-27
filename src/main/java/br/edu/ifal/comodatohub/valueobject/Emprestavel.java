package br.edu.ifal.comodatohub.valueobject;

/*
 * =====================================================================
 *  INTERFACE Emprestavel - UM "CONTRATO"
 * =====================================================================
 *  Uma interface diz O QUE uma classe precisa saber fazer, mas não
 *  diz COMO. Aqui ela diz: tudo que pode ser emprestado precisa
 *  saber se emprestar, se devolver e dizer se está disponível.
 *
 *  Quem assina este contrato: a classe Equipamento
 *  ("Equipamento implements Emprestavel").
 * =====================================================================
 */
public interface Emprestavel {
    void emprestar();
    void devolver();
    boolean estaDisponivel();
}
