package T_A.presentacion;

import T_A.dominio.SupervisorLogistica;
import java.util.List;

public class SupervisorLogisticaSalida {

    private final String rutaPlantilla;

    public SupervisorLogisticaSalida() {
        this("src/main/java/T_A/plantilla_generica.html");
    }

    public SupervisorLogisticaSalida(String rutaPlantilla) {
        this.rutaPlantilla = rutaPlantilla;
    }

    public void generar(List<SupervisorLogistica> lista, String rutaSalida) {
        String tarjetas = PlantillaHtml.tarjeta("Registros", String.valueOf(lista.size())) +
                PlantillaHtml.tarjeta("Activos", String.valueOf(lista.stream().filter(SupervisorLogistica::isActivo).count()));

        StringBuilder encabezados = new StringBuilder();
        encabezados.append(PlantillaHtml.th("#", false));
        encabezados.append(PlantillaHtml.th("Código", false));
        encabezados.append(PlantillaHtml.th("Nombre", false));
        encabezados.append(PlantillaHtml.th("Cédula", false));
        encabezados.append(PlantillaHtml.th("Teléfono", false));
        encabezados.append(PlantillaHtml.th("Correo", false));
        encabezados.append(PlantillaHtml.th("Zona asignada", false));
        encabezados.append(PlantillaHtml.th("Turno", false));
        encabezados.append(PlantillaHtml.th("Activo", false));

        StringBuilder filas = new StringBuilder();
        int i = 0;
        for (SupervisorLogistica supervisorLogistica : lista) {
            i++;
            filas.append("<tr>")
                 .append("<td>").append(i).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(supervisorLogistica.getCodigo())).append("</td>")
                 .append("<td><strong>").append(PlantillaHtml.escapar(supervisorLogistica.getNombre())).append("</strong></td>")
                 .append("<td>").append(PlantillaHtml.escapar(supervisorLogistica.getCedula())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(supervisorLogistica.getTelefono())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(supervisorLogistica.getCorreo())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(supervisorLogistica.getZonaAsignada())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(supervisorLogistica.getTurno())).append("</td>")
                 .append("<td>").append(PlantillaHtml.badge(supervisorLogistica.isActivo() ? "Sí" : "No", supervisorLogistica.isActivo() ? "badge-ok" : "badge-no")).append("</td>")
                 .append("</tr>\n");
        }

        PlantillaHtml.generar(rutaPlantilla, rutaSalida, "Listado de Supervisores de Logística",
                tarjetas, encabezados.toString(), filas.toString());
    }
}
