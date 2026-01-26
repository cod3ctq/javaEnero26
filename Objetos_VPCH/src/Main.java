//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Clse objeto = valor;
        String mensaje = "nnjm";

        //Crear un objeto de una clase
        //Clase ref/obj = new Constructor;
        Monitor m1=new Monitor();

        m1.setMarca("Sony");
        m1.setTamaño(32.5);
        m1.setPrecio(3200.30);
        m1.setTipo("OLED");
        m1.setResolución("Full HD");

        System.out.println(m1);

        //Crear un objeto lleno desde el inicio
        //Forma: cantidad, tipo y el orden de los argumentos

        Monitor m2 = new  Monitor (34.5,"4K","TCL","IPS",3000);
        System.out.println(m2);

        //Ver o extraer el valor de una propiedad espeifica

        System.out.println("Marca de la m1 ="  +m1.getMarca());
        System.out.println("Precio de la m1= " +m1.getPrecio());

        //-------------Crear un clase modelando lo que yo quiera

        //Invoca un metodo que devuelve algo
        System.out.println("Tamaño del m1:   "+m1.getTamaño());

        //System.out.println("Resolución del m1:   "+m1.setResolución());

        //En Java hay dos tipos de metodos:
        //Los que devuelven algo, en su interior esta la palabra reservada return y ademas de que despues
        //del public llevan el tipo de dato del valor que devuelven
        //public int, public String, public double, etc.

        //Los que no devuelven nada o devuelven vacio
        //En su interior no existe la palabra reservada return
        //Siempre se definen como public void
    }
}