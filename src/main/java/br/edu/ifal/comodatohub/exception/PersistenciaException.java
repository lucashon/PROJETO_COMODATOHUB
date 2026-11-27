package br.edu.ifal.comodatohub.exception;

/*
 * =====================================================================
 *  EXCEÇÃO PERSONALIZADA - PersistenciaException
 * =====================================================================
 *  Lançada pelo DAO quando dá erro no BANCO DE DADOS.
 *  Ela "embrulha" o erro técnico do Java (SQLException) em uma
 *  mensagem mais clara, sem perder o erro original (a "causa").
 * =====================================================================
 */
public class PersistenciaException extends Exception {

    private static final long serialVersionUID = 1L;

    public PersistenciaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
