package interfaces;

public class Perro extends Animal implements Mascota{

	public Perro(double peso) {
		super(peso);
	}

	@Override
	public void acariciar() {
		System.out.println("Guau guau");
	}

}
