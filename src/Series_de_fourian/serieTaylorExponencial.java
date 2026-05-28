package Series_de_fourian;

public class serieTaylorExponencial extends seriesTaylor {

    public serieTaylorExponencial() {
        super();
    }

    @Override
    public double evaluar(double x) {
        double suma = 0;
        for (int n = 0; n < N_TERMINOS; n++) {
            suma += Math.pow(x, n) / factorial(n);
        }
        return suma;
    }

    private double factorial(int n) {
        if (n == 0) return 1;
        double fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}