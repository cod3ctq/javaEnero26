//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Clase ref/obj = valor;
        String mensaje = "rstgertert";

        //Crear un objeto de una clase
        //Clase ref/obj = new Constructor;
        Monitor m1 = new Monitor();
        m1.setMarca("Sony");
        m1.setTamaño(32.5);
        m1.setPrecio(3200.30);
        m1.setTipo("OLED");
        m1.setResolucion("Full HD");

        System.out.println(m1);

        //Crear un objeto lleno desde el inicio
        //Forma: Cantidad, tipo y el orden de los argumentos

        Monitor m2 = new Monitor(34.5,"4K","TCL","IPS",3000);
        System.out.println(m2);

        //Ver o extraer el valor de una propiedad especifica

        System.out.println("Marca de la m1 = " + m1.getMarca());
        System.out.println("Precio de la m1 = " + m1.getPrecio());

        //-----------------  Crear una clase modelando lo que ustedes quieren


        //Invoca un metodo que devuelve
        System.out.println("Tamaño del m1: "+m1.getTamaño());

        //System.out.println("Resolucion del m1: "+m1.setResolucion());

        //En Java hay 2 tipos de metodos:
        //Los que devuelven algo, en su interior esta la palabra reservada return ademas de que despues del public
        //llevan el tipo de dato del valor que devuelven
        //public int, public String, public double, etc.

        //Los que no devuelven nada o devuelven vacio
        //En su interior no existe la palabra reservada return
        //siempre se definen como public void

    }
}
