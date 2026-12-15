package T_A.infraestructura;

import T_A.dominio.TipoAlimento;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TipoAlimentoRepositorioJSON implements TipoAlimentoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public TipoAlimentoRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<TipoAlimento> getAll() {
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            List<TipoAlimento> lista = new ArrayList<>();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();
                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String categoria = campos.get("categoria").getAsString();
                String unidadMedida = campos.get("unidadMedida").getAsString();
                String proveedor = campos.get("proveedor").getAsString();
                double precio = campos.get("precio").getAsDouble();
                int stockDisponible = campos.get("stockDisponible").getAsInt();
                boolean requiereRefrigeracion = campos.get("requiereRefrigeracion").getAsBoolean();

                TipoAlimento alimento = new TipoAlimento(
                        codigo,
                        nombre,
                        categoria,
                        unidadMedida,
                        proveedor,
                        precio,
                        stockDisponible,
                        requiereRefrigeracion
                );
                lista.add(alimento);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}