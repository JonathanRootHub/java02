package T_A.presentacion;

import T_A.dominio.Local;
import java.util.List;

public class LocalConsola {

    // ATRIBUTOS

    // CONSTRUCTOR
    public LocalConsola() {
    }

    // METODOS
    public void show(List<Local> lista) {
        int contador = 0;
        for (Local local : lista) {
            contador++;
            System.out.println(contador + ": - " + local.getCodigo()
                + " | " + local.getNombre()
                + " : " + local.getTipo()
                + " : " + local.getDireccion()
                + " : " + local.getCiudad()
                + " : " + local.getHorarioAtencion()
                + " : " + local.getCapacidadKg()
                + " : " + (local.isTieneCamaraFria() ? "Sí" : "No"));
        }
    }
}
