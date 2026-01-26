
//Clase: modelo o plantilla que define QUE y COMO de un objeto
public class Monitor {
    //Primero a definir es el "QUE", con los atrubutos que lo definen(componen)
    //tamaño, resolucion, marca, tipo, precio,

    double tamaño;
    String resolucion;
    String marca;
    String tipo;
    double precio;

    //miembros por default: Constructores, getters & setters, ToString()
    /*Si no se genera ningun constuctor explicito, java otorga un constructor
      vacio por default.*/

    //metodo constructor: es el mecanismo para establecer valores inicicales a los
    //atributos de un objeto
    public Monitor(){} //Constructor vacio

    //Copnstructor lleno
    public Monitor(double tamaño, String resolucion, String marca, String tipo, double precio) {
        this.tamaño = tamaño;
        this.resolucion = resolucion;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;
    }
    //getter & setters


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

    @Override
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



