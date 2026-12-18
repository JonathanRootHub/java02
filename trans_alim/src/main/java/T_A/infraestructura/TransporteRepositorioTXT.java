package T_A.infraestructura;

import T_A.dominio.Transporte;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TransporteRepositorioTXT implements TransporteRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public TransporteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Transporte> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Transporte> lista = new ArrayList<>();

            for (String fila : datos) {
                if (fila == null || fila.trim().isEmpty()) {
                    continue;
                }
                String[] campo = fila.split(";");
                if (campo.length < 8) {
                    throw new IllegalArgumentException("Fila incompleta (se esperaban 8 campos): " + fila);
                }
                String codigo = campo[0].trim();
                String placa = campo[1].trim();
                String marca = campo[2].trim();
                String modelo = campo[3].trim();
                String tipoVehiculo = campo[4].trim();
                double capacidadKg = Double.parseDouble(campo[5].trim());
                boolean tieneFrio = Boolean.parseBoolean(campo[6].trim());
                String estado = campo[7].trim();

                Transporte transporte = new Transporte(
                        codigo,
                        placa,
                        marca,
                        modelo,
                        tipoVehiculo,
                        capacidadKg,
                        tieneFrio,
                        estado
                );
                lista.add(transporte);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
