public class Main{
    public static void main(String[] args){
        //crer un objeto de una clase
        //Clase ref/obj = new Constructor
        Monitor m1 = new Monitor();
        m1.setMarca("Sony");
        m1.setTamaño(32.5);
        m1.setPrecio(3200.30);
        m1.setTipo("OLED");
        m1.setResolucion("Full HD");

        System.out.println(m1);

        //crear un objeto desde el inicio
        //forma: cantidad, tipo y el orden de los argumentos
        Monitor m2 = new Monitor(34.5,"4K", "TCL", "IPS",3000);
        System.out.println(m2);

        //Ver o extraer el valor de una propiedad especifica
        //suponiendo que solo quiero imprimir la marca del monitor 1(m1)

        System.out.println("Marca de la m1= "+m1.getMarca());
        System.out.println("Precio del monitor m1= "+m1.getPrecio());

        //invocar un metodo que devuelve
        System.out.println("Tamaño del m1= "+m1.getTamaño());
        //System.out.println("Resolucion del m1= "+m1.setResolucion());
/* en java hay dos tipos de metodos:
Los que develven algo, en su nterior esta la palabra reservada return ademas de que despues del public
llevan el tipo de dato del valor que devuelven
public int, public String, public Double, etc.

Los que no devuelven ada o devuelven vacio
en su interior no existe la palabra reservada return
siempre se defienen como public void.
 */



    }
}
