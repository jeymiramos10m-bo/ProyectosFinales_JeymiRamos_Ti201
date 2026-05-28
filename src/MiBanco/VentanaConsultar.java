package MiBanco;

import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaConsultar {

    public static void mostrar(Banco banco) {

        Stage stage = new Stage();

        Label titulo = new Label("Consultar Saldo");
        titulo.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        TextField num = new TextField();
        num.setPromptText("Número de cuenta");

        Label res = new Label();

        Button consultar = new Button("Consultar");
        consultar.setStyle("-fx-background-color:#3498db; -fx-text-fill:white;");

        consultar.setOnAction(e -> {
            double saldo = banco.consultarSaldo(num.getText());
            if (saldo >= 0)
                res.setText("Saldo: $" + saldo);
            else
                res.setText("❌ Cuenta no encontrada");
        });

        VBox root = new VBox(10, titulo, num, consultar, res);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding:20;");

        stage.setScene(new Scene(root, 300, 250));
        stage.setTitle("Consultar saldo");
        stage.show();
    }
}