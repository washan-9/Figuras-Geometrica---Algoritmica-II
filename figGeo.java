package SRC;
import java.sql.Date;

public class figGeo {
    //Atributos
    protected String color;
    protected boolean relleno;
    protected Date fechaCreacion;

    //Constructores
    public figGeo(){
        this("Gris", true);
        this.fechaCreacion = new Date(System.currentTimeMillis());
    }

    public figGeo(String color, boolean relleno){
        this.color = color;
        this.relleno = relleno;
        this.fechaCreacion = new Date(System.currentTimeMillis());
    }
    //Metodos
    @Override
    public String toString() {
        return "Color: " + color + ", Relleno: " + relleno + ", Fecha de creacion: " + fechaCreacion;
    }

    public String getColor(){
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public boolean getRelleno(){
        return relleno;
    }

    public void setRelleno(boolean relleno){
        this.relleno = relleno;
    }

    public Date getFecha(){
        return fechaCreacion;
    }
}