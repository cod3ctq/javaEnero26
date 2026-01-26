public class Pelicula {

    String nombre;
    String categoria;
    String reparto;
    String sinopsis;
    int duracion;
    double calificacion;
    boolean disponible;


    public Pelicula() {
    }

    public Pelicula(String nombre, String categoria, String reparto, String sinopsis,
                    int duracion, double calificacion, boolean disponible) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.reparto = reparto;
        this.sinopsis = sinopsis;
        this.duracion = duracion;
        this.calificacion = calificacion;
        this.disponible = disponible;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getReparto() {
        return reparto;
    }

    public void setReparto(String reparto) {
        this.reparto = reparto;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", reparto='" + reparto + '\'' +
                ", sinopsis='" + sinopsis + '\'' +
                ", duracion=" + duracion +
                ", calificacion=" + calificacion +
                ", disponible=" + disponible +
                '}';
    }
}

