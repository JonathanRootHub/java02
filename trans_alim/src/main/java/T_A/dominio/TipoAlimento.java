package T_A.dominio;

public class TipoAlimento {
    // Atributos
    private String codigo;
    private String nombre;
    private String categoria;
    private String unidadMedida;
    private String proveedor;
    private double precio;
    private int stockDisponible;
    private boolean requiereRefrigeracion;

    // Constructor
    public TipoAlimento(
            String codigo,
            String nombre,
            String categoria,
            String unidadMedida,
            String proveedor,
            double precio,
            int stockDisponible,
            boolean requiereRefrigeracion
    ) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.unidadMedida = unidadMedida;
        this.proveedor = proveedor;
        this.precio = precio;
        this.stockDisponible = stockDisponible;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    // Métodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public String getProveedor() {
        return proveedor;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStockDisponible() {
        return stockDisponible;
    }

    public boolean isRequiereRefrigeracion() {
        return requiereRefrigeracion;
    }
}