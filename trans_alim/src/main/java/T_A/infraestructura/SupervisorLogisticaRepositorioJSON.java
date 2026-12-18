package T_A.infraestructura;

import T_A.dominio.SupervisorLogistica;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SupervisorLogisticaRepositorioJSON implements SupervisorLogisticaRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public SupervisorLogisticaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<SupervisorLogistica> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<SupervisorLogistica> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String cedula = campos.get("cedula").getAsString();
                String telefono = campos.get("telefono").getAsString();
                String correo = campos.get("correo").getAsString();
                String zonaAsignada = campos.get("zonaAsignada").getAsString();
                String turno = campos.get("turno").getAsString();
                boolean activo = campos.get("activo").getAsBoolean();

                SupervisorLogistica supervisorLogistica = new SupervisorLogistica(
                        codigo,
                        nombre,
                        cedula,
                        telefono,
                        correo,
                        zonaAsignada,
                        turno,
                        activo
                );
                lista.add(supervisorLogistica);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
