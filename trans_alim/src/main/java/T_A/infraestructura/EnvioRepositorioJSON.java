package T_A.infraestructura;

import T_A.dominio.Envio;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EnvioRepositorioJSON implements EnvioRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public EnvioRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Envio> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Envio> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String fecha = campos.get("fecha").getAsString();
                String codigoCliente = campos.get("codigoCliente").getAsString();
                String codigoConductor = campos.get("codigoConductor").getAsString();
                String codigoSupervisor = campos.get("codigoSupervisor").getAsString();
                String codigoTransporte = campos.get("codigoTransporte").getAsString();
                String codigoTipoAlimento = campos.get("codigoTipoAlimento").getAsString();
                String codigoLocalOrigen = campos.get("codigoLocalOrigen").getAsString();
                String codigoLocalDestino = campos.get("codigoLocalDestino").getAsString();
                double cantidadKg = campos.get("cantidadKg").getAsDouble();
                String estado = campos.get("estado").getAsString();

                Envio envio = new Envio(
                        codigo,
                        fecha,
                        codigoCliente,
                        codigoConductor,
                        codigoSupervisor,
                        codigoTransporte,
                        codigoTipoAlimento,
                        codigoLocalOrigen,
                        codigoLocalDestino,
                        cantidadKg,
                        estado
                );
                lista.add(envio);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
