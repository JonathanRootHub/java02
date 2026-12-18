package T_A.presentacion;

import T_A.aplicacion.EnvioDetalle;
import T_A.dominio.Cliente;
import T_A.dominio.Conductor;
import T_A.dominio.Local;
import T_A.dominio.SupervisorLogistica;
import T_A.dominio.TipoAlimento;
import T_A.dominio.Transporte;
import java.awt.BorderLayout;
import java.util.List;
import java.util.function.Function;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TipoAlimentoTabla {

    // Atributos

    // Constructor
    private TipoAlimentoTabla() {
    }

    // Métodos
    // TipoAlimento reutiliza TU formulario y la tabla genérica
    public static JComponent tipoAlimento(List<TipoAlimento> lista) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        TipoAlimentoFormulario formulario = new TipoAlimentoFormulario();
        panel.add(formulario.getPanel(), BorderLayout.WEST);

        JComponent tablaPanel = tabla(
                lista,
                new String[]{"Código", "Nombre", "Categoría", "Unidad", "Proveedor", "Precio", "Stock", "Refrigeración"},
                a -> new Object[]{
                        a.getCodigo(), a.getNombre(), a.getCategoria(), a.getUnidadMedida(),
                        a.getProveedor(), a.getPrecio(), a.getStockDisponible(), sn(a.isRequiereRefrigeracion())
                }
        );
        panel.add(tablaPanel, BorderLayout.CENTER);
        return panel;
    }

    public static JComponent supervisores(List<SupervisorLogistica> lista) {
        return tabla(lista,
                new String[]{"Código", "Nombre", "Cédula", "Teléfono", "Correo", "Zona asignada", "Turno", "Activo"},
                s -> new Object[]{s.getCodigo(), s.getNombre(), s.getCedula(), s.getTelefono(),
                        s.getCorreo(), s.getZonaAsignada(), s.getTurno(), sn(s.isActivo())});
    }

    public static JComponent conductores(List<Conductor> lista) {
        return tabla(lista,
                new String[]{"Código", "Nombre", "Cédula", "Teléfono", "Licencia", "Años exp.", "Supervisor", "Disponible"},
                c -> new Object[]{c.getCodigo(), c.getNombre(), c.getCedula(), c.getTelefono(),
                        c.getTipoLicencia(), c.getAniosExperiencia(), c.getCodigoSupervisor(), sn(c.isDisponible())});
    }

    public static JComponent clientes(List<Cliente> lista) {
        return tabla(lista,
                new String[]{"Código", "Razón social / Nombre", "RUC", "Tipo", "Teléfono", "Correo", "Ciudad", "Activo"},
                c -> new Object[]{c.getCodigo(), c.getRazonSocial(), c.getRuc(), c.getTipoCliente(),
                        c.getTelefono(), c.getCorreo(), c.getCiudad(), sn(c.isActivo())});
    }

    public static JComponent locales(List<Local> lista) {
        return tabla(lista,
                new String[]{"Código", "Nombre", "Tipo", "Dirección", "Ciudad", "Horario", "Capacidad (kg)", "Cámara fría"},
                l -> new Object[]{l.getCodigo(), l.getNombre(), l.getTipo(), l.getDireccion(),
                        l.getCiudad(), l.getHorarioAtencion(), l.getCapacidadKg(), sn(l.isTieneCamaraFria())});
    }

    public static JComponent transportes(List<Transporte> lista) {
        return tabla(lista,
                new String[]{"Código", "Placa", "Marca", "Modelo", "Tipo de vehículo", "Capacidad (kg)", "Frío", "Estado"},
                t -> new Object[]{t.getCodigo(), t.getPlaca(), t.getMarca(), t.getModelo(),
                        t.getTipoVehiculo(), t.getCapacidadKg(), sn(t.isTieneFrio()), t.getEstado()});
    }

    public static JComponent envios(List<EnvioDetalle> lista) {
        return tabla(lista,
                new String[]{"Código", "Fecha", "Cliente", "Alimento", "Cantidad (kg)", "Origen", "Destino",
                        "Conductor", "Supervisor", "Placa", "Estado", "Cadena de frío"},
                e -> new Object[]{e.getCodigo(), e.getFecha(), e.getCliente(), e.getAlimento(), e.getCantidadKg(),
                        e.getLocalOrigen(), e.getLocalDestino(), e.getConductor(), e.getSupervisor(),
                        e.getPlaca(), e.getEstado(), cadenaFrio(e)});
    }

    // Tabla de solo lectura, ordenable haciendo clic en el encabezado
    private static <T> JComponent tabla(List<T> lista, String[] encabezados, Function<T, Object[]> fila) {
        DefaultTableModel modelo = new DefaultTableModel(encabezados, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }

            // Para que los números se ordenen como números y no como texto
            @Override
            public Class<?> getColumnClass(int columna) {
                Object valor = getRowCount() > 0 ? getValueAt(0, columna) : null;
                return valor != null ? valor.getClass() : Object.class;
            }
        };
        for (T item : lista) {
            modelo.addRow(fila.apply(item));
        }

        JTable tabla = new JTable(modelo);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(24);
        return new JScrollPane(tabla);
    }

    private static String sn(boolean valor) {
        return valor ? "Sí" : "No";
    }

    private static String cadenaFrio(EnvioDetalle e) {
        if (!e.isAlimentoRequiereFrio()) {
            return "No aplica";
        }
        return e.isTransporteTieneFrio() ? "OK" : "Revisar";
    }
}