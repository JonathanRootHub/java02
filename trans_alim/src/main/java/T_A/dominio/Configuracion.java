package T_A.dominio;

public class Configuracion {
    // Atributos
    private String entidad;
    private String tipoEntrada;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;
    private String DB_Database;
    private String DB_User;
    private String DB_Password;

    // Constructor
    public Configuracion(
            String entidad,
            String tipoEntrada,
            String nombreArchivo,
            String tipoSalida,
            String nombreArchivoHTML,
            String nombrePlantillaHTML,
            String DB_Database,
            String DB_User,
            String DB_Password
    ) {
        this.entidad = entidad;
        this.tipoEntrada = tipoEntrada;
        this.nombreArchivo = nombreArchivo;
        this.tipoSalida = tipoSalida;
        this.nombreArchivoHTML = nombreArchivoHTML;
        this.nombrePlantillaHTML = nombrePlantillaHTML;
        this.DB_Database = DB_Database;
        this.DB_User = DB_User;
        this.DB_Password = DB_Password;
    }

    // Métodos getters
    public String getEntidad() {
        return entidad;
    }

    public String getTipoEntrada() {
        return tipoEntrada;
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

    public String getDB_Database() {
        return DB_Database;
    }

    public String getDB_User() {
        return DB_User;
    }

    public String getDB_Password() {
        return DB_Password;
    }
}