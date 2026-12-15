package Med.aplicacion;

import Med.infraestructura.MedicinaRepositorioTXT;
import Med.infraestructura.MedicinaRepositorio;
import Med.infraestructura.MedicinaRepositorioJSON;

public class MedicinaRepositorioFactory{

	//METODOS
	public static MedicinaRepositorio get(String tipoArchivo, String nombreArchivo){
	return switch(tipoArchivo){
	case "TXT" ->  new MedicinaRepositorioTXT(nombreArchivo);
	case "JSON" -> new MedicinaRepositorioJSON(nombreArchivo);
	default -> throw new RuntimeException("Error al crear el repositorio");
};	
}
}