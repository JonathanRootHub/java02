package T_A.dominio;

public class Local {
    // Atributos
    private String codigo;
    private String nombre;
    private String tipo;
    private String direccion;
    private String ciudad;
    private String horarioAtencion;
    private int capacidadKg;
    private boolean tieneCamaraFria;

    // Constructor
    public Local(
            String codigo,
            String nombre,
            String tipo,
            String direccion,
            String ciudad,
            String horarioAtencion,
            int capacidadKg,
            boolean tieneCamaraFria
    ) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.horarioAtencion = horarioAtencion;
        this.capacidadKg = capacidadKg;
        this.tieneCamaraFria = tieneCamaraFria;
    }

    // Métodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public int getCapacidadKg() {
        return capacidadKg;
    }

    public boolean isTieneCamaraFria() {
        return tieneCamaraFria;
    }
}
