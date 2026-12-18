package T_A.aplicacion;

/**
 * Vista "resuelta" de un Envio: en vez de códigos (CLI-001, CON-002...) trae los nombres
 * reales de cada entidad relacionada. Es de solo lectura y se usa para mostrar el envío.
 */
public class EnvioDetalle {
    // Atributos
    private String codigo;
    private String fecha;
    private String cliente;
    private String conductor;
    private String supervisor;
    private String placa;
    private String alimento;
    private String localOrigen;
    private String localDestino;
    private double cantidadKg;
    private String estado;
    private boolean alimentoRequiereFrio;
    private boolean transporteTieneFrio;

    // Constructor
    public EnvioDetalle(
            String codigo,
            String fecha,
            String cliente,
            String conductor,
            String supervisor,
            String placa,
            String alimento,
            String localOrigen,
            String localDestino,
            double cantidadKg,
            String estado,
            boolean alimentoRequiereFrio,
            boolean transporteTieneFrio
    ) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.cliente = cliente;
        this.conductor = conductor;
        this.supervisor = supervisor;
        this.placa = placa;
        this.alimento = alimento;
        this.localOrigen = localOrigen;
        this.localDestino = localDestino;
        this.cantidadKg = cantidadKg;
        this.estado = estado;
        this.alimentoRequiereFrio = alimentoRequiereFrio;
        this.transporteTieneFrio = transporteTieneFrio;
    }

    // Regla de negocio: si el alimento necesita frío, el transporte debe tenerlo
    public boolean isCadenaFrioOk() {
        return !alimentoRequiereFrio || transporteTieneFrio;
    }

    // Métodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getFecha() {
        return fecha;
    }

    public String getCliente() {
        return cliente;
    }

    public String getConductor() {
        return conductor;
    }

    public String getSupervisor() {
        return supervisor;
    }

    public String getPlaca() {
        return placa;
    }

    public String getAlimento() {
        return alimento;
    }

    public String getLocalOrigen() {
        return localOrigen;
    }

    public String getLocalDestino() {
        return localDestino;
    }

    public double getCantidadKg() {
        return cantidadKg;
    }

    public String getEstado() {
        return estado;
    }

    public boolean isAlimentoRequiereFrio() {
        return alimentoRequiereFrio;
    }

    public boolean isTransporteTieneFrio() {
        return transporteTieneFrio;
    }
}
