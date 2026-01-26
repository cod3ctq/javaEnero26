public class Camioneta {

    String marca,modelo,motor,cilindros,tipotraccion,tipocabina;
    int año,toneladasCapCarga;
    double kmRendimiento,litrosGasolinaCapTanque;


    //Constructores
    public Camioneta() {

    }

    public Camioneta(String marca,
                     String modelo,
                     int año,
                     String tipocabina,
                     String tipotraccion,
                     String motor,
                     String cilindros,
                     int toneladasCapCarga,
                     double kmRendimiento,
                     double litrosGasolinaCapTanque) {
        this.marca = marca;
        this.modelo = modelo;
        this.tipotraccion = tipotraccion;
        this.tipocabina = tipocabina;
        this.año = año;
        this.cilindros = cilindros;
        this.toneladasCapCarga = toneladasCapCarga;
        this.motor = motor;
        this.kmRendimiento = kmRendimiento;
        this.litrosGasolinaCapTanque = litrosGasolinaCapTanque;
    }
    //Geters an Seters

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTipotraccion() {
        return tipotraccion;
    }

    public void setTipotraccion(String tipotraccion) {
        this.tipotraccion = tipotraccion;
    }

    public String getTipocabina() {
        return tipocabina;
    }

    public void setTipocabina(String tipocabina) {
        this.tipocabina = tipocabina;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getCilindros() {
        return cilindros;
    }

    public void setCilindros(String cilindros) {
        this.cilindros = cilindros;
    }

    public int getToneladasCapCarga() {
        return toneladasCapCarga;
    }

    public void setToneladasCapCarga(int toneladasCapCarga) {
        this.toneladasCapCarga = toneladasCapCarga;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public double getKmRendimiento() {
        return kmRendimiento;
    }

    public void setKmRendimiento(double kmRendimiento) {
        this.kmRendimiento = kmRendimiento;
    }

    public double getLitrosGasolinaCapTanque() {
        return litrosGasolinaCapTanque;
    }

    public void setLitrosGasolinaCapTanque(double litrosGasolinaCapTanque) {
        this.litrosGasolinaCapTanque = litrosGasolinaCapTanque;
    }

    @Override
    public String toString() {
        return "Camioneta{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", motor='" + motor + '\'' +
                ", cilindros='" + cilindros + '\'' +
                ", tipotraccion='" + tipotraccion + '\'' +
                ", tipocabina='" + tipocabina + '\'' +
                ", año=" + año +
                ", toneladasCapCarga=" + toneladasCapCarga +
                ", kmRendimiento=" + kmRendimiento +
                ", litrosGasolinaCapTanque=" + litrosGasolinaCapTanque +
                '}';
    }
}
