package SRC;

public class Rectangulo extends figGeo{
    private static int nroRectangulos = 0;
    protected double base;
    protected double altura;
    public static int getNroRectangulos(){
        return nroRectangulos;
    }

    public Rectangulo(){
        super("Azul", true);
        this.base = 1.0;
        this.altura = 1.1;
        nroRectangulos++;
    }

    public Rectangulo(double base, double altura){
        super("Azul", true);
        this.base = base;
        this.altura = altura;
        nroRectangulos++;
    }

    public Rectangulo(String color, boolean relleno, double base, double altura){
        super(color, relleno);
        this.base = base;
        this.altura = altura;
        nroRectangulos++;
    }

    public double Area(){
        return base * altura;
    }

    public double perimetro(){
        return 2*(base + altura);
    }

    @Override
    public String toString() {
        return "Rectangulo{"+super.toString()+", base=" + base + ", altura=" + altura + '}';
    }

    private boolean isLadoValido(double lado){
        return lado > 0 && !Double.isInfinite(lado) && !Double.isNaN(lado);
    }

    public double getBase(){
        return base;
    }

    public void setBase(double base){
        if(isLadoValido(base)){
            this.base = base;
        }else{
            throw new IllegalArgumentException("El valor del lado no es valido, escoger otro. Lado colocado: " + base);
        }
    }

    public double getAltura(){
        return altura;
    }

    public void setAltura(double altura){
        if(isLadoValido(altura)){
            this.altura = altura;
        }else{
            throw new IllegalArgumentException("El valor del lado no es valido, escoger otro. Lado colocado: " + altura);
        }
    }

}
