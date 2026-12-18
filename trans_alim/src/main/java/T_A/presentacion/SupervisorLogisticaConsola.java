package T_A.presentacion;

import T_A.dominio.SupervisorLogistica;
import java.util.List;

public class SupervisorLogisticaConsola {

    // ATRIBUTOS

    // CONSTRUCTOR
    public SupervisorLogisticaConsola() {
    }

    // METODOS
    public void show(List<SupervisorLogistica> lista) {
        int contador = 0;
        for (SupervisorLogistica supervisorLogistica : lista) {
            contador++;
            System.out.println(contador + ": - " + supervisorLogistica.getCodigo()
                + " | " + supervisorLogistica.getNombre()
                + " : " + supervisorLogistica.getCedula()
                + " : " + supervisorLogistica.getTelefono()
                + " : " + supervisorLogistica.getCorreo()
                + " : " + supervisorLogistica.getZonaAsignada()
                + " : " + supervisorLogistica.getTurno()
                + " : " + (supervisorLogistica.isActivo() ? "Sí" : "No"));
        }
    }
}
