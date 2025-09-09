package SRC;

class Figura{
    public static void main(String[] args){

        Circulo c1 = new Circulo();
        Circulo c2 = new Circulo(2.0);
        Circulo c3 = new Circulo("Amarillo", false, 3.0);

        Rectangulo r1 = new Rectangulo();
        Rectangulo r2 = new Rectangulo(2.0, 3.0);
        Rectangulo r3 = new Rectangulo("Naranja", false, 4.0, 5.0);

        Triangulo t1 = new Triangulo();
        Triangulo t2 = new Triangulo(2.0, 3.0, 4.0);
        Triangulo t3 = new Triangulo("Rosa", false, 5.0, 6.0, 7.0);

        Cilindro cil1 = new Cilindro();
        Cilindro cil2 = new Cilindro("verde", true, 4.0, 5.0);

        Prisma p1 = new Prisma();
        Prisma p2 = new Prisma(3.0, 4.0, 2.0);

        Cuadrado cu1 = new Cuadrado();
        Cuadrado cu2 = new Cuadrado(3.0);

        Cubo cb1 = new Cubo();
        Cubo cb2 = new Cubo(2.5);

        //DATOS DE CIRCULOS
        System.out.println("Datos del circulo 1:");
        System.out.println(c1.toString()); 
        System.out.println("Area: " + c1.Area());
        System.out.println("Perimetro: " + c1.Perimetro());
        System.out.println();
        System.out.println("Datos del circulo 2:");
        System.out.println(c2.toString());
        System.out.println("Area: " + c2.Area());
        System.out.println("Perimetro: " + c2.Perimetro());
        System.out.println();
        System.out.println("Datos del circulo 3:");
        System.out.println(c3.toString());
        System.out.println("Area: " + c3.Area());
        System.out.println("Perimetro: " + c3.Perimetro());
        System.out.println();

        //DATOS DE RECTANGULOS
        System.out.println("Datos del rectangulo 1:");
        System.out.println(r1.toString());
        System.out.println("Area: " + r1.Area());
        System.out.println("Perimetro: " + r1.perimetro());
        System.out.println();
        System.out.println("Datos del rectangulo 2:");
        System.out.println(r2.toString());
        System.out.println("Area: " + r2.Area());
        System.out.println("Perimetro: " + r2.perimetro());
        System.out.println();
        System.out.println("Datos del rectangulo 3:");
        System.out.println(r3.toString());
        System.out.println("Area: " + r3.Area());
        System.out.println("Perimetro: " + r3.perimetro());
        System.out.println();

        //DATOS DE TRIANGULOS
        System.out.println("Datos del triangulo 1:");
        System.out.println(t1.toString());
        System.out.println("Area: " + t1.Area());
        System.out.println("Perimetro: " + t1.Perimetro());
        System.out.println();
        System.out.println("Datos del triangulo 2:");
        System.out.println(t2.toString());
        System.out.println("Area: " + t2.Area());
        System.out.println("Perimetro: " + t2.Perimetro());
        System.out.println();
        System.out.println("Datos del triangulo 3:");
        System.out.println(t3.toString());
        System.out.println("Area: " + t3.Area());
        System.out.println("Perimetro: " + t3.Perimetro());
        System.out.println();

        //DATOS DE CILINDROS
        System.out.println("Datos del cilindro 1:");
        System.out.println(cil1.toString());
        System.out.println("Area: " + cil1.Area());
        System.out.println("Volumen: " + cil1.Volumen());
        System.out.println();
        System.out.println("Datos del cilindro 2:");
        System.out.println(cil2.toString());
        System.out.println("Area: " + cil2.Area());
        System.out.println("Volumen: " + cil2.Volumen());
        System.out.println();

        //DATOS DE PRISMAS RECTANGULARES
        System.out.println("Datos del prisma rectangular 1:");
        System.out.println(p1.toString());
        System.out.println("Area: " + p1.Area());
        System.out.println("Volumen: " + p1.Volumen());
        System.out.println();
        System.out.println("Datos del prisma rectangular 2:");
        System.out.println(p2.toString());
        System.out.println("Area: " + p2.Area());
        System.out.println("Volumen: " + p2.Volumen());
        System.out.println();

        //DATOS DE CUADRADOS
        System.out.println("Datos del cuadrado 1:");
        System.out.println(cu1.toString());
        System.out.println("Area: " + cu1.Area());
        System.out.println("Perimetro: " + cu1.perimetro());
        System.out.println();
        System.out.println("Datos del cuadrado 2:");
        System.out.println(cu2.toString());
        System.out.println("Area: " + cu2.Area());
        System.out.println("Perimetro: " + cu2.perimetro());
        System.out.println();

        //DATOS DE CUBOS
        System.out.println("Datos del cubo 1:");
        System.out.println(cb1.toString());
        System.out.println("Area: " + cb1.Area());
        System.out.println("Volumen: " + cb1.Volumen());
        System.out.println();
        System.out.println("Datos del cubo 2:");
        System.out.println(cb2.toString());
        System.out.println("Area: " + cb2.Area());
        System.out.println("Volumen: " + cb2.Volumen());
        System.out.println();

        //NUMERO DE FIGURAS CREADAS
        System.out.println("Numero de circulos creados: " + Circulo.getNroCirculos());
        System.out.println("Numero de rectangulos creados: " + Rectangulo.getNroRectangulos());
        System.out.println("Numero de triangulos creados: " + Triangulo.getNroTriangulos());
        System.out.println("Numero de cilindros creados: " + Cilindro.getNroCilindros());
        System.out.println("Numero de prismas rectangulares creados: " + Prisma.getNroPrismas());
        System.out.println("Numero de cuadrados creados: " + Cuadrado.getNroCuadrados());
        System.out.println("Numero de cubos creados: " + Cubo.getNroCubos());
    }
}