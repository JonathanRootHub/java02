package T_A.infraestructura;

import T_A.dominio.TipoAlimento;
import java.util.List;

public interface TipoAlimentoRepositorio {
    public List<TipoAlimento> getAll();
}