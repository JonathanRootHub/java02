package T_A.infraestructura;

import T_A.dominio.Conductor;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ConductorRepositorioJSON implements ConductorRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ConductorRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Conductor> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Conductor> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String cedula = campos.get("cedula").getAsString();
                String telefono = campos.get("telefono").getAsString();
                String tipoLicencia = campos.get("tipoLicencia").getAsString();
                int aniosExperiencia = campos.get("aniosExperiencia").getAsInt();
                String codigoSupervisor = campos.get("codigoSupervisor").getAsString();
                boolean disponible = campos.get("disponible").getAsBoolean();

                Conductor conductor = new Conductor(
                        codigo,
                        nombre,
                        cedula,
                        telefono,
                        tipoLicencia,
                        aniosExperiencia,
                        codigoSupervisor,
                        disponible
                );
                lista.add(conductor);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
