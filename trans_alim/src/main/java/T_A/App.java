// T_A/App.java
package T_A;

import T_A.aplicacion.*;
import T_A.dominio.Configuracion;
import T_A.presentacion.TipoAlimentoVentana;
import java.util.*;

public class App {
    // Atributos
    private static final String BASE = ConfiguracionFactory.RUTA_BASE;

    // Constructor

    // Métodos
    public static void main(String[] args) {
        Map<String, Configuracion> configs = ConfiguracionFactory.getAll();
        if (args.length > 0) {
            if (args[0].equalsIgnoreCase("Todas")) abrirTodas(configs);
            else ejecutarNombre(args[0], configs, null);
            return;
        }
        try (Scanner sc = new Scanner(System.in)) {
            List<String> keys = new ArrayList<>(configs.keySet());
            int todas = keys.size() + 1;
            while (true) {
                System.out.println("\n=== TRANSPORTE DE ALIMENTOS ===");
                for (int i = 0; i < keys.size(); i++) System.out.println((i + 1) + ". " + keys.get(i));
                System.out.println(todas + ". TODAS en una ventana\n0. Salir\nElige una opción: ");
                String op = sc.nextLine().trim();
                if (op.equals("0")) break;
                try {
                    int n = Integer.parseInt(op);
                    if (n == todas) abrirTodas(configs);
                    else ejecutarNombre(keys.get(n - 1), configs, null);
                } catch (RuntimeException e) {
                    System.out.println("Opción no válida.");
                }
            }
        }
    }

    private static void abrirTodas(Map<String, Configuracion> configs) {
        TipoAlimentoVentana v = new TipoAlimentoVentana("Transporte de alimentos", 1150, 600);
        configs.keySet().forEach(k -> ejecutarNombre(k, configs, v));
        v.mostrar();
    }

    private static void ejecutarNombre(String ent, Map<String, Configuracion> configs, TipoAlimentoVentana v) {
        String key = configs.keySet().stream().filter(k -> k.equalsIgnoreCase(ent)).findFirst().orElse(null);
        if (key == null) { System.out.println("Entidad desconocida: " + ent); return; }
        RegistroEntidades.ejecutar(key, configs.get(key), configs, BASE, v);
    }
}	