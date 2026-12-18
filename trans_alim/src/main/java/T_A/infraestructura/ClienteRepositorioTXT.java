package T_A.infraestructura;

import T_A.dominio.Cliente;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepositorioTXT implements ClienteRepositorio {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public ClienteRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Cliente> getAll() {
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            List<Cliente> lista = new ArrayList<>();

            for (String fila : datos) {
                if (fila == null || fila.trim().isEmpty()) {
                    continue;
                }
                String[] campo = fila.split(";");
                if (campo.length < 8) {
                    throw new IllegalArgumentException("Fila incompleta (se esperaban 8 campos): " + fila);
                }
                String codigo = campo[0].trim();
                String razonSocial = campo[1].trim();
                String ruc = campo[2].trim();
                String tipoCliente = campo[3].trim();
                String telefono = campo[4].trim();
                String correo = campo[5].trim();
                String ciudad = campo[6].trim();
                boolean activo = Boolean.parseBoolean(campo[7].trim());

                Cliente cliente = new Cliente(
                        codigo,
                        razonSocial,
                        ruc,
                        tipoCliente,
                        telefono,
                        correo,
                        ciudad,
                        activo
                );
                lista.add(cliente);
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
    }
}
