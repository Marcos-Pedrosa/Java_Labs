package _12InheritanceAfter;

public abstract class AnimalMejorado {

	protected double peso;
	protected String color;
	
	
	public double getPeso() {
		return peso;
	}
	
	public String getColor() {
		return color;
	}
	
	public AnimalMejorado(double peso, String color) {
		this.peso = peso;
		this.color = color;
	}
	
	
	public void identificar() {
		System.out.print("Soy un ");
		
	}

	
}
