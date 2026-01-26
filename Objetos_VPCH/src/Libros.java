public class Libros {

    //Atributos

    String editorial;
    String género;
    double precio;
    int noPaginas;

    //Constructor vacio

    public Libros (){};

    //Constructor lleno


    public Libros(String editorial, String género, double precio, int noPaginas) {
        this.editorial = editorial;
        this.género = género;
        this.precio = precio;
        this.noPaginas = noPaginas;
    }

    //Getter & Setters


    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getGénero() {
        return género;
    }

    public void setGénero(String género) {
        this.género = género;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getNoPaginas() {
        return noPaginas;
    }

    public void setNoPaginas(int noPaginas) {
        this.noPaginas = noPaginas;
    }

    //toString

    @Override
    public String toString() {
        return "Libros{" +
                "editorial='" + editorial + '\'' +
                ", género='" + género + '\'' +
                ", precio=" + precio +
                ", noPaginas=" + noPaginas +
                '}';
    }
}
