package T_A.infraestructura;

import T_A.dominio.Local;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LocalRepositorioTXT implements LocalRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public LocalRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Local> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Local> lista = new ArrayList<>();

            for (String fila : datos) {
                if (fila == null || fila.trim().isEmpty()) {
                    continue;
                }
                String[] campo = fila.split(";");
                if (campo.length < 8) {
                    throw new IllegalArgumentException("Fila incompleta (se esperaban 8 campos): " + fila);
                }
                String codigo = campo[0].trim();
                String nombre = campo[1].trim();
                String tipo = campo[2].trim();
                String direccion = campo[3].trim();
                String ciudad = campo[4].trim();
                String horarioAtencion = campo[5].trim();
                int capacidadKg = Integer.parseInt(campo[6].trim());
                boolean tieneCamaraFria = Boolean.parseBoolean(campo[7].trim());

                Local local = new Local(
                        codigo,
                        nombre,
                        tipo,
                        direccion,
                        ciudad,
                        horarioAtencion,
                        capacidadKg,
                        tieneCamaraFria
                );
                lista.add(local);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
