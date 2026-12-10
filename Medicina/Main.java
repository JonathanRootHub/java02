import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            String nombreArchivo = "datos.txt";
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
        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo");
        }
    }
}
