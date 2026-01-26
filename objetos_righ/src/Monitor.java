//Clase: modelo o plantilla que define el QUE y COMO de un objeto.
//una clase es una plantilla que define la forma de un objeto y especifica
// los datos y el código que operarán sobre esos datos
// una clase es,
//en esencia, un conjunto de planos que especifican cómo construir un objeto.

public class Monitor {
    //QUE: atributos que lo componen o caracteristicas del objeto
    // tamaño, resolución, marca, tipo, precio
    double tamanio;
    String resolucion;
    String marca;
    String tipo; //led, ips, oled, plasma
    double precio;

    //Miembros por default; Constructores, getter y setter, toString()
    //Si no se genera ningun constructor explicito, java otroga el contructor vacio por default
    // Metodo constructor: Mecanismo para establecer valores iniciales a los
    //atributos de un objeto
    public Monitor (){} //constructor vacio

    //constructor con elementos o llenoi
    public Monitor(double tamanio, String resolucion, String marca, String tipo, double precio) {
        this.tamanio = tamanio;
        this.resolucion = resolucion;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;
    }

    public double getTamanio() {
        return tamanio;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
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
                "tamanio=" + tamanio +
                ", resolucion='" + resolucion + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
