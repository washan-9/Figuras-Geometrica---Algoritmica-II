package SRC;

public class Triangulo extends figGeo {
    private double lado_1;
    private double lado_2;
    private double lado_3;
    private static int nroTriangulos = 0;
    public static int getNroTriangulos(){
        return nroTriangulos;
    }

    public Triangulo(){
        super("Rojo", true);
        this.lado_1 = 1.0;
        this.lado_2 = 1.0;
        this.lado_3 = 1.0;
        nroTriangulos++;
    }

    public Triangulo(double lado_1, double lado_2,double lado_3){
        super("Rojo", true);
        this.lado_1 = lado_1;
        this.lado_2 = lado_2;
        this.lado_3 = lado_3;
        nroTriangulos++;
    }

    public Triangulo(String color, boolean relleno, double lado_1, double lado_2,double lado_3){
        super(color, relleno);
        this.lado_1 = lado_1;
        this.lado_2 = lado_2;
        this.lado_3 = lado_3;
        nroTriangulos++;
    }

    @Override
    public String toString() {
        return "Triangulo{"+super.toString()+", lado_1=" + lado_1 + ", lado_2=" + lado_2 + ", lado_3=" + lado_3 + '}';
    }

    public double Area(){
        double suma_lados2 = (lado_1 + lado_2 + lado_3)/2;
        return Math.sqrt(suma_lados2*(suma_lados2-lado_1)*(suma_lados2-lado_2)*(suma_lados2-lado_3));
    }

    public double Perimetro(){
        return lado_1 + lado_2 + lado_3;
    }

    private boolean isLadoValido(double lado){
        return lado > 0 && !Double.isInfinite(lado) && !Double.isNaN(lado);
    }

    public double getLado_1(){
        return lado_1;
    }

    public void setLado_1(double lado_1){
        if(isLadoValido(lado_1)){
            this.lado_1 = lado_1;
        }else{
            throw new IllegalArgumentException("El valor del lado no es valido, escoger otro. Lado colocado: " + lado_1);
        }
    }

    public double getLado_2(){
        return lado_2;
    }

    public void setLado_2(double lado_2){
        if(isLadoValido(lado_2)){
            this.lado_2 = lado_2;
        }else{
            throw new IllegalArgumentException("El valor del lado no es valido, escoger otro. Lado colocado: " + lado_2);
        }
    }

    public double getLado_3(){
        return lado_3;
    }

    public void setLado_3(double lado_3){
        if(isLadoValido(lado_3)){
            this.lado_3 = lado_3;
        }else{
            throw new IllegalArgumentException("El valor del lado no es valido, escoger otro. Lado colocado: " + lado_2);
        }
    }
}
