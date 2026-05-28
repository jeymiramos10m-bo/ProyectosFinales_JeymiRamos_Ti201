
package Series_de_fourian;


public class serieFourierCuadrada extends seriesFourier {
    
    protected double cp=1;
    protected double ca0=1;
    protected double[] can={0,0,0,0,0,0,0,0,0,0};
    protected double[] cbn={2 / Math.PI, 0 , 2 / (3*Math.PI), 0, 2/(5*Math.PI), 0, 
        2/(7*Math.PI), 0, 2/(9*Math.PI), 0};

    public serieFourierCuadrada() {
        super();
        p=cp;
        a0=ca0;
        an=can;
        bn=cbn;
    }
    
    
}