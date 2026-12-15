package Med.dominio;

public class configuracion{

	//atributo
private String tipoArchivo;
private String nombreArchivo;
private String tipoSalida;
private String nombreArchivoHTML;
private String nombrePlantillaHTML;
	//constructor
public configuracion(
String tipoArchivo,
String nombreArchivo,
String tipoSalida,
String nombreArchivoHTML,
String nombrePlantillaHTML
)
{
this.tipoArchivo = tipoArchivo;
this.nombreArchivo = nombreArchivo;
this.tipoSalida =;
this.nombreArchivoHTML = nombreArchivoHTML;
this.nombrePlantillaHTML = nombrePlantillaHTML;
}
//Metodo getters
public String getTipoArchivo()		{ return tipoArchivo;}
public String getNombreArchivo()	{ return nombreArchivo;}
public String tipoSalida()		{ return tipoSalida;}
public String nombreArchivoHTML()	{ return nombreArchivoHTML;}
public String nombrePlantillaHTML()	{ return nombrePlantillaHTML;}
}