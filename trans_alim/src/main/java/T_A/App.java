package T_A;

import T_A.dominio.Configuracion;
import T_A.dominio.TipoAlimento;
import T_A.infraestructura.TipoAlimentoRepositorio;
import T_A.aplicacion.ConfiguracionFactory;
import T_A.aplicacion.TipoAlimentoRepositorioFactory;
import T_A.presentacion.TipoAlimentoConsola;
import T_A.presentacion.TipoAlimentoSalida;

import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = ConfiguracionFactory.get();
        String nombreArchivo = args[0];
        String tipoArchivo = args[1];

        TipoAlimentoRepositorio repo = TipoAlimentoRepositorioFactory.get(tipoArchivo, nombreArchivo);
        List<TipoAlimento> lista = repo.getAll();

        TipoAlimentoConsola consola = new TipoAlimentoConsola();
        consola.show(lista);

        TipoAlimentoSalida paginaHtml = new TipoAlimentoSalida();
        paginaHtml.generar(lista, "..\\trans_alim\\alimentos.html");
    }
}