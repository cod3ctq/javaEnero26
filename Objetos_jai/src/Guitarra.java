public class Guitarra {

    String marca;
    String color;
    int Numerodecuerdas;
    int trastes;
    double escala;
    double precio;

    public Guitarra(){}

    public Guitarra(String marca, String color, int numerodecuerdas, int trastes, double escala, double precio) {
        this.marca = marca;
        this.color = color;
        Numerodecuerdas = numerodecuerdas;
        this.trastes = trastes;
        this.escala = escala;
        this.precio = precio;

    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getNumerodecuerdas() {
        return Numerodecuerdas;
    }

    public void setNumerodecuerdas(int numerodecuerdas) {
        Numerodecuerdas = numerodecuerdas;
    }

    public int getTrastes() {
        return trastes;
    }

    public void setTrastes(int trastes) {
        this.trastes = trastes;
    }

    public double getEscala() {
        return escala;
    }

    public void setEscala(double escala) {
        this.escala = escala;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Guitarra{" +
                "marca='" + marca + '\'' +
                ", color='" + color + '\'' +
                ", Numerodecuerdas=" + Numerodecuerdas +
                ", trastes=" + trastes +
                ", escala=" + escala +
                ", precio=" + precio +
                '}';
    }
}
