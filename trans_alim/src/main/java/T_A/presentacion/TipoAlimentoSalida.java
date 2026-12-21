package T_A.presentacion;

import T_A.dominio.TipoAlimento;
import java.awt.Desktop;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TipoAlimentoSalida {

    private final String rutaPlantilla;

    public TipoAlimentoSalida() {
        this("src/main/java/T_A/recursos/plantilla.html");
    }

    public TipoAlimentoSalida(String rutaPlantilla) {
        this.rutaPlantilla = rutaPlantilla;
    }

    // Método exigido por App.java y por el polimorfismo de TipoAlimentoSalidaFactory
    public void show(List<TipoAlimento> lista) {
        generar(lista, "src/main/java/T_A/resultados/alimentos.html");
    }

    public void generar(List<TipoAlimento> lista, String rutaSalida) {
        try {
            String plantilla = Files.readString(Path.of(rutaPlantilla), StandardCharsets.UTF_8);

            int totalRegistros = lista.size();
            long conRefrigeracion = lista.stream().filter(TipoAlimento::isRequiereRefrigeracion).count();
            int stockTotal = lista.stream().mapToInt(TipoAlimento::getStockDisponible).sum();

            StringBuilder filas = new StringBuilder();
            int i = 0;
            for (TipoAlimento a : lista) {
                i++;
                boolean refri = a.isRequiereRefrigeracion();
                filas.append("<tr>")
                     .append("<td>").append(i).append("</td>")
                     .append("<td>").append(escaparHtml(a.getCodigo())).append("</td>")
                     .append("<td><strong>").append(escaparHtml(a.getNombre())).append("</strong></td>")
                     .append("<td>").append(escaparHtml(a.getCategoria())).append("</td>")
                     .append("<td>").append(escaparHtml(a.getUnidadMedida())).append("</td>")
                     .append("<td>").append(escaparHtml(a.getProveedor())).append("</td>")
                     .append("<td class=\"num\">$").append(String.format("%.2f", a.getPrecio())).append("</td>")
                     .append("<td class=\"num\">").append(a.getStockDisponible()).append("</td>")
                     .append("<td><span class=\"badge ")
                     .append(refri ? "badge-si" : "badge-no")
                     .append("\">")
                     .append(refri ? "Sí" : "No")
                     .append("</span></td>")
                     .append("</tr>\n");
            }

            String htmlFinal = plantilla
                    .replace("{{TOTAL_REGISTROS}}", String.valueOf(totalRegistros))
                    .replace("{{STOCK_TOTAL}}", String.valueOf(stockTotal))
                    .replace("{{CON_REFRIGERACION}}", String.valueOf(conRefrigeracion))
                    .replace("{{FILAS_TABLA}}", filas.toString());

            Path salida = Path.of(rutaSalida);
            if (salida.getParent() != null) {
                Files.createDirectories(salida.getParent());
            }
            Files.writeString(salida, htmlFinal, StandardCharsets.UTF_8);
            System.out.println("HTML generado en: " + salida.toAbsolutePath());

            abrirEnNavegador(salida);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el HTML desde la plantilla", e);
        }
    }

    private String escaparHtml(String valor) {
        if (valor == null) {
            return "";
        }
        return valor
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    private void abrirEnNavegador(Path archivo) {
        Path rutaAbsoluta = archivo.toAbsolutePath();
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(rutaAbsoluta.toUri());
                return;
            }
        } catch (Exception ignored) {
        }

        try {
            new ProcessBuilder("cmd", "/c", "start", "", rutaAbsoluta.toString()).start();
        } catch (Exception e) {
            System.out.println("No se pudo abrir automáticamente: " + e.getMessage());
        }
    }
}