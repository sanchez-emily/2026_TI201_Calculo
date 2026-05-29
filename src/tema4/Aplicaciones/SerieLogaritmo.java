package tema4.Aplicaciones;

public class SerieLogaritmo extends SerieTaylor {

    public SerieLogaritmo() {
        // Coeficientes para ln(1+x) iniciando en n=0 (0.0 porque el término independiente es 0)
        // Seguido por: 1, -1/2, 1/3, -1/4, 1/5, etc.
        super(new double[]{
            0.0,                       // n = 0
            1.0,                       // n = 1
            -1.0 / 2.0,                // n = 2
            1.0 / 3.0,                 // n = 3
            -1.0 / 4.0,                // n = 4
            1.0 / 5.0,                 // n = 5
            -1.0 / 6.0,                // n = 6
            1.0 / 7.0,                 // n = 7
            -1.0 / 8.0,                // n = 8
            -1.0 / 9.0                 // n = 9
        });
    }
}