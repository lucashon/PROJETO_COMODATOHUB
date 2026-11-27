package br.edu.ifal.comodatohub.exception;

/*
 * =====================================================================
 *  EXCEÇÃO PERSONALIZADA - NegocioException
 * =====================================================================
 *  Lançada pelo BO quando uma REGRA é desrespeitada.
 *  Exemplos: descrição vazia, categoria inválida, ID que não existe.
 *
 *  É uma exceção NOSSA (herda de Exception), com uma mensagem clara
 *  que a tela mostra ao usuário.
 * =====================================================================
 */
public class NegocioException extends Exception {

    private static final long serialVersionUID = 1L;

    public NegocioException(String mensagem) {
        super(mensagem);
    }
}
