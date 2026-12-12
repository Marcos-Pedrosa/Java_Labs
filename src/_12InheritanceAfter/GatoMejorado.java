package _12InheritanceAfter;

public class GatoMejorado extends AnimalMejorado{
	
	private boolean cascabel;

	
	public GatoMejorado(double peso, String color, boolean cascabel) {
		super(peso, color);
		this.cascabel = cascabel;
	}
	
	public boolean tieneCascabel() {
		return cascabel;
	}

	
	@Override
	public void identificar() {
		super.identificar();
		System.out.print("GATO MEJORADO");
	}




}
