public class Laptop {

    String almacenamiento;
    String procesador;
    String tarjetaGrafica;
    String sistemaOperativo;
    double tamañoPantalla;
    double precio;

    public Laptop(String almacenamiento, String procesador, String tarjetaGrafica, String sistemaOperativo, double tamañoPantalla, double precio) {
        this.almacenamiento = almacenamiento;
        this.procesador = procesador;
        this.tarjetaGrafica = tarjetaGrafica;
        this.sistemaOperativo = sistemaOperativo;
        this.tamañoPantalla = tamañoPantalla;
        this.precio = precio;
    }

    public String getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getTarjetaGrafica() {
        return tarjetaGrafica;
    }

    public void setTarjetaGrafica(String tarjetaGrafica) {
        this.tarjetaGrafica = tarjetaGrafica;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    public double getTamañoPantalla() {
        return tamañoPantalla;
    }

    public void setTamañoPantalla(double tamañoPantalla) {
        this.tamañoPantalla = tamañoPantalla;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }


    @Override
    public String toString() {
        return "Laptop{" +
                "almacenamiento='" + almacenamiento + '\'' +
                ", procesador='" + procesador + '\'' +
                ", tarjetaGrafica='" + tarjetaGrafica + '\'' +
                ", sistemaOperativo='" + sistemaOperativo + '\'' +
                ", tamañoPantalla=" + tamañoPantalla +
                ", precio=" + precio +
                '}';
    }
}
