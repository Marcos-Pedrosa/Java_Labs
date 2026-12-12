package MyBooks;

import java.util.function.Predicate;

public class Test {

	public static void main(String[] args) {

		Publicacion[] publicaciones = {
			new Libro("Cien años de soledad", "Gabriel García Márquez", 735, 3, false, 20.99),
			new Libro("El señor de los anillos", "J. R. R. Tolkien", 429, 5, false, 22.99),
			new Libro("1984", "George Orwell", 122, 9, false, 40.99),
			new Libro("Un mundo feliz", "Aldous Huxley", 270, 1, false, 25.99),
			new Libro("Orgullo y prejuicio", "Jane Austen", 340, 2, true, 12.99),
			new Libro("Crimen y castigo", "Fiódor Dostoyevski", 259, 3, false, 60.99),
			new Libro("Lolita", "Vladimir Nabokov", 300, 5, false, 27.99),
			new Libro("Ulises", "James Joyce", 400, 4, false, 42.99),
			new Libro("Madame Bovary", "Gustave Flaubert", 723, 9, true, 9.99),
			new Libro("En busca del tiempo perdido", "Marcel Proust", 374, 2, true, 9.99),
			new Revista("Top Gear Vol.12", 28, false, 3.50),
			new Revista("¡HOLA!", 10, true, 1.46),
			new Revista("National Geographic Vol.53", 37, false, 3.79),
			new Revista("ELLE", 16, true, 2.90),
			new Revista("GameStop", 18, false, 1.90)
		};

		listar("Todas las publicaciones, con ID y título",
				publicaciones, p -> true, false);
		listar("Libros, con ID y título",
				publicaciones, p -> p instanceof Libro, false);
		listar("Revistas, con ID y título",
				publicaciones, p -> p instanceof Revista, false);
		listar("Todas las publicaciones, con ID, título y precio",
				publicaciones, p -> true, true);
		listar("Libros con precio mayor de 20€",
				publicaciones, p -> p instanceof Libro && p.getPrecio() > 20, true);
		listar("Revistas con precio menor de 3€",
				publicaciones, p -> p instanceof Revista && p.getPrecio() < 3, true);

		System.out.println();
		System.out.println(publicaciones[7]);
		publicaciones[7].show();

		System.out.println();
		Publicacion revista = publicaciones[11]; // ¡HOLA!, 10 páginas, empieza en la 1
		for (int i = 0; i < 9; i++) {
			revista.leePagina(true);
		}
		revista.leePagina(true); // ya estaba terminada
	}

	private static void listar(String titulo, Publicacion[] publicaciones,
			Predicate<Publicacion> filtro, boolean conPrecio) {
		System.out.println();
		System.out.println(titulo);
		System.out.println("=".repeat(titulo.length()));

		for (Publicacion p : publicaciones) {
			if (!filtro.test(p)) {
				continue;
			}
			if (conPrecio) {
				System.out.printf("[%d, %s, %.2f]\n", p.getId(), p.getTitulo(), p.getPrecio());
			} else {
				System.out.printf("[%d, %s]\n", p.getId(), p.getTitulo());
			}
		}
	}
}
