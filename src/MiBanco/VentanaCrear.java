package MiBanco;

import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaCrear {

    public static void mostrar(Banco banco) {

        Stage stage = new Stage();

        Label titulo = new Label("Crear Cuenta");
        titulo.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        TextField num = new TextField();
        num.setPromptText("Número");

        TextField nombre = new TextField();
        nombre.setPromptText("Nombre");

        TextField saldo = new TextField();
        saldo.setPromptText("Saldo inicial");

        Label res = new Label();

        Button crear = new Button("Crear");
        crear.setStyle("-fx-background-color:#2ecc71; -fx-text-fill:white;");

        crear.setOnAction(e -> {
            Cuenta c = new Cuenta(
                    num.getText(),
                    nombre.getText(),
                    Double.parseDouble(saldo.getText())
            );
            banco.agregarCuenta(c);
            res.setText("✅ Cuenta creada");
        });

        VBox root = new VBox(10, titulo, num, nombre, saldo, crear, res);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding:20;");

        stage.setScene(new Scene(root, 300, 300));
        stage.setTitle("Crear cuenta");
        stage.show();
    }
}