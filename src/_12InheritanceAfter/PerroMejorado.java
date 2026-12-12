package _12InheritanceAfter;

public class PerroMejorado extends AnimalMejorado {

	public PerroMejorado(double peso, String color) {
		super(peso, color);
	}

	@Override
	public void identificar() {
		super.identificar();
		System.out.print("PERRO MEJORADO");
	}
}
