import javax.management.monitor.Monitor;
import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //clase ref/objt= valor;
        String mensaje = "rstgertert";


        //Crear un objeto de una clase
        //CLase ref/obj = new constructor;
        monitor a1 = new monitor();
        a1.setMarca("Sony");
        a1.setTamaño(32.5);
        a1.setPrecio(3200.00);
        a1.setTipo("OLED");
        a1.setResolucion("FULL HD");

        System.out.println(a1);

        //Crear yn objeto lleno desde el inicio
        //Forma; Cantidad tipo y el orden de los argumentos.

        monitor a2 = new monitor(34.5,"4k","TCL","IPS",3000);
        System.out.println(a2);


        //Ver o extraer el valor de una propiedad especifica

        System.out.println("Marca de a1 =" + a1.getMarca());
        System.out.println("Precio de a1 =" + a1.getPrecio());


        //----------Crea una clase modelando lo que ustedes quieren.


        clasemoto m1=new clasemoto();
        m1.setCilindrada(310);
        m1.setColor("blanco");
        m1.setPotencia("156 hp");
        m1.setPrecio(150000.00);
        m1.setVesion("GS 310 ADVENTURE");
        m1.setRedimiento("350 KILOMETROS POR LITRO");

        clasemoto m2=new clasemoto(2000.00,750,"negro","GS 750 ADVENTURE","300 HP", "200 KILOMETROS POR LITRO");
        System.out.println("Cilindrada m1="+m1.getCilindrada());
        System.out.println("Cilindrada m1="+m2.getCilindrada());


        //En java hay dos tipos de metodos;
        //Los que devuelven algo, en su interior esta la palabra reservada return ademas de que despues del public
        //Llevan el tipo de dato del valor que deuvelven.
        //public int, public string, public double, etc.

        //los que no devuelven nada o devuelven vacio
        //en su interior no existe la palabra reservada
        //siempre se define como public void











        }
    }
