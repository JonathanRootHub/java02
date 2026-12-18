package T_A.infraestructura;

import T_A.dominio.Transporte;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TransporteRepositorioJSON implements TransporteRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public TransporteRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Transporte> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<Transporte> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String placa = campos.get("placa").getAsString();
                String marca = campos.get("marca").getAsString();
                String modelo = campos.get("modelo").getAsString();
                String tipoVehiculo = campos.get("tipoVehiculo").getAsString();
                double capacidadKg = campos.get("capacidadKg").getAsDouble();
                boolean tieneFrio = campos.get("tieneFrio").getAsBoolean();
                String estado = campos.get("estado").getAsString();

                Transporte transporte = new Transporte(
                        codigo,
                        placa,
                        marca,
                        modelo,
                        tipoVehiculo,
                        capacidadKg,
                        tieneFrio,
                        estado
                );
                lista.add(transporte);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
