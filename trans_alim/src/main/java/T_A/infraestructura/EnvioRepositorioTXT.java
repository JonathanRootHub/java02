package T_A.infraestructura;

import T_A.dominio.Envio;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EnvioRepositorioTXT implements EnvioRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public EnvioRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Envio> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Envio> lista = new ArrayList<>();

            for (String fila : datos) {
                if (fila == null || fila.trim().isEmpty()) {
                    continue;
                }
                String[] campo = fila.split(";");
                if (campo.length < 11) {
                    throw new IllegalArgumentException("Fila incompleta (se esperaban 11 campos): " + fila);
                }
                String codigo = campo[0].trim();
                String fecha = campo[1].trim();
                String codigoCliente = campo[2].trim();
                String codigoConductor = campo[3].trim();
                String codigoSupervisor = campo[4].trim();
                String codigoTransporte = campo[5].trim();
                String codigoTipoAlimento = campo[6].trim();
                String codigoLocalOrigen = campo[7].trim();
                String codigoLocalDestino = campo[8].trim();
                double cantidadKg = Double.parseDouble(campo[9].trim());
                String estado = campo[10].trim();

                Envio envio = new Envio(
                        codigo,
                        fecha,
                        codigoCliente,
                        codigoConductor,
                        codigoSupervisor,
                        codigoTransporte,
                        codigoTipoAlimento,
                        codigoLocalOrigen,
                        codigoLocalDestino,
                        cantidadKg,
                        estado
                );
                lista.add(envio);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
