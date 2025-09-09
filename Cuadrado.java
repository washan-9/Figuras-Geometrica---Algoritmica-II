package SRC;

public class Cuadrado extends Rectangulo{
    private static int nroCuadrados = 0;

    public static int getNroCuadrados(){
        return nroCuadrados;
    }

    public Cuadrado(){
        super("Negro", true, 1.0, 1.0);
        nroCuadrados++;
    }

    public Cuadrado(double lado){
        super("Negro", true, lado, lado);
        nroCuadrados++;
    }

    public Cuadrado(String color, boolean relleno, double lado){
        super(color, relleno, lado, lado);
        nroCuadrados++;
    }

    @Override
    public void setBase(double lado){
        super.setBase(lado);
        super.setAltura(lado);
    }

    @Override
    public void setAltura(double lado){
        super.setBase(lado);
        super.setAltura(lado);
    }
    
    public void Area(double lado){
        super.Area();
    }

    public void setLado(double lado){
        super.setBase(lado);
        super.setAltura(lado);
    }

    public double getLado(){
        return getBase(); //como base = altura, no importa cual se agarra  (recordar que esto esta en la direccion de rectangulo puesto que hereda de este)
    }

    @Override
    public String toString() {
        return "Cuadrado:{" + super.toString().replace("Rectangulo", "").replace("{", "").replace("}", "") + "}";
    }
}