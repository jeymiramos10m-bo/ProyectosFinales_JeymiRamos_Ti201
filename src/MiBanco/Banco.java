package MiBanco;

import java.util.ArrayList;

public class Banco {

    private ArrayList<Cuenta> cuentas = new ArrayList<>();

    public void agregarCuenta(Cuenta c) {
        cuentas.add(c);
        Log.guardar("Cuenta creada: " + c.getNumeroCuenta());
    }

    public Cuenta buscarCuenta(String numero) {
        for (Cuenta c : cuentas) {
            if (c.getNumeroCuenta().equals(numero)) {
                return c;
            }
        }
        return null;
    }

    public boolean depositar(String numero, double monto) {
        Cuenta c = buscarCuenta(numero);
        if (c != null) {
            c.depositar(monto);
            Log.guardar("Depósito a " + numero + ": " + monto);
            return true;
        }
        return false;
    }

    public boolean retirar(String numero, double monto) {
        Cuenta c = buscarCuenta(numero);
        if (c != null && c.retirar(monto)) {
            Log.guardar("Retiro de " + numero + ": " + monto);
            return true;
        }
        return false;
    }

    public boolean transferir(String origen, String destino, double monto) {
        Cuenta c1 = buscarCuenta(origen);
        Cuenta c2 = buscarCuenta(destino);

        if (c1 != null && c2 != null && c1.transferir(c2, monto)) {
            Log.guardar("Transferencia de " + origen + " a " + destino + ": " + monto);
            return true;
        }
        return false;
    }

    public double consultarSaldo(String numero) {
        Cuenta c = buscarCuenta(numero);
        return (c != null) ? c.getSaldo() : -1;
    }

    public ArrayList<Cuenta> getCuentas() {
        return cuentas;
    }
}