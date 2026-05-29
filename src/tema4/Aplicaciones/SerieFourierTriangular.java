package tema4.Aplicaciones;

public class SerieFourierTriangular extends SerieFourier {

    public SerieFourierTriangular() {
        // Le pasamos al padre: p=1, a0=0, arreglo an (ceros), arreglo bn calculados
        super(
            1.0,
            0.0,
            new double[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            new double[]{
                2/Math.PI,          // n = 1
                -2/(2*Math.PI),     // n = 2
                2/(3*Math.PI),      // n = 3
                -2/(4*Math.PI),     // n = 4
                2/(5*Math.PI),      // n = 5
                -2/(6*Math.PI),     // n = 6
                2/(7*Math.PI),      // n = 7
                -2/(8*Math.PI),     // n = 8
                2/(9*Math.PI),      // n = 9
                -2/(10*Math.PI)     // n = 10
            }
        );
    }
}