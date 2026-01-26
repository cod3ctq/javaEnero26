public class Main {
    static void main(String[] args) {
        //crear un objeto de una clase

        //clase  ref/obj  nuevo constructor
        Monitor m1 = new Monitor();
        m1.setMarca("Samsung");
       m1.setTamano(32.5);
        m1.setTipo("OLED");
        m1.setPrecio(3200);
        m1.setResolucion("Full HD");
        System.out.println(m1);

        //Crear objeto lleno desde el principio
        //forma: cantidad, tipo y el orden de los argumentos
        Monitor m2 = new Monitor(32, "HD", "OLED", "Samsung",2800);
        System.out.println(m2);

        Pelicula peli = new Pelicula();
        peli.setNombre("Rapidos y furisos");
        peli.setCategoria("Acción, drama, suspenso");
        peli.setReparto("VinDisel, DAwney Johnson");
        peli.setSinopsis("carreras, robos");
        peli.setDuracion(180);
        peli.setCalificacion(4.5);
        peli.setDisponible(true);
        System.out.println(peli);

        Pelicula peli2 = new Pelicula("Golpe bajo","drama,comedia","Adam Sandler",
                "una estrella de futbol es encarcelado",
                120,4.4,true);
        System.out.println(peli2);
        System.out.println("Duracion: " + peli2. getDuracion());

    }


}