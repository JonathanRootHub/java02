package T_A.dominio;

public class Configuracion {
    // Atributos
    private String entidad;
    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;

    // Constructor
    public Configuracion(
            String entidad,
            String tipoArchivo,
            String nombreArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML
    ) {
        this.entidad = entidad;
        this.tipoArchivo = tipoArchivo;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
    }

    // Métodos getters
    public String getEntidad() {
        return entidad;
    }

    public String getTipoArchivo() {
        return tipoArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoSalida() {
        return tipoSalida;
    }

    public String getNombreArchivoHTML() {
        return nombreArchivoHTML;
    }

    public String getNombrePlantillaHTML() {
        return nombrePlantillaHTML;
    }
}
