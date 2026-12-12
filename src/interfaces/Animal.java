package interfaces;

public abstract class Animal implements HaceRuido{
	
	private double peso;

	public Animal(double peso) {
		this.peso = peso;
	}

	public double getPeso() {
		return peso;
	}

	@Override
	public void emitirSonido() {
		System.out.println(this.getClass().getSimpleName() + " hace ruido");
	}
	
	

}
