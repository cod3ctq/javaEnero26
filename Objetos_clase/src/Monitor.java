public class Monitor {

//QUE: atributos que lo componen
//tamaño, resolucion, marca, tipo, precio
    //constructor: mecanismos para establecer valores iniciales a lso atributos de un objeto

double tamano;
String resolucion;
String marca;
String tipo;
double precio;

//Miembros por default :  constructores, getter & setter, toString();
//si no se genera un constructor explicito, Java otorga el constructor vacío por default;
public Monitor(){}//Constructor vacío

    //constructor lleno
    public Monitor(double tamano, String resolucion, String tipo, String marca, double precio) {
        this.tamano = tamano;
        this.resolucion = resolucion;
        this.tipo = tipo;
        this.marca = marca;
        this.precio = precio;
    }

    public double getTamano() {
        return tamano;
    }

    public void setTamano(double tamano) {
        this.tamano = tamano;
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
                "tamano=" + tamano +
                ", resolucion='" + resolucion + '\'' +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                '}';
    }
}
