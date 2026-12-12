package interfaces;

public class Loro extends Animal implements Mascota, Volador{

	public Loro(double peso) {
		super(peso);
	}

	@Override
	public void despega() {
		System.out.println("A volar!");
	}

	@Override
	public void aterriza() {
		System.out.println("A aterrizar!");
	}

	@Override
	public void planea() {
		System.out.println("A planear!");
	}

	@Override
	public void acariciar() {
		System.out.println("Gracias");
	}

}
