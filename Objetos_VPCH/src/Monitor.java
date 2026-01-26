//Clase: Modelo plantilla que define QUE y COMO de un objeto.

public class Monitor {

    //QUE: Atributos que lo componen
    //tamaño, resolución, marca, tipoo, precio

    double tamaño;
    String resolución;
    String marca;
    String tipo; //IPS, OLED, LED, PLASMA
    double precio;

    //Miembros por default: Constructores, getter & setters y toString()
    //Si no se genera ningun constructor explicito, Java otorga el constructor vacio por default.
    //El metodo constructor es el mecanismo para establecer valores inicales a los atributos de un objeto

    public Monitor (){

    } //Constructor vacio


    //Constructor lleno
    public Monitor(double tamaño, String resolución, String marca, String tipo, double precio) {
        this.tamaño = tamaño;
        this.resolución = resolución;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;
    }

    //Getter & Setters

    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getResolución() {
        return resolución;
    }

    public void setResolución(String resolución) {
        this.resolución = resolución;
    }

    @Override
    public String toString() {
        return "Monitor{" +
                "tamaño=" + tamaño +
                ", resolución='" + resolución + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                '}';


    }

}
