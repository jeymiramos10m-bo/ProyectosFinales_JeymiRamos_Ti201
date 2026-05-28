package Series_de_fourian;



public class SerieFourierTriangularSr implements SerieFourierInterface {
    
    protected double p = 1;
    protected double a0 = 0; // Para la triangular el término medio es 0
    
    // Todos los an valen 0
    protected double[] an = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    
    // Coeficientes bn calculados para la onda triangular (f(t) = t)
    protected double[] bn = {
        2 / Math.PI, 
        -2 / (2 * Math.PI), 
        2 / (3 * Math.PI), 
        -2 / (4 * Math.PI), 
        2 / (5 * Math.PI), 
        -2 / (6 * Math.PI), 
        2 / (7 * Math.PI), 
        -2 / (8 * Math.PI), 
        2 / (9 * Math.PI), 
        0 // El último término de tus 10 datos
    };

    @Override
    public double evaluar(double t) {
        double st = a0 / 2;
        
        // El mismo ciclo for exacto que usaste en la cuadrada
        for (int n = 1; n < N_DATOS; n++) {
            st += (an[n - 1] * Math.cos(n * Math.PI * t / p) + bn[n - 1] * Math.sin(n * Math.PI * t / p));
        }
        
        return st;
    }
}