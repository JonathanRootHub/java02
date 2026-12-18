package T_A.dominio;

public class Envio {
    // Atributos
    private String codigo;
    private String fecha;
    private String codigoCliente;
    private String codigoConductor;
    private String codigoSupervisor;
    private String codigoTransporte;
    private String codigoTipoAlimento;
    private String codigoLocalOrigen;
    private String codigoLocalDestino;
    private double cantidadKg;
    private String estado;

    // Constructor
    public Envio(
            String codigo,
            String fecha,
            String codigoCliente,
            String codigoConductor,
            String codigoSupervisor,
            String codigoTransporte,
            String codigoTipoAlimento,
            String codigoLocalOrigen,
            String codigoLocalDestino,
            double cantidadKg,
            String estado
    ) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.codigoCliente = codigoCliente;
        this.codigoConductor = codigoConductor;
        this.codigoSupervisor = codigoSupervisor;
        this.codigoTransporte = codigoTransporte;
        this.codigoTipoAlimento = codigoTipoAlimento;
        this.codigoLocalOrigen = codigoLocalOrigen;
        this.codigoLocalDestino = codigoLocalDestino;
        this.cantidadKg = cantidadKg;
        this.estado = estado;
    }

    // Métodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getFecha() {
        return fecha;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public String getCodigoConductor() {
        return codigoConductor;
    }

    public String getCodigoSupervisor() {
        return codigoSupervisor;
    }

    public String getCodigoTransporte() {
        return codigoTransporte;
    }

    public String getCodigoTipoAlimento() {
        return codigoTipoAlimento;
    }

    public String getCodigoLocalOrigen() {
        return codigoLocalOrigen;
    }

    public String getCodigoLocalDestino() {
        return codigoLocalDestino;
    }

    public double getCantidadKg() {
        return cantidadKg;
    }

    public String getEstado() {
        return estado;
    }
}
