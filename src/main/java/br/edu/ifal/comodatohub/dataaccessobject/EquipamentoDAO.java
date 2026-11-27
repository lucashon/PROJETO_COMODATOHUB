package br.edu.ifal.comodatohub.dataaccessobject;

import br.edu.ifal.comodatohub.exception.PersistenciaException;
import br.edu.ifal.comodatohub.util.ConexaoBD;
import br.edu.ifal.comodatohub.valueobject.Equipamento;
import br.edu.ifal.comodatohub.valueobject.Notebook;
import br.edu.ifal.comodatohub.valueobject.Projetor;
import br.edu.ifal.comodatohub.valueobject.StatusEquipamento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
 * =====================================================================
 *  CAMADA DAO (DATA ACCESS OBJECT) - ACESSO AO BANCO DE DADOS
 * =====================================================================
 *  O que faz: é a ÚNICA classe que conversa com o banco de dados.
 *  Todo o SQL do sistema fica aqui.
 *
 *  Tem o CRUD completo:
 *    C - Create  -> inserir()     -> INSERT
 *    R - Read    -> listarTodos() -> SELECT
 *                   buscarPorId()  -> SELECT ... WHERE id = ?
 *    U - Update  -> atualizar()   -> UPDATE
 *    D - Delete  -> excluir()     -> DELETE
 *
 *  Comparação: é o ESTOQUISTA do restaurante. Só ele entra no
 *  estoque (o banco) para guardar ou pegar as coisas.
 *
 *  Os "?" no SQL são preenchidos com ps.setString / ps.setInt.
 *  Isso (PreparedStatement) evita erros e ataques de SQL Injection.
 * =====================================================================
 */
public class EquipamentoDAO {

    /** Pega a conexão única do sistema (ver ConexaoBD - padrão Singleton). */
    private Connection con() throws PersistenciaException {
        return ConexaoBD.getInstancia().getConexao();
    }

    /** CREATE: grava um novo equipamento no banco. */
    public void inserir(Equipamento e) throws PersistenciaException {
        String sql = "INSERT INTO equipamento (patrimonio, descricao, categoria, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con().prepareStatement(sql)) {
            ps.setString(1, e.getPatrimonio());     // 1º "?"
            ps.setString(2, e.getDescricao());      // 2º "?"
            ps.setString(3, e.getCategoria());      // 3º "?" (polimorfismo: NOTEBOOK ou PROJETOR)
            ps.setString(4, e.getStatus().name());  // 4º "?"
            ps.executeUpdate();                     // executa o comando no banco
        } catch (SQLException ex) {
            // troca o erro técnico do Java por uma exceção nossa, com mensagem clara
            throw new PersistenciaException("Erro ao inserir equipamento.", ex);
        }
    }

    /** READ: busca todos os equipamentos e devolve em uma lista. */
    public List<Equipamento> listarTodos() throws PersistenciaException {
        List<Equipamento> lista = new ArrayList<>();
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM equipamento ORDER BY id");
             ResultSet rs = ps.executeQuery()) {   // ResultSet = resultado da consulta
            while (rs.next()) {                     // percorre linha por linha
                lista.add(montar(rs));              // transforma a linha em objeto
            }
            return lista;
        } catch (SQLException ex) {
            throw new PersistenciaException("Erro ao listar equipamentos.", ex);
        }
    }

    /** READ: busca um equipamento pelo ID. Devolve null se não existir. */
    public Equipamento buscarPorId(int id) throws PersistenciaException {
        try (PreparedStatement ps = con().prepareStatement("SELECT * FROM equipamento WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? montar(rs) : null;
            }
        } catch (SQLException ex) {
            throw new PersistenciaException("Erro ao buscar equipamento.", ex);
        }
    }

    /** UPDATE: salva as alterações de um equipamento. */
    public void atualizar(Equipamento e) throws PersistenciaException {
        try (PreparedStatement ps = con().prepareStatement("UPDATE equipamento SET descricao = ?, status = ? WHERE id = ?")) {
            ps.setString(1, e.getDescricao());
            ps.setString(2, e.getStatus().name());
            ps.setInt(3, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistenciaException("Erro ao atualizar equipamento.", ex);
        }
    }

    /** DELETE: apaga um equipamento pelo ID. */
    public void excluir(int id) throws PersistenciaException {
        try (PreparedStatement ps = con().prepareStatement("DELETE FROM equipamento WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistenciaException("Erro ao excluir equipamento.", ex);
        }
    }

    /**
     * Transforma uma linha do banco em um objeto Java.
     * Olha a coluna "categoria" para saber se cria um Notebook ou um Projetor.
     *
     * PRÓXIMO PASSO: mover esta escolha para uma classe EquipamentoFactory
     * (padrão de projeto Factory).
     */
    private Equipamento montar(ResultSet rs) throws SQLException {
        Equipamento e;
        if (rs.getString("categoria").equals("PROJETOR")) {
            e = new Projetor(rs.getString("patrimonio"), rs.getString("descricao"));
        } else {
            e = new Notebook(rs.getString("patrimonio"), rs.getString("descricao"));
        }
        e.setId(rs.getInt("id"));
        e.setStatus(StatusEquipamento.valueOf(rs.getString("status")));
        return e;
    }
}
