package br.edu.ifal.comodatohub.businessobject;

import br.edu.ifal.comodatohub.dataaccessobject.EquipamentoDAO;
import br.edu.ifal.comodatohub.exception.NegocioException;
import br.edu.ifal.comodatohub.exception.PersistenciaException;
import br.edu.ifal.comodatohub.valueobject.Equipamento;
import br.edu.ifal.comodatohub.valueobject.Notebook;
import br.edu.ifal.comodatohub.valueobject.Projetor;

import java.util.List;

/*
 * =====================================================================
 *  CAMADA BO (BUSINESS OBJECT) - AS REGRAS DE NEGÓCIO
 * =====================================================================
 *  O que faz: confere se os dados estão corretos ANTES de mandar
 *  para o banco. Se algo estiver errado, lança uma NegocioException
 *  com uma mensagem explicando o problema.
 *
 *  Regras desta versão:
 *   - patrimônio e descrição são obrigatórios;
 *   - a categoria precisa ser NOTEBOOK ou PROJETOR;
 *   - só dá para alterar ou excluir um equipamento que existe.
 *
 *  Comparação: é o GERENTE do restaurante. Confere se o pedido está
 *  certo antes de liberar para o estoque.
 *
 *  Por que as regras ficam aqui e não na tela?
 *  Porque assim elas valem para qualquer tela. Se um dia fizermos
 *  uma tela web, ela usa este mesmo BO e as regras continuam iguais.
 * =====================================================================
 */
public class EquipamentoBO {

    // o BO usa o DAO para acessar o banco
    private final EquipamentoDAO dao = new EquipamentoDAO();

    /**
     * Valida os dados e cria o objeto certo (Notebook ou Projetor).
     * Não acessa o banco: só monta o objeto.
     *
     * POLIMORFISMO: o método devolve o tipo "Equipamento" (a classe mãe),
     * mas o objeto criado de verdade é um Notebook ou um Projetor.
     */
    public Equipamento criar(String categoria, String patrimonio, String descricao) throws NegocioException {
        // regra: patrimônio obrigatório
        if (patrimonio == null || patrimonio.isBlank()) {
            throw new NegocioException("O patrimônio é obrigatório.");
        }
        // regra: descrição obrigatória
        if (descricao == null || descricao.isBlank()) {
            throw new NegocioException("A descrição é obrigatória.");
        }
        // escolhe qual classe criar de acordo com a categoria digitada
        if ("NOTEBOOK".equalsIgnoreCase(categoria)) {
            return new Notebook(patrimonio.trim(), descricao.trim());
        }
        if ("PROJETOR".equalsIgnoreCase(categoria)) {
            return new Projetor(patrimonio.trim(), descricao.trim());
        }
        // regra: categoria precisa ser válida
        throw new NegocioException("Categoria inválida: " + categoria);
    }

    /** CADASTRAR: primeiro valida (criar) e só depois manda o DAO salvar. */
    public void cadastrar(String categoria, String patrimonio, String descricao)
            throws NegocioException, PersistenciaException {
        Equipamento novo = criar(categoria, patrimonio, descricao);
        dao.inserir(novo);
    }

    /** LISTAR: pede ao DAO todos os equipamentos do banco. */
    public List<Equipamento> listar() throws PersistenciaException {
        return dao.listarTodos();
    }

    /** BUSCAR: se o DAO não encontrar (null), avisa com uma exceção. */
    public Equipamento buscar(int id) throws NegocioException, PersistenciaException {
        Equipamento e = dao.buscarPorId(id);
        if (e == null) {
            throw new NegocioException("Equipamento " + id + " não encontrado.");
        }
        return e;
    }

    /** ALTERAR: confere a nova descrição, busca o equipamento e manda atualizar. */
    public void alterarDescricao(int id, String novaDescricao) throws NegocioException, PersistenciaException {
        if (novaDescricao == null || novaDescricao.isBlank()) {
            throw new NegocioException("A descrição é obrigatória.");
        }
        Equipamento e = buscar(id);          // garante que existe
        e.setDescricao(novaDescricao.trim());
        dao.atualizar(e);
    }

    /** EXCLUIR: garante que o equipamento existe e manda apagar. */
    public void excluir(int id) throws NegocioException, PersistenciaException {
        buscar(id);
        dao.excluir(id);
    }
}
