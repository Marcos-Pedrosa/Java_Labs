package _12Inheritance;

public class Animal {

	private double peso;
	
	
	public double getPeso() {
		return peso;
	}
	
	public Animal(double peso) {
		this.peso = peso;
	}
	
	
	public void identificar() {
		System.out.print("Soy un ANIMAL");
		
	}
	
}
