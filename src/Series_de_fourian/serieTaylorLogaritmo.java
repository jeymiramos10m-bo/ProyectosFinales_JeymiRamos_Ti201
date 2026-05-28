package Series_de_fourian;

public class serieTaylorLogaritmo extends seriesTaylor {

    public serieTaylorLogaritmo() {
        super();
    }

    @Override
    public double evaluar(double x) {
        double u = x - 1; 
        double suma = 0;
        
        for (int n = 1; n <= N_TERMINOS; n++) {
            double termino = Math.pow(u, n) / n;
            if (n % 2 == 0) {
                suma -= termino; 
            } else {
                suma += termino; 
            }
        }
        return suma;
    }
}