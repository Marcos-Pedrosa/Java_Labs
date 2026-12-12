package interfaces;

public class Mosquito extends Animal implements Volador{

	public Mosquito(double peso) {
		super(peso);
	}

	
	@Override
	public void despega() {
		System.out.println("Ptzzzzzz a poner huevos");
		
	}

	
	@Override
	public void aterriza() {
		System.out.println("Ptzzzzzz a picar");
	
	}
	

	@Override
	public void planea() {
		System.out.println("Ptzzzzzz a secas");
		
	}

	
	
	
	
}
