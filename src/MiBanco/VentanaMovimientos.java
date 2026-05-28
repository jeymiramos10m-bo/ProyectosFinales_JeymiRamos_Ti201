package MiBanco;

import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VentanaMovimientos {

    public static void mostrar(Banco banco) {

        Stage stage = new Stage();

        Label titulo = new Label("Movimientos");
        titulo.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        TextField num = new TextField();
        num.setPromptText("Cuenta origen");

        TextField destino = new TextField();
        destino.setPromptText("Cuenta destino");

        TextField monto = new TextField();
        monto.setPromptText("Monto");

        Label res = new Label();

        Button depositar = new Button("Depositar");
        Button retirar = new Button("Retirar");
        Button transferir = new Button("Transferir");

        depositar.setStyle("-fx-background-color:#3498db; -fx-text-fill:white;");
        retirar.setStyle("-fx-background-color:#e67e22; -fx-text-fill:white;");
        transferir.setStyle("-fx-background-color:#9b59b6; -fx-text-fill:white;");

        depositar.setOnAction(e -> {
            if (banco.depositar(num.getText(), Double.parseDouble(monto.getText())))
                res.setText("✅ Depósito OK");
        });

        retirar.setOnAction(e -> {
            if (banco.retirar(num.getText(), Double.parseDouble(monto.getText())))
                res.setText("✅ Retiro OK");
            else res.setText("❌ Error");
        });

        transferir.setOnAction(e -> {
            if (banco.transferir(num.getText(), destino.getText(), Double.parseDouble(monto.getText())))
                res.setText("✅ Transferencia OK");
            else res.setText("❌ Error");
        });

        VBox root = new VBox(10,
                titulo, num, destino, monto,
                depositar, retirar, transferir, res
        );

        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding:20;");

        stage.setScene(new Scene(root, 320, 350));
        stage.setTitle("Movimientos");
        stage.show();
    }
}