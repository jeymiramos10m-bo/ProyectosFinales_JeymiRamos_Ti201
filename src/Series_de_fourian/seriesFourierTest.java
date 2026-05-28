package Series_de_fourian;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class seriesFourierTest extends Application {

    private BorderPane raiz;
    private Timeline cronometro;
    private double xActual = -2.0;
    private final double xFinal = 2.0;
    private final double incremento = 0.02;

    @Override
    public void start(Stage stage) {
        stage.setTitle("Sistema Evaluador: Fourier & Taylor");

        raiz = new BorderPane();
        // MENÚ LATERAL ESTILO FIGMA (Punto 3)
        VBox menuLateral = new VBox(15);
        menuLateral.setPadding(new Insets(20));
        menuLateral.setStyle("-fx-background-color: #1e1e24; -fx-pref-width: 250px;");
        menuLateral.setAlignment(Pos.TOP_CENTER);

        Label tituloMenu = new Label("MENÚ DE SELECCIÓN");
        tituloMenu.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        // Botones
        Button btnFourier = new Button("[😉] Series de Fourier");
        Button btnTaylor = new Button("[😁] Series de Taylor");

        // Estilo para los botones
        String estiloBoton = "-fx-background-color: #33363f; -fx-text-fill: white; -fx-font-size: 13px; -fx-pref-width: 200px; -fx-cursor: hand;";
        btnFourier.setStyle(estiloBoton);
        btnTaylor.setStyle(estiloBoton);

        menuLateral.getChildren().addAll(tituloMenu, btnFourier, btnTaylor);
        raiz.setLeft(menuLateral);

        // Pantalla de bienvenida al centro
        Label mensajeBienvenida = new Label("Selecciona una opción del menú para graficar.");
        mensajeBienvenida.setStyle("-fx-font-size: 16px; -fx-text-fill: #555;");
        raiz.setCenter(mensajeBienvenida);

        // ACCIONES DE LOS BOTONES (Punto 4: Integración)
        btnFourier.setOnAction(e -> mostrarVentanaFourier());
        btnTaylor.setOnAction(e -> mostrarVentanaTaylor());

        Scene escena = new Scene(raiz, 1100, 600);
        stage.setScene(escena);
        stage.show();
    }

    // VISTA 1: SERIES DE FOURIER (Dos cuadritos animados)
    private void mostrarVentanaFourier() {
        detenerAnimacion();
        xActual = -2.0;

        // Cuadrito 1: Cuadrada
        NumberAxis x1 = new NumberAxis(-2, 2, 0.5);
        NumberAxis y1 = new NumberAxis(-1.5, 1.5, 0.5);
        LineChart<Number, Number> chartCuadrada = crearGrafico(x1, y1, "Onda Cuadrada (Visto en Clase)");
        XYChart.Series<Number, Number> serieCuadrada = new XYChart.Series<>();
        serieCuadrada.setName("Aproximación N=10");
        chartCuadrada.getData().add(serieCuadrada);

        // Cuadrito 2: Triangular
        NumberAxis x2 = new NumberAxis(-2, 2, 0.5);
        NumberAxis y2 = new NumberAxis(-1.5, 1.5, 0.5);
        LineChart<Number, Number> chartTriangular = crearGrafico(x2, y2, "Onda Triangular [f(t)=t, rango -1,1]");
        XYChart.Series<Number, Number> serieTriangular = new XYChart.Series<>();
        serieTriangular.setName("Aproximación N=10");
        chartTriangular.getData().add(serieTriangular);

        HBox contenedorOndas = new HBox(10, chartCuadrada, chartTriangular);
        chartCuadrada.prefWidthProperty().bind(contenedorOndas.widthProperty().divide(2));
        chartTriangular.prefWidthProperty().bind(contenedorOndas.widthProperty().divide(2));
        
        raiz.setCenter(contenedorOndas);

        // Instancias matemáticas de Fourier
        seriesFourier fCuadrada = new serieFourierCuadrada();
        seriesFourier fTriangular = new serieFourierTriangular();

        // Animación síncrona
        cronometro = new Timeline(new KeyFrame(Duration.millis(8), event -> {
            if (xActual <= xFinal) {
                serieCuadrada.getData().add(new XYChart.Data<>(xActual, fCuadrada.evaluar(xActual)));
                serieTriangular.getData().add(new XYChart.Data<>(xActual, fTriangular.evaluar(xActual)));
                xActual += incremento;
            }
        }));
        cronorange();
    }
    // VISTA 2: SERIES DE TAYLOR (Dos cuadritos animados)
    private void mostrarVentanaTaylor() {
        detenerAnimacion();
        // El logaritmo natural aproximado ocupa valores mayores a 0 en su evaluación real
        xActual = 0.1; 

        // Cuadrito 1: Exponencial
        NumberAxis x1 = new NumberAxis(0, 2, 0.2);
        NumberAxis y1 = new NumberAxis(0, 8, 1);
        LineChart<Number, Number> chartExp = crearGrafico(x1, y1, "Función Exponencial f(x) = e^x");
        XYChart.Series<Number, Number> serieExp = new XYChart.Series<>();
        serieExp.setName("Polinomio Maclaurin");
        chartExp.getData().add(serieExp);

        // Cuadrito 2: Logaritmo
        NumberAxis x2 = new NumberAxis(0.1, 2, 0.2);
        NumberAxis y2 = new NumberAxis(-2, 1, 0.5);
        LineChart<Number, Number> chartLog = crearGrafico(x2, y2, "Función Logaritmo f(x) = ln(x)");
        XYChart.Series<Number, Number> serieLog = new XYChart.Series<>();
        serieLog.setName("Polinomio Centrado");
        chartLog.getData().add(serieLog);

        HBox contenedorTaylor = new HBox(10, chartExp, chartLog);
        chartExp.prefWidthProperty().bind(contenedorTaylor.widthProperty().divide(2));
        chartLog.prefWidthProperty().bind(contenedorTaylor.widthProperty().divide(2));
        
        raiz.setCenter(contenedorTaylor);

        // Instancias matemáticas de Taylor
        seriesTaylor tExponencial = new serieTaylorExponencial();
        seriesTaylor tLogaritmo = new serieTaylorLogaritmo();

        // Animación síncrona
        cronometro = new Timeline(new KeyFrame(Duration.millis(12), event -> {
            if (xActual <= xFinal) {
                serieExp.getData().add(new XYChart.Data<>(xActual, tExponencial.evaluar(xActual)));
                serieLog.getData().add(new XYChart.Data<>(xActual, tLogaritmo.evaluar(xActual)));
                xActual += incremento;
            }
        }));
        cronorange();
    }

    // Métodos de ayuda para limpiar y configurar la interfaz rápidamente
    private LineChart<Number, Number> crearGrafico(NumberAxis x, NumberAxis y, String titulo) {
        LineChart<Number, Number> chart = new LineChart<>(x, y);
        chart.setTitle(titulo);
        chart.setCreateSymbols(false);
        chart.setAnimated(false);
        return chart;
    }

    private void cronorange() {
        cronometro.setCycleCount(Timeline.INDEFINITE);
        cronometro.play();
    }

    private void detenerAnimacion() {
        if (cronometro != null) {
            cronometro.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}