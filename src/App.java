public class App {
    public static void main(String[] args) {
        Publicacion l1 = new Libro("L001", "El Quijote", 2005, "Miguel de Cervantes");
        Publicacion l2 = new Libro("L002", "1984", 2010, "George Orwell");
        Publicacion r1 = new Revista("R001", "National Geographic", 2022, 150);

        Publicacion[] lista = {l1, l2, r1};

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.ordenarPorAnio(lista);
        System.out.println(" Publicaciones ordenadas por año:");
        for (Publicacion p : lista) {
            System.out.println(p.mostrarDatos());
        }

        try {
            Publicacion encontrada = biblioteca.buscarPorTitulo(lista, "1984");
            System.out.println("\n Encontrada: " + encontrada.mostrarDatos());
        } catch (PublicacionNoEncontradaException e) {
            System.out.println(e.getMessage());
        }

        Usuario usuario = new Usuario("Matías", lista);
        System.out.println();
        usuario.mostrarPrestamos();

        System.out.println("\n Tipos de préstamo:");
        for (Publicacion p : lista) {
            if (p instanceof Prestamo) {
                System.out.println(p.getTitulo() + " → " + ((Prestamo)p).tipoPrestamo());
            }
        }
    }
}
