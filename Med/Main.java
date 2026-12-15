package Med;

import Med.dominio.Medicina;
import Med.infraestructura.MedicinaRepositorio;
import Med.aplicacion.MedicinaRepositorioFactory;
import Med.presentacion.MedicinaConsola;
import Med.presentacion.MedicinaSalida;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {        
	Configuracion config = Configuracion.get();
        String nombreArchivo = args[0];
        String tipoArchivo = args[1];

	MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config.getTipoArchivo, config.getNombreArchivo);
List<Medicina> lista = repo.getAll();


	MedicinaConsola consola = new MedicinaConsola();
	consola.show(lista);
	MedicinaSalida paginaHtml = new MedicinaSalida();
        paginaHtml.generar(lista, "..\\Med\\medicinas.html");

       }
}
