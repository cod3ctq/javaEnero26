public class tequila {
double precio;
String tipo;// añejo reposado, etc
String marca;
String tamaño;
String edicion;
    public tequila (){}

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

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    @Override
    public String toString() {
        return "tequila{" +
                "precio=" + precio +
                ", tipo='" + tipo + '\'' +
                ", marca='" + marca + '\'' +
                ", tamaño=" + tamaño +
                ", edicion='" + edicion + '\'' +
                '}';
    }

    public tequila(double precio, String tipo, String marca, String tamaño, String edicion) {
        this.precio = precio;
        this.tipo = tipo;
        this.marca = marca;
        this.tamaño = tamaño;
        this.edicion = edicion;


    }
}
