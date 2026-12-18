package T_A.presentacion;

import T_A.dominio.Cliente;
import java.util.List;

public class ClienteConsola {

    // ATRIBUTOS

    // CONSTRUCTOR
    public ClienteConsola() {
    }

    // METODOS
    public void show(List<Cliente> lista) {
        int contador = 0;
        for (Cliente cliente : lista) {
            contador++;
            System.out.println(contador + ": - " + cliente.getCodigo()
                + " | " + cliente.getRazonSocial()
                + " : " + cliente.getRuc()
                + " : " + cliente.getTipoCliente()
                + " : " + cliente.getTelefono()
                + " : " + cliente.getCorreo()
                + " : " + cliente.getCiudad()
                + " : " + (cliente.isActivo() ? "Sí" : "No"));
        }
    }
}
