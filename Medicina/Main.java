import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import com.google.gson.*;


public class Main {
    public static void main(String[] args) {
        try {
	if (args.length !=2)
{
System.out.println("Error: Se requiere el nombre del archivo y su tipo(JSON o TXT)");
return;
}
	String nombreArchivo = args[0];
	String tipoArchivo = args[1];
//Caso 1:Archivo TXT
	if(tipoArchivo.equals("TXT"))
{
 List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            
            int contador = 0;
            for (String linea : datos) {
                contador++;
               
        String[] campo = linea.split(";");
	String codigo = campo[0];
	String nombre= campo[1];
	String cantidad= campo[2];
	String precio= campo[3];
	String laboratorio= campo[4];
	Medicina medicina = new Medicina(codigo, nombre, cantidad, precio, laboratorio);

	System.out.println (" "+contador+ " - "+ 
	medicina.getCodigo()+" | "+
	medicina.getNombre()+" : "+
	medicina.getCantidad()+" : "+
	medicina.getPrecio()+" : "+
	medicina.getLaboratorio());  
}
} else if (tipoArchivo.equalsIgnoreCase("JSON")) {
    // Caso 2: archivo JSON
    String contenido = Files.readString(Path.of(nombreArchivo));
    JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
int contador = 0;

    for (JsonElement fila : datos) {
        JsonObject campos = fila.getAsJsonObject();
    String codigo = campos.get("codigo").getAsString();
    String nombre = campos.get("nombre").getAsString();
    String cantidad = campos.get("cantidad").getAsString();
    String precio = campos.get("precio").getAsString();
    String laboratorio = campos.get("laboratorio").getAsString();

    Medicina medicina = new Medicina(codigo, nombre, cantidad, precio, laboratorio);
    contador++;
    System.out.println(" "+contador+" - "+
            medicina.getCodigo() + ": " +
            medicina.getNombre() + ": " +
            medicina.getCantidad() + ": " +
	    medicina.getPrecio() + ": " +
            medicina.getLaboratorio() ); 
    }
} else {
    System.out.println("Tipo de archivo no soportado. Use TXT o JSON.");
}
        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo" );
	e.printStackTrace();
        }
}    
} 


























