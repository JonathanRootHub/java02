package T_A.infraestructura;

import T_A.dominio.Cliente;
import java.util.List;

public interface ClienteRepositorio {
    public List<Cliente> getAll();
}
