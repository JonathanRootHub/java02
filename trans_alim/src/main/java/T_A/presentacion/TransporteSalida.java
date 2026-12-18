package T_A.presentacion;

import T_A.dominio.Transporte;
import java.util.List;

public class TransporteSalida {

    private final String rutaPlantilla;

    public TransporteSalida() {
        this("src/main/java/T_A/plantilla_generica.html");
    }

    public TransporteSalida(String rutaPlantilla) {
        this.rutaPlantilla = rutaPlantilla;
    }

    public void generar(List<Transporte> lista, String rutaSalida) {
        String tarjetas = PlantillaHtml.tarjeta("Registros", String.valueOf(lista.size())) +
                PlantillaHtml.tarjeta("Con frío", String.valueOf(lista.stream().filter(Transporte::isTieneFrio).count())) +
                PlantillaHtml.tarjeta("Disponibles", String.valueOf(lista.stream().filter(t -> "Disponible".equals(t.getEstado())).count())) +
                PlantillaHtml.tarjeta("Capacidad total (kg)", String.format("%.0f", lista.stream().mapToDouble(Transporte::getCapacidadKg).sum()));

        StringBuilder encabezados = new StringBuilder();
        encabezados.append(PlantillaHtml.th("#", false));
        encabezados.append(PlantillaHtml.th("Código", false));
        encabezados.append(PlantillaHtml.th("Placa", false));
        encabezados.append(PlantillaHtml.th("Marca", false));
        encabezados.append(PlantillaHtml.th("Modelo", false));
        encabezados.append(PlantillaHtml.th("Tipo de vehículo", false));
        encabezados.append(PlantillaHtml.th("Capacidad (kg)", true));
        encabezados.append(PlantillaHtml.th("Frío", false));
        encabezados.append(PlantillaHtml.th("Estado", false));

        StringBuilder filas = new StringBuilder();
        int i = 0;
        for (Transporte transporte : lista) {
            i++;
            filas.append("<tr>")
                 .append("<td>").append(i).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(transporte.getCodigo())).append("</td>")
                 .append("<td><strong>").append(PlantillaHtml.escapar(transporte.getPlaca())).append("</strong></td>")
                 .append("<td>").append(PlantillaHtml.escapar(transporte.getMarca())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(transporte.getModelo())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(transporte.getTipoVehiculo())).append("</td>")
                 .append("<td class=\"num\">").append(String.format("%.0f", transporte.getCapacidadKg())).append("</td>")
                 .append("<td>").append(PlantillaHtml.badge(transporte.isTieneFrio() ? "Sí" : "No", transporte.isTieneFrio() ? "badge-si" : "badge-no")).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(transporte.getEstado())).append("</td>")
                 .append("</tr>\n");
        }

        PlantillaHtml.generar(rutaPlantilla, rutaSalida, "Listado de Transportes (Flota)",
                tarjetas, encabezados.toString(), filas.toString());
    }
}
