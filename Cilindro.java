package SRC;

public class Cilindro extends Circulo{
    private double altura;
    private static int nroCilindros = 0;

    public static int getNroCilindros(){
        return nroCilindros;
    }

    public Cilindro(){
        super("gris", true, 1.0);
        setAltura(1.0);
        nroCilindros++;
    }

    public Cilindro(String color, boolean relleno, double radio, double altura){
        super(color, relleno, radio);
        setAltura(altura);
        nroCilindros++;
    }

    private boolean isAlturaValida(double altura){
        return altura > 0 && !Double.isInfinite(altura) && !Double.isNaN(altura);
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura){
        if(isAlturaValida(altura)){
            this.altura = altura;
        }else{
            throw new IllegalArgumentException("El valor de altura colocada no es valida. Altura Colocada: " + altura);
        }
    }

    @Override
    public String toString() {
        return "Cilindro:{" + super.toString() + ", altura: " + altura + "}";
    }

    @Override
    public double Area(){
        return (2*super.Area()) + (2*Math.PI*radio*altura);
    }

    public double Volumen(){
        return (super.Area() * altura);
    }
}
