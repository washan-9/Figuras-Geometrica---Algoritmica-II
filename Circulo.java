package SRC;

public class Circulo extends figGeo{
    //Atributos
    private static int nroCirculos = 0;
    protected double radio;
    public static int getNroCirculos(){
        return nroCirculos;
    }

    //Constructores
    public Circulo(){
        super("Verde", true);
        nroCirculos++;
    }

    public Circulo(double radio){
        setRadio(radio);
        nroCirculos++;
    }

    public Circulo(String color, boolean relleno, double radio){
        super(color, relleno);
        setRadio(radio);
        nroCirculos++;
    }

    //Métodos
    @Override
    public String toString() {
        return "Circulo{"+super.toString()+", radio=" + radio + '}';
    }

    public double Area(){
        return Math.PI*Math.pow(radio, 2);
    }

    public double Perimetro(){
        return 2*(Math.PI*radio);
    }

    //getters and setters

    private boolean isRadioValido(double radio){
        //retornara un TRUE si los valores son verdad 
        return radio > 0 && !Double.isInfinite(radio) && !Double.isNaN(radio);
    }

    public double getRadio(){
        return radio;
    }

    public void setRadio(double radio){
        if(isRadioValido(radio)){
            this.radio = radio;
        }else{
            throw new IllegalArgumentException("El radio debe ser un numero positivo mayor que 0. Valor recibido: " + radio);
        }
    }

}
