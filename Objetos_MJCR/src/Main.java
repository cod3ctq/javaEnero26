//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Clase ref/obj = valor;
        String mensaje = "asdasd";

        //Crear un objeto de una clase
        //Clase ref/obj = new Constructor
        Monitor m1 = new Monitor();
        //m1.marca="Sony";
        m1.setMarca("Sony");
        m1.setTamaño(21.5);
        m1.setPrecio(3200.30);
        m1.setTipo("OLED");
        m1.setResolusion("FULL HD");
        System.out.println(m1);


        //Crear un constructor lleno desde el inicio
        //Forma: Cantidad, tipo y el orden de los argumentos.

        Monitor m2 = new Monitor(34.5, "4K","TCL","IPS", 3000);
        System.out.println(m2);


        //Ver o extraer el valor de una propiedad especifica.
        System.out.println("marca"+m1.getMarca());

        Camioneta c1 = new Camioneta("Toyota","Tundra",2004,"Cabina y media","4x4","3.8","V8",3,13.7,50);
        System.out.println(c1);

    }
}