
//Clase: Modelo o Plantilla que define el QUE y COMO de un objeto
public class Monitor {

    //QUE : Atributos que lo componen
    //tamaño, resolusion, marca, tipo, precio

    double tamaño;
    String reslucion;
    String marca;
    String tipo;
    double precio;

    //Miembros por DEFAULT; Metodos contructores GETTERS & SETTERS, toString()
    //Si no se genere ningun constructor explisito, Java ortorga el constructor vacio por default

    //El metodo constructror: Es el mecanismo para establecer valores iniciales a los atributos de un objeto.


    public Monitor(){}//Constructor



    //Constructor lleno
    public Monitor(double tamaño, String reslucion, String marca, String tipo, double precio) {
        this.tamaño = tamaño;
        this.reslucion = reslucion;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;
    }

    //Getters & Setters
    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    public String getReslucion() {
        return reslucion;
    }

    public void setReslucion(String reslucion) {
        this.reslucion = reslucion;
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
                ", reslucion='" + reslucion + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
