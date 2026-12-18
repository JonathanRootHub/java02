package T_A.dominio;

public class Cliente {
    // Atributos
    private String codigo;
    private String razonSocial;
    private String ruc;
    private String tipoCliente;
    private String telefono;
    private String correo;
    private String ciudad;
    private boolean activo;

    // Constructor
    public Cliente(
            String codigo,
            String razonSocial,
            String ruc,
            String tipoCliente,
            String telefono,
            String correo,
            String ciudad,
            boolean activo
    ) {
        this.codigo = codigo;
        this.razonSocial = razonSocial;
        this.ruc = ruc;
        this.tipoCliente = tipoCliente;
        this.telefono = telefono;
        this.correo = correo;
        this.ciudad = ciudad;
        this.activo = activo;
    }

    // Métodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public String getRuc() {
        return ruc;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public boolean isActivo() {
        return activo;
    }
}
