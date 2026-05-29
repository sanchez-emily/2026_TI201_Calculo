package tema4.Aplicaciones;

public class SerieTaylorTest {

    public static void main(String[] args) {
        double valorX = 0.5;

        System.out.println("Series de Taylor");
        
        // Uso de Polimorfismo 
        SerieTaylor exp = new SerieExponencial();
        SerieTaylor log = new SerieLogaritmo();

        System.out.println("Evaluando aproximaciones en x = " + valorX);
        System.out.printf("Resultado de la Serie e^x: %.6f\n", exp.evaluar(valorX));
        System.out.printf("Resultado de la Serie ln(1 + x): %.6f\n", log.evaluar(valorX));
    }
}