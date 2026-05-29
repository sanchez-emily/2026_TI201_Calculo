package tema4.Aplicaciones;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

public class AppController {

    @FXML private LineChart<Number, Number> graficaSeries;
    @FXML private Label txtModuloActual;

    @FXML
    private void seleccionarFourier() {
        txtModuloActual.setText("Módulo Actual: Series de Fourier");
        graficaSeries.getData().clear();

        XYChart.Series<Number, Number> serieCuadrada = new XYChart.Series<>();
        serieCuadrada.setName("Onda Cuadrada");
        XYChart.Series<Number, Number> serieTriangular = new XYChart.Series<>();
        serieTriangular.setName("Onda Triangular");

        // Motores de tus puntos 1 y 2
        SerieFourier cuadrada = new SerieFourierCuadrada(); 
        SerieFourier triangular = new SerieFourierTriangular();

        for (double t = -2.0; t <= 2.0; t += 0.05) {
            serieCuadrada.getData().add(new XYChart.Data<>(t, cuadrada.evaluar(t)));
            serieTriangular.getData().add(new XYChart.Data<>(t, triangular.evaluar(t)));
        }
        graficaSeries.getData().addAll(serieCuadrada, serieTriangular);
    }

    @FXML
    private void seleccionarTaylor() {
        txtModuloActual.setText("Módulo Actual: Series de Taylor");
        graficaSeries.getData().clear();

        XYChart.Series<Number, Number> serieExp = new XYChart.Series<>();
        serieExp.setName("Aproximación e^x");
        XYChart.Series<Number, Number> serieLog = new XYChart.Series<>();
        serieLog.setName("Aproximación ln(1+x)");

        SerieTaylor exponencial = new SerieExponencial(); 
        SerieTaylor logaritmo = new SerieLogaritmo();

        for (double x = -0.9; x <= 1.0; x += 0.05) {
            serieExp.getData().add(new XYChart.Data<>(x, exponencial.evaluar(x)));
            serieLog.getData().add(new XYChart.Data<>(x, logaritmo.evaluar(x)));
        }
        graficaSeries.getData().addAll(serieExp, serieLog);
    }
}