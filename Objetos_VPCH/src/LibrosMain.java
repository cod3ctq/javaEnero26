public class LibrosMain {

    public static void main(String[] args) {


        Libros l1=new Libros ();

        l1.setEditorial("Penguin Random House");
        l1.setGénero("Ficción");
        l1.setPrecio(500);
        l1.setNoPaginas(350);

        System.out.println(l1);

        //Crear objeto lleno

        Libros l2 = new Libros("Planeta","Terror",450,300);

        System.out.println(l2);

        Libros l3= new Libros("Salamandra","Novela Policial",800,500);

        Libros l4 = new Libros("Alfaguara", "Romance", 450,300);


        System.out.println("Editorial del l1="   +l1.getEditorial());
        System.out.println("Género del l2="   +l2.getGénero());
        System.out.println("Precio del l3="   +l3.getPrecio());
        System.out.println("No de Páginas del l4="    +l4.getNoPaginas());








    }
}
