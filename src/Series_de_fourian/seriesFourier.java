package Series_de_fourian;
public class seriesFourier {
    protected final int N_DATOS=10;
    protected double p;
    protected double a0;
    protected double []an;
    protected double []bn;
     public seriesFourier(){
         
     }

    public seriesFourier(double p, double a0, double[] an, double[] bn) {
        this.p = p;
        this.a0 = a0;
        this.an = an;
        this.bn = bn;
    }
    
    public double evaluar(double t){
        double st=a0/2;
        for (int n=1; n< N_DATOS; n++){
            st += ( an[n-1] * Math.cos(n * Math.PI * t/p)+ bn[n - 1]*Math.sin(n*Math.PI*t/p) );
        }
        return st;
    }
        
    
}