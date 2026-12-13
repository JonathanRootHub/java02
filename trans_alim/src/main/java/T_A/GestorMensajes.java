package T_A;

import java.io.File;
import java.io.IOException;
import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public final class GestorMensajes {

    private static final Logger LOGGER = Logger.getLogger("ProyectoTransporteAlimentos");

    static {
        LOGGER.setUseParentHandlers(false);
        for (Handler handler : LOGGER.getHandlers()) {
            LOGGER.removeHandler(handler);
        }

        ConsoleHandler consola = new ConsoleHandler();
        consola.setLevel(Level.ALL);
        consola.setFormatter(new SimpleFormatter());

        LOGGER.addHandler(consola);
        LOGGER.setLevel(Level.ALL);
    }

    private GestorMensajes() {
    }

    public static void info(String mensaje) {
        LOGGER.log(Level.INFO, mensaje);
    }

    public static void aviso(String mensaje) {
        LOGGER.log(Level.WARNING, mensaje);
    }

    public static void error(String mensaje, Throwable causa) {
        LOGGER.log(Level.SEVERE, mensaje, causa);
    }

    public static void agregarHandler(Handler nuevoHandler) {
        Validador.noNulo(nuevoHandler, "nuevoHandler");
        LOGGER.addHandler(nuevoHandler);
    }

    // Crea o agrega mensajes a un archivo externo (ej. logs/estado_ejecucion.log)
    public static void habilitarArchivoExterno(String rutaArchivo) {
        String rutaLimpia = Validador.textoNoVacio(rutaArchivo, "rutaArchivo");
        try {
            File archivo = new File(rutaLimpia);
            File carpetaPadre = archivo.getParentFile();
            if (carpetaPadre != null && !carpetaPadre.exists()) {
                carpetaPadre.mkdirs();
            }

            FileHandler manejadorArchivo = new FileHandler(rutaLimpia, true);
            manejadorArchivo.setFormatter(new SimpleFormatter());
            manejadorArchivo.setLevel(Level.ALL);
            LOGGER.addHandler(manejadorArchivo);
        } catch (IOException e) {
            throw new ExcepcionProyecto("GestorMensajes", "No se pudo crear el archivo de log: " + rutaLimpia, e);
        }
    }
}