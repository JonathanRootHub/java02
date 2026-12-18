package T_A.infraestructura;

import T_A.dominio.SupervisorLogistica;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SupervisorLogisticaRepositorioTXT implements SupervisorLogisticaRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public SupervisorLogisticaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<SupervisorLogistica> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<SupervisorLogistica> lista = new ArrayList<>();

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
                String correo = campo[4].trim();
                String zonaAsignada = campo[5].trim();
                String turno = campo[6].trim();
                boolean activo = Boolean.parseBoolean(campo[7].trim());

                SupervisorLogistica supervisorLogistica = new SupervisorLogistica(
                        codigo,
                        nombre,
                        cedula,
                        telefono,
                        correo,
                        zonaAsignada,
                        turno,
                        activo
                );
                lista.add(supervisorLogistica);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
