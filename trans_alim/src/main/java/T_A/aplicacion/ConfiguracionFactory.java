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

                String entidad = getStringOrDefault(campos, "entidad", "");
                String tipoEntrada = getStringOrDefault(campos, "tipoEntrada", "");
                String nombreArchivo = getStringOrDefault(campos, "nombreArchivo", "");
                String tipoSalida = getStringOrDefault(campos, "tipoSalida", "CONSOLA");
                String nombreArchivoHTML = getStringOrDefault(campos, "nombreArchivoHTML", "");
                String nombrePlantillaHTML = getStringOrDefault(campos, "nombrePlantillaHTML", "");
                String dbDatabase = getStringOrDefault(campos, "DB_Database", "");
                String dbUser = getStringOrDefault(campos, "DB_User", "");
                String dbPassword = getStringOrDefault(campos, "DB_Password", "");

                Configuracion config = new Configuracion(
                        entidad,
                        tipoEntrada,
                        nombreArchivo,
                        tipoSalida,
                        nombreArchivoHTML,
                        nombrePlantillaHTML,
                        dbDatabase,
                        dbUser,
                        dbPassword
                );
                mapa.put(config.getEntidad(), config);
            }

            if (mapa.isEmpty()) {
                throw new RuntimeException("El archivo config.json está vacío.");
            }
            return mapa;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura config.json: " + e.getMessage(), e);
        }
    }

    // Devuelve la configuración de una sola entidad (ignora mayúsculas/minúsculas)
    public static Configuracion get(String entidad) {
        Map<String, Configuracion> todas = getAll();
        Configuracion directa = todas.get(entidad);
        if (directa != null) {
            return directa;
        }
        return todas.entrySet().stream()
                .filter(e -> e.getKey().equalsIgnoreCase(entidad))
                .map(Map.Entry::getValue)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No hay configuración para la entidad: " + entidad));
    }

    // Sobrecarga para App.main(args): si no pasan entidad, toma la primera de config.json
    public static Configuracion get(String[] args) {
        Map<String, Configuracion> todas = getAll();
        if (args != null && args.length > 0 && !args[0].isBlank()) {
            return get(args[0].trim());
        }
        return todas.values().iterator().next();
    }

    private static String getStringOrDefault(JsonObject obj, String key, String def) {
        if (obj == null || !obj.has(key) || obj.get(key).isJsonNull()) {
            return def;
        }
        return obj.get(key).getAsString();
    }
}