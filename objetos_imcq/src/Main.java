//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //estructura normal
// clase ref/obj operador valor
//String mensaje = "jaidai";
// clase obj operador constructor
/*monitor m1 = new monitor();

m1.setMarca("sony");
m1.setTamaño(32.5);
m1.setPrecio(3200.30);
m1.setTipo("oled");
m1.setResolucion("full hd");
        System.out.println(m1);
//crear un objeto lleno dedde el inicio
// forma: cantidad, tipo y e orden de los argumtnos

         monitor m2= new monitor(34.5, "4k","TCL","IPS",3200);
        System.out.println(m2);
//ver o extraer el valor de una propieda especifica
        System.out.println("Marca de la m1"+m1.getMarca());
        System.out.println("precio de la m1"+m1.getPrecio());*/
 tequila t1 = new tequila();
 t1.setMarca("jose cuervo");
 t1.setPrecio(360.00);
 t1.setEdicion("bicentenario");
 t1.setTipo("reposado");
 t1.setTamaño("750 ml");
        System.out.println(t1);
tequila t2= new tequila(1100.00,"cristalino","Don Julio","750 ml","normal");
        System.out.println(t2);
//invoca un metodo que devuelve
        System.out.println("Marca del tequila..."+t1.getMarca());
        System.out.println("precio del tequila..."+t1.getPrecio());

        //en java hay 2 tipos de mtodo:
        //los que devuelven algo, ensu interio esta la palabra reservada return ademas de que despues
        //el public llevan el tipo de dato del valor que devuelven, public int, strng, double, etc
        // y los que no devuelven nadao vacio
        //en su interior no existe la palabra reservada return siempre se definen como public void

    }
}