package org.example;

/* public class CalculoNotas {
    public static double promedio(double[] notas) {
        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }
}
*/

// Codigo para el punto 6
public class CalculoNotas {

    public static double promedio(double[] notas) {
        // Corrección: Si es nulo o está vacío, devolvemos 0.0 y listo.
        if (notas == null || notas.length == 0) {
            return 0.0;
        }

        double suma = 0;
        for (double n : notas) {
            suma += n;
        }
        return suma / notas.length;
    }
}