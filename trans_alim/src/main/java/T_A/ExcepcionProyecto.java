package T_A;

// Excepción base del proyecto para manejar errores controlados en cualquier entidad o módulo
public class ExcepcionProyecto extends RuntimeException {

    private final String entidad;

    public ExcepcionProyecto(String mensaje) {
        this("General", mensaje, null);
    }

    public ExcepcionProyecto(String mensaje, Throwable causa) {
        this("General", mensaje, causa);
    }

    public ExcepcionProyecto(String entidad, String mensaje) {
        this(entidad, mensaje, null);
    }

    public ExcepcionProyecto(String entidad, String mensaje, Throwable causa) {
        super(mensaje, causa);
        this.entidad = (entidad == null || entidad.trim().isEmpty()) ? "General" : entidad.trim();
    }

    public String getEntidad() {
        return entidad;
    }
}