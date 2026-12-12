package Universo;

public class Test {

	public static void main(String[] args) {

		Planeta tierra = new Planeta("Tierra");

		Persona p1 = new Persona("Alex", "Domínguez", "Ruiz", 12345678, 2000, 'M', tierra);
		Persona p2 = new Persona("Lucía", "García", "López", 87654321, 1998, 'F', tierra);

		System.out.println(p1);
		System.out.println(p2);
	}
}
