package MiBanco;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MiBancoFX extends Application {

    Banco banco = new Banco();

    @Override
    public void start(Stage stage) {

        banco.getCuentas().addAll(ArchivoDB.cargar());

        Label titulo = new Label("Mi Banco");
        titulo.setStyle("-fx-font-size: 22px; -fx-text-fill: white; -fx-font-weight: bold;");

        Button crear = new Button("Crear cuenta");
        Button consultar = new Button("Consultar saldo");
        Button movimientos = new Button("Movimientos");

        // Estilo botones
        String estiloBoton = 
            "-fx-background-color: white;" +
            "-fx-text-fill: #2c3e50;" +
            "-fx-font-size: 14px;" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 10 20 10 20;";

        crear.setStyle(estiloBoton);
        consultar.setStyle(estiloBoton);
        movimientos.setStyle(estiloBoton);

        crear.setMaxWidth(200);
        consultar.setMaxWidth(200);
        movimientos.setMaxWidth(200);

        crear.setOnAction(e -> VentanaCrear.mostrar(banco));
        consultar.setOnAction(e -> VentanaConsultar.mostrar(banco));
        movimientos.setOnAction(e -> VentanaMovimientos.mostrar(banco));

        VBox root = new VBox(20, titulo, crear, consultar, movimientos);
        root.setAlignment(Pos.CENTER);

        // Fondo degradado
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom, #4facfe, #00f2fe);" +
            "-fx-padding: 30;"
        );

        stage.setScene(new Scene(root, 350, 300));
        stage.setTitle("Mi Banco");

        stage.setOnCloseRequest(e -> {
            ArchivoDB.guardar(banco.getCuentas());
        });

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}