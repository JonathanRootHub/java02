package T_A.presentacion;

import T_A.dominio.Transporte;
import java.util.List;

public class TransporteConsola {

    // ATRIBUTOS

    // CONSTRUCTOR
    public TransporteConsola() {
    }

    // METODOS
    public void show(List<Transporte> lista) {
        int contador = 0;
        for (Transporte transporte : lista) {
            contador++;
            System.out.println(contador + ": - " + transporte.getCodigo()
                + " | " + transporte.getPlaca()
                + " : " + transporte.getMarca()
                + " : " + transporte.getModelo()
                + " : " + transporte.getTipoVehiculo()
                + " : " + transporte.getCapacidadKg()
                + " : " + (transporte.isTieneFrio() ? "Sí" : "No")
                + " : " + transporte.getEstado());
        }
    }
}
