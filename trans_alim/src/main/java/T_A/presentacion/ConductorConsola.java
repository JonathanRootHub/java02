package T_A.presentacion;

import T_A.dominio.Conductor;
import java.util.List;

public class ConductorConsola {

    // ATRIBUTOS

    // CONSTRUCTOR
    public ConductorConsola() {
    }

    // METODOS
    public void show(List<Conductor> lista) {
        int contador = 0;
        for (Conductor conductor : lista) {
            contador++;
            System.out.println(contador + ": - " + conductor.getCodigo()
                + " | " + conductor.getNombre()
                + " : " + conductor.getCedula()
                + " : " + conductor.getTelefono()
                + " : " + conductor.getTipoLicencia()
                + " : " + conductor.getAniosExperiencia()
                + " : " + conductor.getCodigoSupervisor()
                + " : " + (conductor.isDisponible() ? "Sí" : "No"));
        }
    }
}
