import javax.management.monitor.Monitor;

//Que es una clase es un modelo que define que y como de u objeto
// el "que" se refiere a los atributos que lo componen, Una clase en Java
// es una plantilla o molde que define los atributos (datos) y métodos (acciones)
// que tendrán los objetos que se creen a partir de ella.

public class monitor {
    double tamaño;
    String resolucion;
    String marca;
    String tipo;
    double precio;

//miembros por default: Contructores, getter y setters, toString()
//si no se genera ningun constructor explicito, java otorga el constructor vacio por default

    //metodo constructor: mecanismo para establecer valores iniciales a los atributos de un objeto

    public monitor (){}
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

    public monitor(double tamaño, String resolucion, String marca, String tipo, double precio) {
        this.tamaño = tamaño;
        this.resolucion = resolucion;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;



    }


    @Override
    public String toString() {
        return "monitor{" +
                "tamaño=" + tamaño +
                ", resolucion='" + resolucion + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                '}';
    }
}