package T_A.aplicacion;

import T_A.dominio.*;
import T_A.infraestructura.*;
import T_A.presentacion.*;
import java.util.*;
import java.util.function.*;
import javax.swing.JComponent;
import T_A.infraestructura.RepositorioDB;
import T_A.infraestructura.RepositorioMySqlDB;

public class RegistroEntidades {

    // Atributos
    private record Item<T>(
            BiFunction<Configuracion, Map<String, Configuracion>, List<T>> leer,
            Consumer<List<T>> consola,
            Function<String, BiConsumer<List<T>, String>> html,
            Function<List<T>, JComponent> panel) {}

    private static final Map<String, Item<?>> ITEMS = build();

    // Constructor
    private RegistroEntidades() {}

    // Métodos
    @SuppressWarnings("unchecked")
    public static <T> void ejecutar(String nombre, Configuracion c, Map<String, Configuracion> all,
                                    String base, TipoAlimentoVentana ventanaTodas) {
        Item<T> item = (Item<T>) ITEMS.get(nombre);
        if (item == null) {
            System.out.println("La entidad " + nombre + " no está implementada.");
            return;
        }

        List<T> datos = item.leer.apply(c, all);
        if (ventanaTodas != null) {
            ventanaTodas.agregar(c.getEntidad(), item.panel.apply(datos));
            return;
        }

        System.out.println("\n--- " + c.getEntidad() + " ---");
        item.consola.accept(datos);

        String salida = c.getTipoSalida();
        if ("HTML".equalsIgnoreCase(salida) || "AMBOS".equalsIgnoreCase(salida)) {
            item.html.apply(base + c.getNombrePlantillaHTML()).accept(datos, base + c.getNombreArchivoHTML());
        }
        if ("VENTANA".equalsIgnoreCase(salida) || "AMBOS".equalsIgnoreCase(salida)) {
            TipoAlimentoVentana v = new TipoAlimentoVentana(c.getEntidad(), 1000, 500);
            v.agregar(c.getEntidad(), item.panel.apply(datos));
            v.mostrar();
        }
    }

    private static Map<String, Item<?>> build() {
        Map<String, Item<?>> m = new LinkedHashMap<>();

        m.put("TipoAlimento", new Item<>(
                (c, all) -> leerTipoAlimento(c),
                new TipoAlimentoConsola()::show,
                p -> new TipoAlimentoSalida(p)::generar,
                TipoAlimentoTabla::tipoAlimento));

        m.put("SupervisorLogistica", new Item<>(
                (c, all) -> leerSupervisorLogistica(c),
                new SupervisorLogisticaConsola()::show,
                p -> new SupervisorLogisticaSalida(p)::generar,
                TipoAlimentoTabla::supervisores));

        m.put("Conductor", new Item<>(
                (c, all) -> leerConductor(c),
                new ConductorConsola()::show,
                p -> new ConductorSalida(p)::generar,
                TipoAlimentoTabla::conductores));

        m.put("Cliente", new Item<>(
                (c, all) -> leerCliente(c),
                new ClienteConsola()::show,
                p -> new ClienteSalida(p)::generar,
                TipoAlimentoTabla::clientes));

        m.put("Local", new Item<>(
                (c, all) -> leerLocal(c),
                new LocalConsola()::show,
                p -> new LocalSalida(p)::generar,
                TipoAlimentoTabla::locales));

        m.put("Transporte", new Item<>(
                (c, all) -> leerTransporte(c),
                new TransporteConsola()::show,
                p -> new TransporteSalida(p)::generar,
                TipoAlimentoTabla::transportes));

        m.put("Envio", new Item<>(
                (c, all) -> EnvioDetalleFactory.get(
                        leerEnvio(c),
                        leerCliente(all.get("Cliente")),
                        leerConductor(all.get("Conductor")),
                        leerSupervisorLogistica(all.get("SupervisorLogistica")),
                        leerTransporte(all.get("Transporte")),
                        leerTipoAlimento(all.get("TipoAlimento")),
                        leerLocal(all.get("Local"))),
                new EnvioConsola()::show,
                p -> new EnvioSalida(p)::generar,
                TipoAlimentoTabla::envios));

        return m;
    }

    // ---------- Helpers DB vs Archivo ----------

    private static boolean esDB(Configuracion c) {
        String t = c.getTipoEntrada();
        return "DB".equalsIgnoreCase(t) || "MYSQL".equalsIgnoreCase(t);
    }

    private static RepositorioDB db(Configuracion c) {
        return new RepositorioDB(c.getDB_Database(), c.getDB_User(), c.getDB_Password());
    }

    private static List<TipoAlimento> leerTipoAlimento(Configuracion c) {
        return esDB(c)
                ? db(c).tipoAlimento().getAll()
                : TipoAlimentoRepositorioFactory.get(c).getAll();
    }

    private static List<SupervisorLogistica> leerSupervisorLogistica(Configuracion c) {
        return esDB(c)
                ? db(c).supervisorLogistica().getAll()
                : SupervisorLogisticaRepositorioFactory.get(c.getTipoEntrada(), basePath(c)).getAll();
    }

    private static List<Conductor> leerConductor(Configuracion c) {
        return esDB(c)
                ? db(c).conductor().getAll()
                : ConductorRepositorioFactory.get(c.getTipoEntrada(), basePath(c)).getAll();
    }

    private static List<Cliente> leerCliente(Configuracion c) {
        return esDB(c)
                ? db(c).cliente().getAll()
                : ClienteRepositorioFactory.get(c.getTipoEntrada(), basePath(c)).getAll();
    }

    private static List<Local> leerLocal(Configuracion c) {
        return esDB(c)
                ? db(c).local().getAll()
                : LocalRepositorioFactory.get(c.getTipoEntrada(), basePath(c)).getAll();
    }

    private static List<Transporte> leerTransporte(Configuracion c) {
        return esDB(c)
                ? db(c).transporte().getAll()
                : TransporteRepositorioFactory.get(c.getTipoEntrada(), basePath(c)).getAll();
    }

    private static List<Envio> leerEnvio(Configuracion c) {
        return esDB(c)
                ? db(c).envio().getAll()
                : EnvioRepositorioFactory.get(c.getTipoEntrada(), basePath(c)).getAll();
    }

    private static String basePath(Configuracion c) {
        return ConfiguracionFactory.RUTA_BASE + c.getNombreArchivo();
    }
}