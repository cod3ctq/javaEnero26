//definimos las clases de los tubulares rectangulares

public class TubularesRectangulares {

    //definimos los atributos de la clase
    String claveBodega;
    int claveSistema;
    int calibre;
    String dimensiones;
    double peso;
    double longitud;

    //definimos el constructor vacio de la clase
    public TubularesRectangulares(){ }

    //definimos el contructor lleno de la clase

    public TubularesRectangulares(String claveBodega, int claveSistema, int calibre, String dimensiones, double peso, double longitud) {
        this.claveBodega = claveBodega;
        this.claveSistema = claveSistema;
        this.calibre = calibre;
        this.dimensiones = dimensiones;
        this.peso = peso;
        this.longitud = longitud;
    }

    //definimos los getters y setters de los atributos


    public String getClaveBodega() {
        return claveBodega;
    }

    public void setClaveBodega(String claveBodega) {
        this.claveBodega = claveBodega;
    }

    public int getClaveSistema() {
        return claveSistema;
    }

    public void setClaveSistema(int claveSistema) {
        this.claveSistema = claveSistema;
    }

    public int getCalibre() {
        return calibre;
    }

    public void setCalibre(int calibre) {
        this.calibre = calibre;
    }

    public String getDimensiones() {
        return dimensiones;
    }

    public void setDimensiones(String dimensiones) {
        this.dimensiones = dimensiones;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    //sobrecargamos el metodo toString para imprimir los datos del objeto

    @Override
    public String toString() {
        return "TubularesRectangulares{" +
                "claveBodega='" + claveBodega + '\'' +
                ", claveSistema=" + claveSistema +
                ", calibre=" + calibre +
                ", dimensiones='" + dimensiones + '\'' +
                ", peso=" + peso +
                ", longitud=" + longitud +
                '}';
    }
}
