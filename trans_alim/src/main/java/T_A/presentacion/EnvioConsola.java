package T_A.presentacion;

import T_A.aplicacion.EnvioDetalle;
import java.util.List;

public class EnvioConsola {

    // ATRIBUTOS

    // CONSTRUCTOR
    public EnvioConsola() {
    }

    // METODOS
    public void show(List<EnvioDetalle> lista) {
        int contador = 0;
        for (EnvioDetalle envio : lista) {
            contador++;
            System.out.println(contador + ": - " + envio.getCodigo() + " | " + envio.getFecha()
                    + " : Cliente=" + envio.getCliente()
                    + " : " + envio.getAlimento() + " (" + envio.getCantidadKg() + " kg)"
                    + " : " + envio.getLocalOrigen() + " -> " + envio.getLocalDestino()
                    + " : Conductor=" + envio.getConductor()
                    + " : Supervisor=" + envio.getSupervisor()
                    + " : Placa=" + envio.getPlaca()
                    + " : Estado=" + envio.getEstado()
                    + (envio.isCadenaFrioOk() ? "" : " : [!] ALERTA: el alimento requiere frío y el transporte no tiene"));
        }
    }
}
