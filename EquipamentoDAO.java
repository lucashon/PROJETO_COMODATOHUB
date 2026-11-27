import java.util.ArrayList;
import java.util.List;

// DAO: a única classe que guarda e busca os equipamentos.
// Nesta primeira versão os dados ficam em uma lista na memória.
// Na próxima etapa, trocamos a lista por um banco de dados,
// sem precisar mudar o resto do programa.
public class EquipamentoDAO {

    private List<Equipamento> lista = new ArrayList<>();

    public void salvar(Equipamento e) {
        lista.add(e);
    }

    public List<Equipamento> listar() {
        return lista;
    }
}
