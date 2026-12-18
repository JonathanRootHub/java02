package T_A.aplicacion;

import T_A.dominio.Cliente;
import T_A.dominio.Conductor;
import T_A.dominio.Envio;
import T_A.dominio.Local;
import T_A.dominio.SupervisorLogistica;
import T_A.dominio.TipoAlimento;
import T_A.dominio.Transporte;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnvioDetalleFactory {

    // METODOS
    public static List<EnvioDetalle> get(
            List<Envio> envios,
            List<Cliente> clientes,
            List<Conductor> conductores,
            List<SupervisorLogistica> supervisores,
            List<Transporte> transportes,
            List<TipoAlimento> alimentos,
            List<Local> locales
    ) {
        Map<String, Cliente> mapaClientes = new HashMap<>();
        for (Cliente c : clientes) mapaClientes.put(c.getCodigo(), c);

        Map<String, Conductor> mapaConductores = new HashMap<>();
        for (Conductor c : conductores) mapaConductores.put(c.getCodigo(), c);

        Map<String, SupervisorLogistica> mapaSupervisores = new HashMap<>();
        for (SupervisorLogistica s : supervisores) mapaSupervisores.put(s.getCodigo(), s);

        Map<String, Transporte> mapaTransportes = new HashMap<>();
        for (Transporte t : transportes) mapaTransportes.put(t.getCodigo(), t);

        Map<String, TipoAlimento> mapaAlimentos = new HashMap<>();
        for (TipoAlimento a : alimentos) mapaAlimentos.put(a.getCodigo(), a);

        Map<String, Local> mapaLocales = new HashMap<>();
        for (Local l : locales) mapaLocales.put(l.getCodigo(), l);

        List<EnvioDetalle> lista = new ArrayList<>();
        for (Envio e : envios) {
            Cliente cliente = mapaClientes.get(e.getCodigoCliente());
            Conductor conductor = mapaConductores.get(e.getCodigoConductor());
            SupervisorLogistica supervisor = mapaSupervisores.get(e.getCodigoSupervisor());
            Transporte transporte = mapaTransportes.get(e.getCodigoTransporte());
            TipoAlimento alimento = mapaAlimentos.get(e.getCodigoTipoAlimento());
            Local origen = mapaLocales.get(e.getCodigoLocalOrigen());
            Local destino = mapaLocales.get(e.getCodigoLocalDestino());

            lista.add(new EnvioDetalle(
                    e.getCodigo(),
                    e.getFecha(),
                    cliente != null ? cliente.getRazonSocial() : noExiste(e.getCodigoCliente()),
                    conductor != null ? conductor.getNombre() : noExiste(e.getCodigoConductor()),
                    supervisor != null ? supervisor.getNombre() : noExiste(e.getCodigoSupervisor()),
                    transporte != null ? transporte.getPlaca() : noExiste(e.getCodigoTransporte()),
                    alimento != null ? alimento.getNombre() : noExiste(e.getCodigoTipoAlimento()),
                    origen != null ? origen.getNombre() : noExiste(e.getCodigoLocalOrigen()),
                    destino != null ? destino.getNombre() : noExiste(e.getCodigoLocalDestino()),
                    e.getCantidadKg(),
                    e.getEstado(),
                    alimento != null && alimento.isRequiereRefrigeracion(),
                    transporte != null && transporte.isTieneFrio()
            ));
        }
        return lista;
    }

    // Si un código del envío no existe en su archivo, se avisa en vez de fallar
    private static String noExiste(String codigo) {
        return "(no existe: " + codigo + ")";
    }
}
