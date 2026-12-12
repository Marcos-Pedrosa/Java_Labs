package interfaces;

public class Gato extends Animal implements Mascota{

	public Gato(double peso) {
		super(peso);
	}

	@Override
	public void acariciar() {
		System.out.println("Miau miau");
	}

	
}
