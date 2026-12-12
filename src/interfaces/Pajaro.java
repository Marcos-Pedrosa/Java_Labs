package interfaces;

public class Pajaro extends Animal implements Volador{

	public Pajaro(double peso) {
		super(peso);
	}


	@Override
	public void despega() {
		System.out.println("Pio pioooo!!!");
	}

	@Override
	public void aterriza() {
		System.out.println("Pio pio..!");
		
	}

	@Override
	public void planea() {
		System.out.println("Piooooo!");
		
	}

	
	
	
}
