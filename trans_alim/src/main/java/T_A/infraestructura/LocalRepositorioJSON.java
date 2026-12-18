package T_A.infraestructura;

import T_A.dominio.Local;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LocalRepositorioJSON implements LocalRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public LocalRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Local> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Local> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String tipo = campos.get("tipo").getAsString();
                String direccion = campos.get("direccion").getAsString();
                String ciudad = campos.get("ciudad").getAsString();
                String horarioAtencion = campos.get("horarioAtencion").getAsString();
                int capacidadKg = campos.get("capacidadKg").getAsInt();
                boolean tieneCamaraFria = campos.get("tieneCamaraFria").getAsBoolean();

                Local local = new Local(
                        codigo,
                        nombre,
                        tipo,
                        direccion,
                        ciudad,
                        horarioAtencion,
                        capacidadKg,
                        tieneCamaraFria
                );
                lista.add(local);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
