package T_A.presentacion;

import T_A.aplicacion.ConfiguracionFactory;
import T_A.dominio.Configuracion;
import T_A.infraestructura.RepositorioDB;
import T_A.infraestructura.RepositorioMySqlDB;
import java.util.function.BiFunction;
import java.util.function.Supplier;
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

    public static JComponent tipoAlimento(Supplier<List<TipoAlimento>> lista) {
        return conFormulario(lista,
                new String[]{"Código", "Nombre", "Categoría", "Unidad", "Proveedor", "Precio", "Stock", "Refrigeración"},
                a -> new Object[]{a.getCodigo(), a.getNombre(), a.getCategoria(), a.getUnidadMedida(),
                        a.getProveedor(), a.getPrecio(), a.getStockDisponible(), sn(a.isRequiereRefrigeracion())},
                TipoAlimentoFormulario::new, db().tipoAlimento());
    }

    public static JComponent supervisores(Supplier<List<SupervisorLogistica>> lista) {
        return conFormulario(lista,
                new String[]{"Código", "Nombre", "Cédula", "Teléfono", "Correo", "Zona asignada", "Turno", "Activo"},
                s -> new Object[]{s.getCodigo(), s.getNombre(), s.getCedula(), s.getTelefono(),
                        s.getCorreo(), s.getZonaAsignada(), s.getTurno(), sn(s.isActivo())},
                (acc, ref) -> new FormularioEntidades(List.of("Código", "Nombre", "Cédula", "Teléfono", "Correo", "Zona asignada", "Turno"),
                        List.of("Activo"), acc, ref), db().supervisorLogistica());
    }

    public static JComponent conductores(Supplier<List<Conductor>> lista) {
        return conFormulario(lista,
                new String[]{"Código", "Nombre", "Cédula", "Teléfono", "Licencia", "Años exp.", "Supervisor", "Disponible"},
                c -> new Object[]{c.getCodigo(), c.getNombre(), c.getCedula(), c.getTelefono(),
                        c.getTipoLicencia(), c.getAniosExperiencia(), c.getCodigoSupervisor(), sn(c.isDisponible())},
                (acc, ref) -> new FormularioEntidades(List.of("Código", "Nombre", "Cédula", "Teléfono", "Licencia", "Años exp.", "Supervisor"),
                        List.of("Disponible"), acc, ref), db().conductor());
    }

    public static JComponent clientes(Supplier<List<Cliente>> lista) {
        return conFormulario(lista,
                new String[]{"Código", "Razón social / Nombre", "RUC", "Tipo", "Teléfono", "Correo", "Ciudad", "Activo"},
                c -> new Object[]{c.getCodigo(), c.getRazonSocial(), c.getRuc(), c.getTipoCliente(),
                        c.getTelefono(), c.getCorreo(), c.getCiudad(), sn(c.isActivo())},
                (acc, ref) -> new FormularioEntidades(List.of("Código", "Razón social / Nombre", "RUC", "Tipo", "Teléfono", "Correo", "Ciudad"),
                        List.of("Activo"), acc, ref), db().cliente());
    }

    public static JComponent locales(Supplier<List<Local>> lista) {
        return conFormulario(lista,
                new String[]{"Código", "Nombre", "Tipo", "Dirección", "Ciudad", "Horario", "Capacidad (kg)", "Cámara fría"},
                l -> new Object[]{l.getCodigo(), l.getNombre(), l.getTipo(), l.getDireccion(),
                        l.getCiudad(), l.getHorarioAtencion(), l.getCapacidadKg(), sn(l.isTieneCamaraFria())},
                (acc, ref) -> new FormularioEntidades(List.of("Código", "Nombre", "Tipo", "Dirección", "Ciudad", "Horario", "Capacidad (kg)"),
                        List.of("Cámara fría"), acc, ref), db().local());
    }

    public static JComponent transportes(Supplier<List<Transporte>> lista) {
        return conFormulario(lista,
                new String[]{"Código", "Placa", "Marca", "Modelo", "Tipo de vehículo", "Capacidad (kg)", "Frío", "Estado"},
                tObj -> new Object[]{tObj.getCodigo(), tObj.getPlaca(), tObj.getMarca(), tObj.getModelo(),
                        tObj.getTipoVehiculo(), tObj.getCapacidadKg(), sn(tObj.isTieneFrio()), tObj.getEstado()},
                (acc, ref) -> new FormularioEntidades(List.of("Código", "Placa", "Marca", "Modelo", "Tipo de vehículo", "Capacidad (kg)", "Estado"),
                        List.of("Frío"), acc, ref), db().transporte());
    }

    public static JComponent envios(Supplier<List<EnvioDetalle>> lista) {
        return conFormulario(lista,
                new String[]{"Código", "Fecha", "Cliente", "Alimento", "Cantidad (kg)", "Origen", "Destino",
                        "Conductor", "Supervisor", "Placa", "Estado", "Cadena de frío"},
                e -> new Object[]{e.getCodigo(), e.getFecha(), e.getCliente(), e.getAlimento(), e.getCantidadKg(),
                        e.getLocalOrigen(), e.getLocalDestino(), e.getConductor(), e.getSupervisor(),
                        e.getPlaca(), e.getEstado(), cadenaFrio(e)},
                (acc, ref) -> new FormularioEntidades(List.of("Código", "Fecha", "Cliente", "Alimento", "Cantidad (kg)", "Origen", "Destino",
                        "Conductor", "Supervisor", "Placa", "Estado"),
                        List.of(), acc, ref), db().envio());
    }

    private static RepositorioDB db() {
        Configuracion c = ConfiguracionFactory.get("TipoAlimento");
        return new RepositorioDB(c.getDB_Database(), c.getDB_User(), c.getDB_Password());
    }

    private static <T> JComponent conFormulario(Supplier<List<T>> lista, String[] encabezados,
            Function<T, Object[]> fila,
            BiFunction<FormularioEntidades.Acciones, Runnable, FormularioEntidades> formulario,
            RepositorioMySqlDB<?> repo) {
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int f, int c) {
                return false;
            }
        };
        Runnable refrescar = () -> modelo.setDataVector(
                lista.get().stream().map(fila).toArray(Object[][]::new), encabezados);
        refrescar.run();

        FormularioEntidades form = formulario.apply(new FormularioEntidades.Acciones() {
            public List<String> consultar(String codigo) throws Exception { return repo.buscar(codigo); }
            public void grabar(List<Object> v) throws Exception { repo.guardar(v); }
            public void actualizar(List<Object> v) throws Exception { repo.actualizar(v); }
            public void borrar(String codigo) throws Exception { repo.borrar(codigo); }
        }, refrescar);

        JTable tabla = new JTable(modelo);
        tabla.setAutoCreateRowSorter(true);
        tabla.setRowHeight(24);
        // Al hacer clic en una fila se carga en el formulario
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int f = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && f >= 0) {
                form.seleccionar(tabla.getValueAt(f, tabla.convertColumnIndexToView(0)).toString());
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, form, new JScrollPane(tabla));
        split.setDividerLocation(350);
        split.putClientProperty("refrescar", refrescar);
        return split;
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