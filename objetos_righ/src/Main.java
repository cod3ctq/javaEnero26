//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Clase ref/obj = valor
        String mensaje = "fsdgdgffd";

        //Crear un objeto de una clase
        //clase ref/obj = new constructor;
        Monitor m1 = new Monitor();

        m1.setMarca("Sony");
        m1.setTamanio(32.5);
        m1.setPrecio(3200.99);
        m1.setTipo("OLED");
        m1.setResolucion("Full HD");

        System.out.println(m1);

        //crear un objeto lleno desde el inicio
        //Forma: cantidad, tipo y orden de los argumentos

        Monitor m2 = new Monitor(34.5, "4k","TCL","IPS",3000);
        System.out.println(m2);

        System.out.println("Marca de la m1: " + m1.getMarca());
        System.out.println("Precio de la m2: " + m2.getPrecio());


        //crear una clase modelando un objeto que quieras
        //creamos una instancia del objeto tubulares rectangulares

        TubularesRectangulares tubular1 = new TubularesRectangulares();
        tubular1.setClaveBodega("R200");
        tubular1.setClaveSistema(146);
        tubular1.setCalibre(18);
        tubular1.setDimensiones("2\" X 1\"");
        tubular1.setPeso(7.8);
        tubular1.setLongitud(6);

        TubularesRectangulares tubular2 = new TubularesRectangulares("R225", 111, 20,"2 1/4\" X 3/4\"", 8.5,6);

        System.out.println(tubular1);
        System.out.println(tubular2);

        TubularesRectangulares tubular3 = new TubularesRectangulares("R300", 173, 22,"3\" X 1 1/2\"", 9.6,6);
        System.out.println(tubular3);
    }

    /*  En java hay 2 tipos de metodos:
    los que devuelven algo, en su interior esta la palabra reservada "RETURN",
     ademas de que despues del public llevan el tipo de dato que devbuelven.
     ejemplo; public in, public double, etc

     los que no devuelven un valor tienen la palabra "VOID"
     */
}