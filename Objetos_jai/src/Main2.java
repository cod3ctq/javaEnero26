public class Main2 {
    public static void main(String[] args){

        Guitarra g1 = new Guitarra();

        g1.setMarca("Gibson");
        g1.setColor("Roja");
        g1.setNumerodecuerdas(6);
        g1.setTrastes(22);
        g1.setEscala(24.75);
        g1.setPrecio(42700);

        System.out.println(g1);

Guitarra g2 = new Guitarra("Ibanez","Negra",7,24,56.4,22000);

        System.out.println(g2);

        System.out.println("Marca de la g1= "+g1.getMarca());
        System.out.println("Marca de la g2= "+g2.getMarca());

        Guitarra g3 = new Guitarra("Fender","Verde",6,21,25.5,35000);
        System.out.println(g3);


    }
}
