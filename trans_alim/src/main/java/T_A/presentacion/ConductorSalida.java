package T_A.presentacion;

import T_A.dominio.Conductor;
import java.util.List;

public class ConductorSalida {

    private final String rutaPlantilla;

    public ConductorSalida() {
        this("src/main/java/T_A/plantilla_generica.html");
    }

    public ConductorSalida(String rutaPlantilla) {
        this.rutaPlantilla = rutaPlantilla;
    }

    public void generar(List<Conductor> lista, String rutaSalida) {
        String tarjetas = PlantillaHtml.tarjeta("Registros", String.valueOf(lista.size())) +
                PlantillaHtml.tarjeta("Disponibles", String.valueOf(lista.stream().filter(Conductor::isDisponible).count())) +
                PlantillaHtml.tarjeta("Experiencia prom. (años)", String.format("%.1f", lista.stream().mapToInt(Conductor::getAniosExperiencia).average().orElse(0)));

        StringBuilder encabezados = new StringBuilder();
        encabezados.append(PlantillaHtml.th("#", false));
        encabezados.append(PlantillaHtml.th("Código", false));
        encabezados.append(PlantillaHtml.th("Nombre", false));
        encabezados.append(PlantillaHtml.th("Cédula", false));
        encabezados.append(PlantillaHtml.th("Teléfono", false));
        encabezados.append(PlantillaHtml.th("Licencia", false));
        encabezados.append(PlantillaHtml.th("Años exp.", true));
        encabezados.append(PlantillaHtml.th("Supervisor", false));
        encabezados.append(PlantillaHtml.th("Disponible", false));

        StringBuilder filas = new StringBuilder();
        int i = 0;
        for (Conductor conductor : lista) {
            i++;
            filas.append("<tr>")
                 .append("<td>").append(i).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(conductor.getCodigo())).append("</td>")
                 .append("<td><strong>").append(PlantillaHtml.escapar(conductor.getNombre())).append("</strong></td>")
                 .append("<td>").append(PlantillaHtml.escapar(conductor.getCedula())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(conductor.getTelefono())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(conductor.getTipoLicencia())).append("</td>")
                 .append("<td class=\"num\">").append(conductor.getAniosExperiencia()).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(conductor.getCodigoSupervisor())).append("</td>")
                 .append("<td>").append(PlantillaHtml.badge(conductor.isDisponible() ? "Sí" : "No", conductor.isDisponible() ? "badge-ok" : "badge-no")).append("</td>")
                 .append("</tr>\n");
        }

        PlantillaHtml.generar(rutaPlantilla, rutaSalida, "Listado de Conductores",
                tarjetas, encabezados.toString(), filas.toString());
    }
}
