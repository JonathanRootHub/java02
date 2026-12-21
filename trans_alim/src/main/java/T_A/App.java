package T_A;

import T_A.aplicacion.ConfiguracionFactory;
import T_A.aplicacion.TipoAlimentoRepositorioFactory;
import T_A.aplicacion.TipoAlimentoSalidaFactory;
import T_A.dominio.Configuracion;
import T_A.dominio.TipoAlimento;
import T_A.infraestructura.TipoAlimentoRepositorio;
import T_A.presentacion.TipoAlimentoSalida;
import java.util.List;

public class App {

    public static void main(String[] args) {
        Configuracion config = ConfiguracionFactory.get(args);
        TipoAlimentoRepositorio repo = TipoAlimentoRepositorioFactory.get(config);
        List<TipoAlimento> lista = repo.getAll();
        TipoAlimentoSalida salida = TipoAlimentoSalidaFactory.get(config);
        salida.show(lista);
    }
}