package _12Inheritance;

public class _1_OverviewBefore {

	
	public static void main(String args[]) {
		
		Animal a1 = new Animal(250);
		a1.identificar();
		System.out.printf(" y peso %.1f Kg. \n" , a1.getPeso());
		System.out.println(a1.getPeso());
		
		Gato g = new Gato(6);
		g.identificar();
		System.out.printf(" y peso %.1f Kg. \n" , g.getPeso());
		
		Perro p = new Perro(40.5);
		p.identificar();
		System.out.printf(" y peso %.1f Kg. \n" , p.getPeso());
	}
}
