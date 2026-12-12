package _12InheritanceAfter;

public class OsoMejorado extends AnimalMejorado{
	
	
	public OsoMejorado (double peso, String color) {
		super(peso, color);

	}



	public void rugir(int n) {
		for (int i = 0; i < n; i++) {
			System.out.print("grr! ");
		}
	}
	
	@Override
	public void identificar() {
		super.identificar();
		System.out.print("OSO");
	}
	

}
