package T_A;

import T_A.aplicacion.*;
import T_A.dominio.Configuracion;
import T_A.presentacion.TipoAlimentoVentana;
import java.util.*;

public class App {
    public static void main(String[] args) {
        Map<String, Configuracion> todas = ConfiguracionFactory.getAll();
        List<String> keys = new ArrayList<>(todas.keySet());
        if (args != null && args.length > 0 && !args[0].isBlank()) {
            Configuracion cfg = ConfiguracionFactory.get(args);
            RegistroEntidades.ejecutar(cfg.getEntidad(), cfg, todas, ConfiguracionFactory.RUTA_BASE, null);
            return;
        }
        Scanner sc = new Scanner(System.in);
        while (true) {
            for (int i = 0; i < keys.size(); i++)
                System.out.println((i + 1) + ". " + keys.get(i));
            int general = keys.size() + 1;
            System.out.println(general + ". Ventana general");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            int op = sc.hasNextInt() ? sc.nextInt() : 0;
            if (op == 0) break;
            if (op == general) {
                TipoAlimentoVentana ventana = new TipoAlimentoVentana("Transporte de alimentos", 1200, 600);
                todas.values().forEach(c -> RegistroEntidades.ejecutar(
                        c.getEntidad(), c, todas, ConfiguracionFactory.RUTA_BASE, ventana));
                ventana.mostrar();
                continue;
            }
            String sel = keys.get(Math.min(Math.max(op - 1, 0), keys.size() - 1));
            Configuracion cfg = todas.get(sel);
            RegistroEntidades.ejecutar(cfg.getEntidad(), cfg, todas, ConfiguracionFactory.RUTA_BASE, null);
        }
    }
}