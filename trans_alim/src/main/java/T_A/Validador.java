package T_A;

import java.util.Objects;

// Reglas generales reutilizables para cualquier entidad del proyecto
public final class Validador {

    private Validador() {
    }

    // Revisa que un objeto (entidad, archivo, etc.) no sea nulo
    public static <T> T noNulo(T valor, String contexto) {
        if (valor == null) {
            throw new ExcepcionProyecto("No se proporcionó un valor válido para '" + contexto + "'.");
        }
        return valor;
    }

    // Revisa que un texto no esté vacío
    public static String textoNoVacio(String texto, String contexto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new ExcepcionProyecto("El dato '" + contexto + "' no puede estar vacío.");
        }
        return texto.trim();
    }

    // Revisa que un número sea estrictamente mayor que cero (ej. capacidad, distancia, monto)
    public static double mayorQueCero(double numero, String contexto) {
        if (Double.isNaN(numero) || Double.isInfinite(numero) || numero <= 0) {
            throw new ExcepcionProyecto("El valor '" + contexto + "' debe ser mayor que 0.");
        }
        return numero;
    }

    // Revisa que un número no sea negativo (ej. precio, stock, horas)
    public static double noNegativo(double numero, String contexto) {
        if (Double.isNaN(numero) || Double.isInfinite(numero) || numero < 0) {
            throw new ExcepcionProyecto("El valor '" + contexto + "' no puede ser negativo.");
        }
        return numero;
    }

    // Revisa que un número esté dentro de un rango mínimo y máximo
    public static double enRango(double numero, double minimo, double maximo, String contexto) {
        if (Double.isNaN(numero) || Double.isInfinite(numero) || numero < minimo || numero > maximo) {
            throw new ExcepcionProyecto(
                "El valor '" + contexto + "' debe estar entre " + minimo + " y " + maximo + "."
            );
        }
        return numero;
    }

    // Ejemplo de cómo agregar una regla nueva cuando lo necesites (ej. validar formato de placa o código)
    public static String cumplirPatron(String texto, String regex, String contexto) {
        String limpio = textoNoVacio(texto, contexto);
        Objects.requireNonNull(regex, "La expresión regular no puede ser nula.");
        if (!limpio.matches(regex)) {
            throw new ExcepcionProyecto("El formato de '" + contexto + "' no es válido.");
        }
        return limpio;
    }
}