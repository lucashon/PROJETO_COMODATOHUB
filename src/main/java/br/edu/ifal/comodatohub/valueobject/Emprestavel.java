package br.edu.ifal.comodatohub.valueobject;

/** Contrato de tudo o que pode ser emprestado pela empresa. */
public interface Emprestavel {
    void emprestar();
    void devolver();
    boolean estaDisponivel();
}
