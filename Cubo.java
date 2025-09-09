package SRC;

public class Cubo extends Cuadrado{
    private static int nroCubos = 0;

    public static int getNroCubos(){
        return nroCubos;
    }

    public Cubo(){
        super("Blanco", true, 1.0);
        nroCubos++;
    }

    public Cubo(double lado){
        super("Blanco", true, lado);
        nroCubos++;
    }

    public Cubo(String color, boolean relleno, double lado){
        super(color, relleno, lado);
        nroCubos++;
    }

    @Override
    public String toString() {
        return "Cubo:{" + super.toString().replace("Cuadrado:", "").replace("{", "").replace("}", "") + "}";
    }

    @Override
    public double Area(){
        return 6 * super.Area();
    }

    public double Volumen(){
        double lado = getLado();
        return Math.pow(lado, 3);
    }
}
