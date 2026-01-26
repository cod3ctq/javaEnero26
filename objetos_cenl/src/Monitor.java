
//clase: modelo o plantilla que define el QUE y COMO de un objeto
public class Monitor {

    //QUE: atributos que lo componen
    //tamaño, resolucion, marca, tipo, precio,

    double  tamaño;
    String  resolucion;
    String  marca;
    String  tipo; //IPS, OLED, LED, Plasma
    double  precio;

    //miembros por default: Constructores, getter & setters, toString()
    //si no se genera ningun cnstructor explicito, java otorga el constructor VACIO por default

    //Metodo constructor: Mecanismo para establecer valores iniciales a los atributos de un objeto

    public Monitor(){} //constructor VACIO

    //constructor lleno  ( click derecho, generate, Constructor)
    public Monitor(double tamaño,  String resolucion1, String marca, String tipo, double precio) {
        this.tamaño = tamaño;
        this.resolucion = resolucion1;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;
    }

    //Getters & Setters  (click derecho, generate, Getter & Setter)
    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override //to String (click derecho, generate, toString)
    public String toString() {
        return "Monitor{" +
                "tamaño=" + tamaño +
                ", resolucion='" + resolucion + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
