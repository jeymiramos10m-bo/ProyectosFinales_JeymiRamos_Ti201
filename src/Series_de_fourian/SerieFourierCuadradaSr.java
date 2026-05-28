
package Series_de_fourian;

public class SerieFourierCuadradaSr implements SerieFourierInterface {
        protected double p=1;
    protected double a0=1;
    protected double[] an={0,0,0,0,0,0,0,0,0,0};
    protected double[] bn={2 / Math.PI, 0 , 2 / (3*Math.PI), 0, 2/(5*Math.PI), 0, 
        2/(7*Math.PI), 0, 2/(9*Math.PI), 0};
    public double evaluar(double t){
        double st= a0/2;
        for (int n=1; n< N_DATOS; n++){
            st += ( an[n-1] * Math.cos(n * Math.PI * t/p)+ bn[n - 1]*Math.sin(n*Math.PI*t/p) );
        }
        return st;
    }
}