package T_A.aplicacion;

import T_A.dominio.Configuracion;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class ConfiguracionFactory {

    // Carpeta donde viven config.json, los datos y las plantillas
    public static final String RUTA_BASE = "src/main/java/T_A/";

    // Devuelve la configuración de TODAS las entidades (clave = nombre de la entidad)
    public static Map<String, Configuracion> getAll() {
        try {
            String contenido = Files.readString(Path.of(RUTA_BASE + "config.json"));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
            Map<String, Configuracion> mapa = new LinkedHashMap<>();

            for (JsonElement elemento : datos) {
                JsonObject campos = elemento.getAsJsonObject();
                Configuracion config = new Configuracion(
                        campos.get("entidad").getAsString(),
                        campos.get("tipoArchivo").getAsString(),
                        campos.get("nombreArchivo").getAsString(),
                        campos.get("tipoSalida").getAsString(),
                        campos.get("nombreArchivoHTML").getAsString(),
                        campos.get("nombrePlantillaHTML").getAsString()
                );
                mapa.put(config.getEntidad(), config);
            }

            if (mapa.isEmpty()) {
                throw new RuntimeException("El archivo config.json está vacío.");
            }
            return mapa;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura config.json: ", e);
        }
    }

    // Devuelve la configuración de una sola entidad
    public static Configuracion get(String entidad) {
        Configuracion config = getAll().get(entidad);
        if (config == null) {
            throw new RuntimeException("No hay configuración para la entidad: " + entidad);
        }
        return config;
    }
}
