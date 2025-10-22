package modelo;


public class Producto {
    
    int ID;
    String NOMBRE;
    double PRECIO;
    int CANTIDAD;

    public Producto() {
    }

    public Producto(int ID, String NOMBRE, double PRECIO, int CANTIDAD) {
        this.ID = ID;
        this.NOMBRE = NOMBRE;
        this.PRECIO = PRECIO;
        this.CANTIDAD = CANTIDAD;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getNOMBRE() {
        return NOMBRE;
    }

    public void setNOMBRE(String NOMBRE) {
        this.NOMBRE = NOMBRE;
    }

    public double getPRECIO() {
        return PRECIO;
    }

    public void setPRECIO(double PRECIO) {
        this.PRECIO = PRECIO;
    }

    public int getCANTIDAD() {
        return CANTIDAD;
    }

    public void setCANTIDAD(int CANTIDAD) {
        this.CANTIDAD = CANTIDAD;
    }
    
    
    
    
}
