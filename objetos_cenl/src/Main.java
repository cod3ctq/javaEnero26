//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Clase ref/obj = valor
        String mensaje = "rstget";

        //Crear un objeto de una clase
        //Clase ref/obj = new Constructor;
        Monitor m1  =   new Monitor();
        m1.setMarca("Sony");
        m1.setTamaño(32.5);
        m1.setPrecio(3200.3);
        m1.setTipo("OLED");
        m1.setResolucion("Full HD");

        //System.out.println(m1);

        //Crear un objeto lleno desde el inicio
        //Forma: Cantidad, tipo, y el orden de los argumentos

        Monitor m2  =   new Monitor(34.5, "4K", "TCL","IPS",3000.3);
        //System.out.println(m2);

        //Ver o extraer una propiedad especifica

       // System.out.println("Marca de la m1= "+m1.getMarca());

        Laptop l1 = new Laptop(" 512 GB", "intel i5, 11th generation", "Nvidia RTX 3050", "Windows11", 15.6, 15000.0);

        System.out.println(l1);
        System.out.println("el procesador es: "+ l1.getProcesador());
    }

    /*En Java hay dos tipos de metodos
     Los que devuelven algo, en su interior esta la palabra reservada return ademas de que despues del public
     llevan el tipo de dato del valor que devuelven
     public string, public int, public double, etc

    Los quje no devuelven nada o devuelven vacio
    En su interior no existe la palabra reservada return
    siempre se define como public void*/
}