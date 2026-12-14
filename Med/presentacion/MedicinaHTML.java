package Med.presentacion;

import Med.dominio.Medicina;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MedicinaHTML {

    public void generar(List<Medicina> lista, String rutaSalida) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("<meta charset=\"UTF-8\">\n");
        html.append("<title>Medicinas</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("<h2>Listado de Medicinas</h2>\n");
        html.append("<table border=\"1\">\n");
        html.append("<tr>");
        html.append("<th>#</th>");
        html.append("<th>Codigo</th>");
        html.append("<th>Nombre</th>");
        html.append("<th>Cantidad</th>");
        html.append("<th>Precio</th>");
        html.append("<th>Laboratorio</th>");
        html.append("</tr>\n");

        int i = 0;
        for (Medicina m : lista) {
            i++;
            html.append("<tr>");
            html.append("<td>").append(i).append("</td>");
            html.append("<td>").append(m.getCodigo()).append("</td>");
            html.append("<td>").append(m.getNombre()).append("</td>");
            html.append("<td>").append(m.getCantidad()).append("</td>");
            html.append("<td>").append(m.getPrecio()).append("</td>");
            html.append("<td>").append(m.getLaboratorio()).append("</td>");
            html.append("</tr>\n");
        }

        html.append("</table>\n");
        html.append("</body>\n");
        html.append("</html>");

        try {
            Files.writeString(Path.of(rutaSalida), html.toString(), StandardCharsets.UTF_8);
            System.out.println("HTML generado en: " + rutaSalida);
        } catch (Exception e) {
            throw new RuntimeException("Error al escribir el HTML", e);
        }
    }
}