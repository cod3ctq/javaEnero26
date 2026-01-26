public class clasemoto {
    double precio;
    double cilindrada;
    String color;
    String version;
    String potencia;
    String Redimiento;


    public clasemoto(){}

    public clasemoto(double precio, double cilindrada, String color, String version, String potencia, String redimiento) {
        this.precio = precio;
        this.cilindrada = cilindrada;
        this.color = color;
        this.version = version;
        this.potencia = potencia;
        Redimiento = redimiento;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(double cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getVesion() {
        return version;
    }

    public void setVesion(String vesion) {
        this.version = vesion;
    }

    public String getPotencia() {
        return potencia;
    }

    public void setPotencia(String potencia) {
        this.potencia = potencia;
    }

    public String getRedimiento() {
        return Redimiento;
    }

    @Override
    public String toString() {
        return "clasemoto{" +
                "precio=" + precio +
                ", cilindrada=" + cilindrada +
                ", color='" + color + '\'' +
                ", vesion='" + version + '\'' +
                ", potencia='" + potencia + '\'' +
                ", Redimiento='" + Redimiento + '\'' +
                '}';
    }

    public void setRedimiento(String redimiento) {
        Redimiento = redimiento;


    }
}
