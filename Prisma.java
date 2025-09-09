package SRC;

public class Prisma extends Rectangulo{

    private double profundidad;
    private static int nroPrismas = 0;

    public static int getNroPrismas(){
        return nroPrismas;
    }

    public Prisma(){
        super("Morado", true, 1.0, 1.1);
        setProfundidad(1.2);
        nroPrismas++;
    }

    public Prisma(double base, double altura, double profundidad){
        super("Morado", true, base, altura);
        setProfundidad(profundidad);
        nroPrismas++;
    }

    public Prisma(String color, boolean relleno, double base, double altura, double profundidad){
        super(color, relleno, base, altura);
        setProfundidad(profundidad);
        nroPrismas++;
    }

    private boolean isProfundidadValida(double profundidad){
        return profundidad > 0 && !Double.isInfinite(profundidad) && !Double.isNaN(profundidad);
    }

    public double getProfundidad() {
        return profundidad;
    }

    public void setProfundidad(double profundidad){
        if(isProfundidadValida(profundidad)){
            this.profundidad = profundidad;
        }else{
            throw new IllegalArgumentException("El valor de profundidad colocada no es valida. Profundidad Colocada: " + profundidad);
        }
    }

    @Override
    public String toString() {
        return "PrismaRectangular:{" + super.toString() + ", profundidad: " + profundidad + "}";
    }

    @Override
    public double Area(){
        return 2*(super.Area()) + 2*(getBase()*profundidad) + 2*(getAltura()*profundidad);
    }

    public double Volumen(){
        return super.Area() * profundidad;
    }
}
