package TestGeneric1;

public class Test {

	public static void main(String[] args) {

		
		Persona p1 = new Persona("Alex", 26);
		Perro perr1 = new Perro("Max", 3);
		
		Pareja<Persona, Perro> pareja1 = new Pareja<>(p1,perr1);
		
		System.out.println(pareja1);
	}

}
