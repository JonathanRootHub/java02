package T_A.infraestructura;

import T_A.dominio.TipoAlimento;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TipoAlimentoRepositorioTXT implements TipoAlimentoRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public TipoAlimentoRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<TipoAlimento> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<TipoAlimento> lista = new ArrayList<>();

            for (String fila : datos) {
                if (fila == null || fila.trim().isEmpty()) {
                    continue;
                }
                String[] campo = fila.split(";");
                String codigo = campo[0].trim();
                String nombre = campo[1].trim();
                String categoria = campo[2].trim();
                String unidadMedida = campo[3].trim();
                String proveedor = campo[4].trim();
                double precio = Double.parseDouble(campo[5].trim());
                int stockDisponible = Integer.parseInt(campo[6].trim());
                boolean requiereRefrigeracion = Boolean.parseBoolean(campo[7].trim());

                TipoAlimento alimento = new TipoAlimento(
                        codigo,
                        nombre,
                        categoria,
                        unidadMedida,
                        proveedor,
                        precio,
                        stockDisponible,
                        requiereRefrigeracion
                );
                lista.add(alimento);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}