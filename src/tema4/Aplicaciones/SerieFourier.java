/*
TecNM ITESS-TICS
Enero-Junio 2026
Cálculo integral
Docente: Francisco Javier Montecillo Puente
Tema 3. Aplicaciones, Series de Fourier
Clase abstracta para aproximación de funciones
21 de Mayo 2026
 */
package tema4.Aplicaciones;

public abstract class SerieFourier {
    protected final int N_DATOS =10;
    protected double p; //semiperiodo
    protected double a0; //coeficiente de la serie de fourier
    protected double [] an;
    protected double [] bn;
    
    public SerieFourier(){
            
        
    }

    public SerieFourier(double p, double a0, double[] an, double[] bn) {
        this.p = p;
        this.a0 = a0;
        this.an = an;
        this.bn = bn;
    }
         
    public double evaluar(double t){
        double st = a0/2;
        for(int n = 1; n <= N_DATOS; n++){
            st += (an[n-1]*Math.cos(n*Math.PI*t/p) + bn[n-1]*Math.sin(n*Math.PI*t/p) );
        }
    return st;
    }
}

