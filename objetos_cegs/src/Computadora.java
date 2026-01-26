public class Computadora {

    double tamaño;
    String marca;
    String tipo;
    double precio;
    String procesador;
    String discoDuro;
    String ram;

    public Computadora(){    }

    public Computadora(double tamaño, String marca, String tipo, double precio, String procesador, String discoDuro, String ram) {
        this.tamaño = tamaño;
        this.marca = marca;
        this.tipo = tipo;
        this.precio = precio;
        this.procesador = procesador;
        this.discoDuro = discoDuro;
        this.ram = ram;
    }

    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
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

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getDiscoDuro() {
        return discoDuro;
    }

    public void setDiscoDuro(String discoDuro) {
        this.discoDuro = discoDuro;
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    @Override
    public String toString() {
        return "Computadora{" +
                "tamaño=" + tamaño +
                ", marca='" + marca + '\'' +
                ", tipo='" + tipo + '\'' +
                ", precio=" + precio +
                ", procesador='" + procesador + '\'' +
                ", discoDuro='" + discoDuro + '\'' +
                ", ram='" + ram + '\'' +
                '}';
    }
}
