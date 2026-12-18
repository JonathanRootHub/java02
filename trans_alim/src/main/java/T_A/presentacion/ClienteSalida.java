package T_A.presentacion;

import T_A.dominio.Cliente;
import java.util.List;

public class ClienteSalida {

    private final String rutaPlantilla;

    public ClienteSalida() {
        this("src/main/java/T_A/plantilla_generica.html");
    }

    public ClienteSalida(String rutaPlantilla) {
        this.rutaPlantilla = rutaPlantilla;
    }

    public void generar(List<Cliente> lista, String rutaSalida) {
        String tarjetas = PlantillaHtml.tarjeta("Registros", String.valueOf(lista.size())) +
                PlantillaHtml.tarjeta("Activos", String.valueOf(lista.stream().filter(Cliente::isActivo).count())) +
                PlantillaHtml.tarjeta("Empresas", String.valueOf(lista.stream().filter(c -> "Empresa".equals(c.getTipoCliente())).count()));

        StringBuilder encabezados = new StringBuilder();
        encabezados.append(PlantillaHtml.th("#", false));
        encabezados.append(PlantillaHtml.th("Código", false));
        encabezados.append(PlantillaHtml.th("Razón social / Nombre", false));
        encabezados.append(PlantillaHtml.th("RUC", false));
        encabezados.append(PlantillaHtml.th("Tipo", false));
        encabezados.append(PlantillaHtml.th("Teléfono", false));
        encabezados.append(PlantillaHtml.th("Correo", false));
        encabezados.append(PlantillaHtml.th("Ciudad", false));
        encabezados.append(PlantillaHtml.th("Activo", false));

        StringBuilder filas = new StringBuilder();
        int i = 0;
        for (Cliente cliente : lista) {
            i++;
            filas.append("<tr>")
                 .append("<td>").append(i).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(cliente.getCodigo())).append("</td>")
                 .append("<td><strong>").append(PlantillaHtml.escapar(cliente.getRazonSocial())).append("</strong></td>")
                 .append("<td>").append(PlantillaHtml.escapar(cliente.getRuc())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(cliente.getTipoCliente())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(cliente.getTelefono())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(cliente.getCorreo())).append("</td>")
                 .append("<td>").append(PlantillaHtml.escapar(cliente.getCiudad())).append("</td>")
                 .append("<td>").append(PlantillaHtml.badge(cliente.isActivo() ? "Sí" : "No", cliente.isActivo() ? "badge-ok" : "badge-no")).append("</td>")
                 .append("</tr>\n");
        }

        PlantillaHtml.generar(rutaPlantilla, rutaSalida, "Listado de Clientes",
                tarjetas, encabezados.toString(), filas.toString());
    }
}
