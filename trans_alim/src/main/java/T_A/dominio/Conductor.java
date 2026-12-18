package T_A.dominio;

public class Conductor {
    // Atributos
    private String codigo;
    private String nombre;
    private String cedula;
    private String telefono;
    private String tipoLicencia;
    private int aniosExperiencia;
    private String codigoSupervisor;
    private boolean disponible;

    // Constructor
    public Conductor(
            String codigo,
            String nombre,
            String cedula,
            String telefono,
            String tipoLicencia,
            int aniosExperiencia,
            String codigoSupervisor,
            boolean disponible
    ) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.tipoLicencia = tipoLicencia;
        this.aniosExperiencia = aniosExperiencia;
        this.codigoSupervisor = codigoSupervisor;
        this.disponible = disponible;
    }

    // Métodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getTipoLicencia() {
        return tipoLicencia;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public String getCodigoSupervisor() {
        return codigoSupervisor;
    }

    public boolean isDisponible() {
        return disponible;
    }
}
