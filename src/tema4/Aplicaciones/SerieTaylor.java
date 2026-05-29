/*
TecNM ITESS-TICS
Enero-Junio 2026
Cálculo integral
Docente: Francisco Javier Montecillo Puente
Tema 4. Aproximación de funciones por Series de Taylor y Maclaurin
 */
package tema4.Aplicaciones;

public abstract class SerieTaylor {
    protected final int N_TERMINOS = 10;
    protected double[] coeficientes; // Guarda el valor de f^(n)(0) / n!

    public SerieTaylor() {
    }

    public SerieTaylor(double[] coeficientes) {
        this.coeficientes = coeficientes;
    }

    // Evalúa sumando cada potencia x^n multiplicada por su coeficiente
    public double evaluar(double x) {
        double suma = 0.0;
        for (int n = 0; n < N_TERMINOS; n++) {
            suma += coeficientes[n] * Math.pow(x, n);
        }
        return suma;
    }
}
