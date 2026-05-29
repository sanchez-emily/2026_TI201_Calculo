package tema4.Aplicaciones;

public class SerieExponencial extends SerieTaylor {

    public SerieExponencial() {
        // Coeficientes: 1/0!, 1/1!, 1/2!, 1/3!, 1/4!, 1/5!, etc.
        super(new double[]{
            1.0,                       // n = 0
            1.0,                       // n = 1
            1.0 / 2.0,                 // n = 2
            1.0 / 6.0,                 // n = 3
            1.0 / 24.0,                // n = 4
            1.0 / 120.0,               // n = 5
            1.0 / 720.0,               // n = 6
            1.0 / 5040.0,              // n = 7
            1.0 / 40320.0,             // n = 8
            1.0 / 362880.0             // n = 9
        });
    }
}