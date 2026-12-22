package T_A.infraestructura;

import T_A.dominio.TipoAlimento;
import java.util.List;

public class TipoAlimentoDB implements TipoAlimentoRepositorio {
    private final RepositorioMySqlDB<TipoAlimento> repo;

    public TipoAlimentoDB(String db, String user, String password) {
        repo = new RepositorioDB(db, user, password).tipoAlimento();
    }

    @Override
    public List<TipoAlimento> getAll() {
        return repo.getAll();
    }

    public TipoAlimento getByCodigo(String codigo) {
        return repo.getByCodigo(codigo);
    }
}
