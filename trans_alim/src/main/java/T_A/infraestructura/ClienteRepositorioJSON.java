package T_A.infraestructura;

import T_A.dominio.Cliente;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepositorioJSON implements ClienteRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Cliente> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String razonSocial = campos.get("razonSocial").getAsString();
                String ruc = campos.get("ruc").getAsString();
                String tipoCliente = campos.get("tipoCliente").getAsString();
                String telefono = campos.get("telefono").getAsString();
                String correo = campos.get("correo").getAsString();
                String ciudad = campos.get("ciudad").getAsString();
                boolean activo = campos.get("activo").getAsBoolean();

                Cliente cliente = new Cliente(
                        codigo,
                        razonSocial,
                        ruc,
                        tipoCliente,
                        telefono,
                        correo,
                        ciudad,
                        activo
                );
                lista.add(cliente);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
