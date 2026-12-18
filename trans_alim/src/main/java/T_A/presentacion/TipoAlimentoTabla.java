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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TipoAlimentoTabla {

    private TipoAlimentoTabla() {
    }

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
        JComponent t = tabla(lista,
                new String[]{"Código", "Nombre", "Cédula", "Teléfono", "Correo", "Zona asignada", "Turno", "Activo"},
                s -> new Object[]{s.getCodigo(), s.getNombre(), s.getCedula(), s.getTelefono(),
                        s.getCorreo(), s.getZonaAsignada(), s.getTurno(), sn(s.isActivo())});
        return conFormulario(t,
                List.of("Código", "Nombre", "Cédula", "Teléfono", "Correo", "Zona asignada", "Turno"),
                List.of("Activo"),
                "SupervisorLogistica");
    }

    public static JComponent conductores(List<Conductor> lista) {
        JComponent t = tabla(lista,
                new String[]{"Código", "Nombre", "Cédula", "Teléfono", "Licencia", "Años exp.", "Supervisor", "Disponible"},
                c -> new Object[]{c.getCodigo(), c.getNombre(), c.getCedula(), c.getTelefono(),
                        c.getTipoLicencia(), c.getAniosExperiencia(), c.getCodigoSupervisor(), sn(c.isDisponible())});
        return conFormulario(t,
                List.of("Código", "Nombre", "Cédula", "Teléfono", "Licencia", "Años exp.", "Supervisor"),
                List.of("Disponible"),
                "Conductor");
    }

    public static JComponent clientes(List<Cliente> lista) {
        JComponent t = tabla(lista,
                new String[]{"Código", "Razón social / Nombre", "RUC", "Tipo", "Teléfono", "Correo", "Ciudad", "Activo"},
                c -> new Object[]{c.getCodigo(), c.getRazonSocial(), c.getRuc(), c.getTipoCliente(),
                        c.getTelefono(), c.getCorreo(), c.getCiudad(), sn(c.isActivo())});
        return conFormulario(t,
                List.of("Código", "Razón social / Nombre", "RUC", "Tipo", "Teléfono", "Correo", "Ciudad"),
                List.of("Activo"),
                "Cliente");
    }

    public static JComponent locales(List<Local> lista) {
        JComponent t = tabla(lista,
                new String[]{"Código", "Nombre", "Tipo", "Dirección", "Ciudad", "Horario", "Capacidad (kg)", "Cámara fría"},
                l -> new Object[]{l.getCodigo(), l.getNombre(), l.getTipo(), l.getDireccion(),
                        l.getCiudad(), l.getHorarioAtencion(), l.getCapacidadKg(), sn(l.isTieneCamaraFria())});
        return conFormulario(t,
                List.of("Código", "Nombre", "Tipo", "Dirección", "Ciudad", "Horario", "Capacidad (kg)"),
                List.of("Cámara fría"),
                "Local");
    }

    public static JComponent transportes(List<Transporte> lista) {
        JComponent t = tabla(lista,
                new String[]{"Código", "Placa", "Marca", "Modelo", "Tipo de vehículo", "Capacidad (kg)", "Frío", "Estado"},
                tObj -> new Object[]{tObj.getCodigo(), tObj.getPlaca(), tObj.getMarca(), tObj.getModelo(),
                        tObj.getTipoVehiculo(), tObj.getCapacidadKg(), sn(tObj.isTieneFrio()), tObj.getEstado()});
        return conFormulario(t,
                List.of("Código", "Placa", "Marca", "Modelo", "Tipo de vehículo", "Capacidad (kg)", "Estado"),
                List.of("Frío"),
                "Transporte");
    }

    public static JComponent envios(List<EnvioDetalle> lista) {
        JComponent t = tabla(lista,
                new String[]{"Código", "Fecha", "Cliente", "Alimento", "Cantidad (kg)", "Origen", "Destino",
                        "Conductor", "Supervisor", "Placa", "Estado", "Cadena de frío"},
                e -> new Object[]{e.getCodigo(), e.getFecha(), e.getCliente(), e.getAlimento(), e.getCantidadKg(),
                        e.getLocalOrigen(), e.getLocalDestino(), e.getConductor(), e.getSupervisor(),
                        e.getPlaca(), e.getEstado(), cadenaFrio(e)});
        return conFormulario(t,
                List.of("Código", "Fecha", "Cliente", "Alimento", "Cantidad (kg)", "Origen", "Destino",
                        "Conductor", "Supervisor", "Placa", "Estado"),
                List.of("Cadena de frío OK"),
                "Envio");
    }

    private static JComponent conFormulario(JComponent tabla,
                                          List<String> texto,
                                          List<String> check,
                                          String tituloEntidad) {
        FormularioEntidades form = new FormularioEntidades(texto, check, valores ->
                JOptionPane.showMessageDialog(tabla,
                        tituloEntidad + " listo para grabar:\n" + valores,
                        "Formulario", JOptionPane.INFORMATION_MESSAGE));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, tabla);
        split.setDividerLocation(350);
        split.setResizeWeight(0.0);
        return split;
    }

    private static <T> JComponent tabla(List<T> lista, String[] encabezados, Function<T, Object[]> fila) {
        DefaultTableModel modelo = new DefaultTableModel(encabezados, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }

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