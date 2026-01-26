//Clase: Modelo o plantilla que define QUE  y COMO de un objeto
public class Monitor {
    //QUE: Atributos que los componen.

    //Tamaño,resolucion, marca, tipo, precio

    double tamaño;
    String resolusion;
    String marca;
    String tipo;
    double precio;

    //Miembros por default: Contructores, getters y setters, toString();
    //Si no se genera ningun constructor explicito, Java ortga el constructor vacio por default

    //Metodo constructor: Mecanismo para establecer valores iniciales a los atributos de un objeto.

    //Constructor vacio
    public Monitor(){}


    //Constructor lleno
    public Monitor(double tamaño, String resolusion, String marca, String tipo, double precio) {
        this.tamaño = tamaño;
        this.resolusion = resolusion;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;
    }

    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    public String getResolusion() {
        return resolusion;
    }

    public void setResolusion(String resolusion) {
        this.resolusion = resolusion;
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
                ", resolusion='" + resolusion + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
