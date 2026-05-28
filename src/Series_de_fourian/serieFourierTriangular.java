package Series_de_fourian;

public class serieFourierTriangular extends seriesFourier {

    protected double cp = 1;
    protected double ca0 = 0; // En triangular es 0
    
    protected double[] can = {0,0,0,0,0,0,0,0,0,0};
    
    protected double[] cbn = {
        2 / Math.PI,
        -2 / (2 * Math.PI),
        2 / (3 * Math.PI),
        -2 / (4 * Math.PI),
        2 / (5 * Math.PI),
        -2 / (6 * Math.PI),
        2 / (7 * Math.PI),
        -2 / (8 * Math.PI),
        2 / (9 * Math.PI),
        0
    };

    public serieFourierTriangular() {
        super();
        p = cp;
        a0 = ca0;
        an = can;
        bn = cbn;
    }
}