package T_A.infraestructura;

import T_A.dominio.Conductor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ConductorRepositorioTXT implements ConductorRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ConductorRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Conductor> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Conductor> lista = new ArrayList<>();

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
                String cedula = campo[2].trim();
                String telefono = campo[3].trim();
                String tipoLicencia = campo[4].trim();
                int aniosExperiencia = Integer.parseInt(campo[5].trim());
                String codigoSupervisor = campo[6].trim();
                boolean disponible = Boolean.parseBoolean(campo[7].trim());

                Conductor conductor = new Conductor(
                        codigo,
                        nombre,
                        cedula,
                        telefono,
                        tipoLicencia,
                        aniosExperiencia,
                        codigoSupervisor,
                        disponible
                );
                lista.add(conductor);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
