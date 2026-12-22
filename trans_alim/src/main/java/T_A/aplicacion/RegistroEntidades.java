package T_A.aplicacion;

import java.util.function.Supplier;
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
            Function<Supplier<List<T>>, JComponent> panel) {}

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
            ventanaTodas.agregar(c.getEntidad(), item.panel.apply(() -> item.leer.apply(c, all)));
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
            v.agregar(c.getEntidad(), item.panel.apply(() -> item.leer.apply(c, all)));
            v.mostrar();
        }
    }

    private static Map<String, Item<?>> build() {
        Map<String, Item<?>> m = new LinkedHashMap<>();

        m.put("TipoAlimento", new Item<>(
                (c, all) -> TipoAlimentoRepositorioFactory.cargar(c),
                new TipoAlimentoConsola()::show,
                p -> new TipoAlimentoSalida(p)::generar,
                TipoAlimentoTabla::tipoAlimento));

        m.put("SupervisorLogistica", new Item<>(
                (c, all) -> SupervisorLogisticaRepositorioFactory.cargar(c),
                new SupervisorLogisticaConsola()::show,
                p -> new SupervisorLogisticaSalida(p)::generar,
                TipoAlimentoTabla::supervisores));

        m.put("Conductor", new Item<>(
                (c, all) -> ConductorRepositorioFactory.cargar(c),
                new ConductorConsola()::show,
                p -> new ConductorSalida(p)::generar,
                TipoAlimentoTabla::conductores));

        m.put("Cliente", new Item<>(
                (c, all) -> ClienteRepositorioFactory.cargar(c),
                new ClienteConsola()::show,
                p -> new ClienteSalida(p)::generar,
                TipoAlimentoTabla::clientes));

        m.put("Local", new Item<>(
                (c, all) -> LocalRepositorioFactory.cargar(c),
                new LocalConsola()::show,
                p -> new LocalSalida(p)::generar,
                TipoAlimentoTabla::locales));

        m.put("Transporte", new Item<>(
                (c, all) -> TransporteRepositorioFactory.cargar(c),
                new TransporteConsola()::show,
                p -> new TransporteSalida(p)::generar,
                TipoAlimentoTabla::transportes));

        m.put("Envio", new Item<>(
                (c, all) -> EnvioDetalleFactory.get(
                        EnvioRepositorioFactory.cargar(c),
                        ClienteRepositorioFactory.cargar(all.get("Cliente")),
                        ConductorRepositorioFactory.cargar(all.get("Conductor")),
                        SupervisorLogisticaRepositorioFactory.cargar(all.get("SupervisorLogistica")),
                        TransporteRepositorioFactory.cargar(all.get("Transporte")),
                        TipoAlimentoRepositorioFactory.cargar(all.get("TipoAlimento")),
                        LocalRepositorioFactory.cargar(all.get("Local"))),
                new EnvioConsola()::show,
                p -> new EnvioSalida(p)::generar,
                TipoAlimentoTabla::envios));

        return m;
    }
}
