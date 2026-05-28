package MiBanco;

public class CuentaAhorro extends Cuenta {

    public CuentaAhorro(String num, String nom, double saldo) {
        super(num, nom, saldo);
    }

    @Override
    public boolean retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        } else {
            System.out.println("Error en retiro");
            return false;
        }
    }
}