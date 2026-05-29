package tema4.Aplicaciones;

public class SerieFourierCuadrada extends SerieFourier {

    public SerieFourierCuadrada() {
        // Le pasamos al padre: p=1, a0=1, arreglo an, arreglo bn
        super(
            1.0, 
            1.0, 
            new double[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, 
            new double[]{2/Math.PI, 0, 2/(3*Math.PI), 0, 2/(5*Math.PI), 0, 2/(7*Math.PI), 0, 2/(9*Math.PI), 0}
        );
    }
}