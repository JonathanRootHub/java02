package T_A.presentacion;

import T_A.aplicacion.EnvioDetalle;
import java.util.List;

public class EnvioSalida {

    private final String rutaPlantilla;

    public EnvioSalida() {
        this("src/main/java/T_A/plantilla_generica.html");
    }

    public EnvioSalida(String rutaPlantilla) {
        this.rutaPlantilla = rutaPlantilla;
    }

    public void generar(List<EnvioDetalle> lista, String rutaSalida) {
        long entregados = lista.stream().filter(e -> "Entregado".equals(e.getEstado())).count();
        long alertasFrio = lista.stream().filter(e -> !e.isCadenaFrioOk()).count();
        double kgTotal = lista.stream().mapToDouble(EnvioDetalle::getCantidadKg).sum();

        String tarjetas = PlantillaHtml.tarjeta("Envíos", String.valueOf(lista.size())) +
                PlantillaHtml.tarjeta("Entregados", String.valueOf(entregados)) +
                PlantillaHtml.tarjeta("Kg transportados", String.format("%.0f", kgTotal)) +
                PlantillaHtml.tarjeta("Alertas de frío", String.valueOf(alertasFrio));

        StringBuilder encabezados = new StringBuilder();
        encabezados.append(PlantillaHtml.th("#", false));
        encabezados.append(PlantillaHtml.th("Código", false));
        encabezados.append(PlantillaHtml.th("Fecha", false));
        encabezados.append(PlantillaHtml.th("Cliente", false));
        encabezados.append(PlantillaHtml.th("Alimento", false));
        encabezados.append(PlantillaHtml.th("Cantidad (kg)", true));
        encabezados.append(PlantillaHtml.th("Origen", false));
        encabezados.append(PlantillaHtml.th("Destino", false));
        encabezados.append(PlantillaHtml.th("Conductor", false));
        encabezados.append(PlantillaHtml.th("Supervisor", false));
        encabezados.append(PlantillaHtml.th("Placa", false));
        encabezados.append(PlantillaHtml.th("Estado", false));
        encabezados.append(PlantillaHtml.th("Cadena de frío", false));

        StringBuilder filas = new StringBuilder();
        int i = 0;
        for (EnvioDetalle e : lista) {
            i++;
            filas.append("<tr>")
                 .append("<td>").append(i).append("</td>")
                 .append("<td><strong>").append(PlantillaHtml.escapar(e.getCodigo())).append("</strong></td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getFecha())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getCliente())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getAlimento())).append("</td>")
                 .append("<td class=\"num\">").append(String.format("%.0f", e.getCantidadKg())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getLocalOrigen())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getLocalDestino())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getConductor())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getSupervisor())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(e.getPlaca())).append("</td>")
                 .append("<td>").append(PlantillaHtml.badge(e.getEstado(), claseEstado(e.getEstado()))).append("</td>")
                 .append("<td>").append(celdaFrio(e)).append("</td>")
                 .append("</tr>\n");
        }

        PlantillaHtml.generar(rutaPlantilla, rutaSalida, "Listado de Envíos",
                tarjetas, encabezados.toString(), filas.toString());
    }

    private String claseEstado(String estado) {
        return switch (estado) {
            case "Entregado" -> "badge-ok";
            case "En ruta", "Aprobado" -> "badge-info";
            case "Pendiente" -> "badge-warn";
            default -> "badge-no";
        };
    }

    private String celdaFrio(EnvioDetalle e) {
        if (!e.isAlimentoRequiereFrio()) {
            return PlantillaHtml.badge("No aplica", "badge-no");
        }
        return e.isTransporteTieneFrio()
                ? PlantillaHtml.badge("OK", "badge-ok")
                : PlantillaHtml.badge("Revisar", "badge-alerta");
    }
}
