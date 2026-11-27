package br.edu.ifal.comodatohub.util;

import br.edu.ifal.comodatohub.exception.PersistenciaException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/*
 * =====================================================================
 *  CONEXÃO COM O BANCO - PADRÃO DE PROJETO SINGLETON
 * =====================================================================
 *  O que faz: abre a conexão com o banco de dados SQLite e cria a
 *  tabela "equipamento" se ela ainda não existir.
 *
 *  O banco é só um arquivo (comodatohub.db) criado na pasta do
 *  projeto. Não precisa instalar nenhum programa de banco.
 *
 *  SINGLETON = "uma única instância". O sistema inteiro usa
 *  SEMPRE a mesma conexão, em vez de abrir uma nova a cada operação.
 *  Como funciona:
 *    1. o construtor é PRIVATE: ninguém de fora consegue dar "new ConexaoBD()";
 *    2. a única forma de pegar a conexão é ConexaoBD.getInstancia();
 *    3. na primeira chamada ela é criada; nas próximas, a mesma é devolvida.
 * =====================================================================
 */
public final class ConexaoBD {

    // guarda a única instância (static = pertence à classe, não a um objeto)
    private static ConexaoBD instancia;

    private final Connection conexao;

    // construtor PRIVADO: só a própria classe pode criar o objeto
    private ConexaoBD() throws PersistenciaException {
        try {
            // abre (ou cria) o arquivo do banco
            conexao = DriverManager.getConnection("jdbc:sqlite:comodatohub.db");
            // cria a tabela se ainda não existir
            try (Statement st = conexao.createStatement()) {
                st.execute("CREATE TABLE IF NOT EXISTS equipamento ("
                        + " id INTEGER PRIMARY KEY AUTOINCREMENT,"   // número gerado automaticamente
                        + " patrimonio TEXT NOT NULL UNIQUE,"        // não pode repetir
                        + " descricao TEXT NOT NULL,"
                        + " categoria TEXT NOT NULL,"
                        + " status TEXT NOT NULL)");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Não foi possível conectar ao banco.", e);
        }
    }

    /** Devolve sempre a MESMA conexão. Cria só na primeira vez. */
    public static ConexaoBD getInstancia() throws PersistenciaException {
        if (instancia == null) {
            instancia = new ConexaoBD();
        }
        return instancia;
    }

    public Connection getConexao() {
        return conexao;
    }
}
