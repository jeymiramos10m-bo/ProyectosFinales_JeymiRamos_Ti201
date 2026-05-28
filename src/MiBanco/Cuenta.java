package MiBanco;

public class Cuenta {

    protected String numeroCuenta;
    protected String nombre;
    protected double saldo;

    public Cuenta(String numeroCuenta, String nombre, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getNombre() {
        return nombre;
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        }
    }

    public boolean retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }

    public boolean transferir(Cuenta destino, double cantidad) {
        if (retirar(cantidad)) {
            destino.depositar(cantidad);
            return true;
        }
        return false;
    }
}