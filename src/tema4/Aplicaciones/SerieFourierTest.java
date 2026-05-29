package tema4.Aplicaciones;

public class SerieFourierTest {
    
    public static void main(String[] args) {
        double tiempoPrueba = 0.5;

        System.out.println("Series de fourier");
        
        // Creamos el constructor
        SerieFourier ondaCuadrada = new SerieFourierCuadrada();
        SerieFourier ondaTriangular = new SerieFourierTriangular();

        System.out.println("Evaluando señales en t = " + tiempoPrueba);
        System.out.printf("Resultado Onda Cuadrada: %.4f\n", ondaCuadrada.evaluar(tiempoPrueba));
        System.out.printf("Resultado Onda Triangular (f(t)=t): %.4f\n", ondaTriangular.evaluar(tiempoPrueba));
    }
}