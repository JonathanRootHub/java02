package T_A.presentacion;

import T_A.dominio.Local;
import java.util.List;

public class LocalSalida {

    private final String rutaPlantilla;

    public LocalSalida() {
        this("src/main/java/T_A/plantilla_generica.html");
    }

    public LocalSalida(String rutaPlantilla) {
        this.rutaPlantilla = rutaPlantilla;
    }

    public void generar(List<Local> lista, String rutaSalida) {
        String tarjetas = PlantillaHtml.tarjeta("Registros", String.valueOf(lista.size())) +
                PlantillaHtml.tarjeta("Con cámara fría", String.valueOf(lista.stream().filter(Local::isTieneCamaraFria).count())) +
                PlantillaHtml.tarjeta("Capacidad total (kg)", String.valueOf(lista.stream().mapToInt(Local::getCapacidadKg).sum()));

        StringBuilder encabezados = new StringBuilder();
        encabezados.append(PlantillaHtml.th("#", false));
        encabezados.append(PlantillaHtml.th("Código", false));
        encabezados.append(PlantillaHtml.th("Nombre", false));
        encabezados.append(PlantillaHtml.th("Tipo", false));
        encabezados.append(PlantillaHtml.th("Dirección", false));
        encabezados.append(PlantillaHtml.th("Ciudad", false));
        encabezados.append(PlantillaHtml.th("Horario", false));
        encabezados.append(PlantillaHtml.th("Capacidad (kg)", true));
        encabezados.append(PlantillaHtml.th("Cámara fría", false));

        StringBuilder filas = new StringBuilder();
        int i = 0;
        for (Local local : lista) {
            i++;
            filas.append("<tr>")
                 .append("<td>").append(i).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(local.getCodigo())).append("</td>")
                 .append("<td><strong>").append(PlantillaHtml.escapar(local.getNombre())).append("</strong></td>")
                 .append("<td>").append(PlantillaHtml.escapar(local.getTipo())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(local.getDireccion())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(local.getCiudad())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(local.getHorarioAtencion())).append("</td>")
                 .append("<td class=\"num\">").append(local.getCapacidadKg()).append("</td>")
                 .append("<td>").append(PlantillaHtml.badge(local.isTieneCamaraFria() ? "Sí" : "No", local.isTieneCamaraFria() ? "badge-si" : "badge-no")).append("</td>")
                 .append("</tr>\n");
        }

        PlantillaHtml.generar(rutaPlantilla, rutaSalida, "Listado de Locales (Puntos Logísticos)",
                tarjetas, encabezados.toString(), filas.toString());
    }
}
