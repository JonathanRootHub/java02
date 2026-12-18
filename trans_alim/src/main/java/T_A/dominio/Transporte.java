package T_A.dominio;

public class Transporte {
    // Atributos
    private String codigo;
    private String placa;
    private String marca;
    private String modelo;
    private String tipoVehiculo;
    private double capacidadKg;
    private boolean tieneFrio;
    private String estado;

    // Constructor
    public Transporte(
            String codigo,
            String placa,
            String marca,
            String modelo,
            String tipoVehiculo,
            double capacidadKg,
            boolean tieneFrio,
            String estado
    ) {
        this.codigo = codigo;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.tipoVehiculo = tipoVehiculo;
        this.capacidadKg = capacidadKg;
        this.tieneFrio = tieneFrio;
        this.estado = estado;
    }

    // Métodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public double getCapacidadKg() {
        return capacidadKg;
    }

    public boolean isTieneFrio() {
        return tieneFrio;
    }

    public String getEstado() {
        return estado;
    }
}
