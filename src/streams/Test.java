package streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class Test {

	public static void main(String[] args) {

		List<Author> authors = new ArrayList<>();
		authors.add(new Author(27, "Machado", Gender.MALE));
		authors.add(new Author(47, "de Castro", Gender.FEMALE));
		authors.add(new Author(32, "Cervantes", Gender.MALE));
		
		List<Book> library = new ArrayList<>();
		library.add(new Book("Libro 1", authors.get(0)));
		library.add(new Book("Libro 2", authors.get(1)));
		library.add(new Book("Libro 3", authors.get(2)));
		library.add(new Book("Libro 4", authors.get(0)));
		library.add(new Book("Libro 5", authors.get(0)));
		library.add(new Book("Libro 6", authors.get(1)));
		library.add(new Book("Libro 7", authors.get(1)));
		library.add(new Book("Libro 8", authors.get(1)));
		library.add(new Book("Libro 9", authors.get(2)));
		library.add(new Book("Libro 10", authors.get(2)));
		library.add(new Book("Libro 11", authors.get(0)));
		library.add(new Book("Libro 12", authors.get(0)));
		
		
		library.stream()
		.filter(a -> a.getAuthor().getGender() == Gender.FEMALE)
		.map(a -> a.getTitle())
		.sorted(Comparator.comparingInt(String::length))
		.forEach(s -> System.out.println(s));
		
		
		System.out.println();

		library.stream()
		.filter(book -> book.getAuthor().getAge() > 30)
		.map(b -> b.getTitle())
		.sorted(Comparator.comparingInt(String::length))
		.forEach(s -> System.out.println(s));
		System.out.println();
			   
		library.stream()
		.map(Book::getAuthor)
		.map(Author::getSurname)
		.sorted(Comparator.comparingInt(String::length))
		.forEach(s -> System.out.println(s));
		System.out.println();
		
		library.stream()
		.map(b -> b.getAuthor().getSurname())
		.distinct()
		.sorted(Comparator.comparingInt(String::length))
		.forEach(s -> System.out.println(s));
		
		
		int sumaEdades = library.stream()
		.limit(5)
		.map(b -> b.getAuthor())
		.distinct()
		.map(a -> a.getAge())
		.reduce(0, (n1, n2) -> n1 + n2);
	
		
		System.out.println(sumaEdades);
		
	}

}
