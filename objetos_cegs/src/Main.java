//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Crear un onjeto de una Clase
        Monitor m1 = new Monitor();
        m1.setMarca("SONY");
        m1.setPrecio(3200.30);;
        m1.setTamaño(32.5);
        m1.setReslucion("Full HD");
        m1.setTipo("OLED");


        System.out.println(m1);

        //Crear un objeto lleno desde el inicio
        //FORMA: Cantidad, tipo y orden de los argumentos

        Monitor m2 =new Monitor(34.5,"4K","TCL","IPS",300);
        System.out.println(m2);

        System.out.println("Marca de la m1 ="+ m1.getMarca());
        System.out.println(("Precio de la m1 = " +m1.getPrecio()));

        //En JAVA hay 2 tipos de medotos
        //os que devuelven algo, en su interior esta la palabra reservada return.
        //ademas de que despues de public llevan el tipo de dado del valos que devuelven

        //los que no devuelven nada  o decuelven vacio
        //en su interior no existe la palabra reservada return
        //siempre se definen como public void





    }
}