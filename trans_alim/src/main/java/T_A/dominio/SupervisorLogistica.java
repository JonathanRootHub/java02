package T_A.dominio;

public class SupervisorLogistica {
    // Atributos
    private String codigo;
    private String nombre;
    private String cedula;
    private String telefono;
    private String correo;
    private String zonaAsignada;
    private String turno;
    private boolean activo;

    // Constructor
    public SupervisorLogistica(
            String codigo,
            String nombre,
            String cedula,
            String telefono,
            String correo,
            String zonaAsignada,
            String turno,
            boolean activo
    ) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cedula = cedula;
        this.telefono = telefono;
        this.correo = correo;
        this.zonaAsignada = zonaAsignada;
        this.turno = turno;
        this.activo = activo;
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

    public String getCorreo() {
        return correo;
    }

    public String getZonaAsignada() {
        return zonaAsignada;
    }

    public String getTurno() {
        return turno;
    }

    public boolean isActivo() {
        return activo;
    }
}
