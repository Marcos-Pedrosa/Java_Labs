package TestGeneric1;

public class Pareja <D, T>{
	
	private D dato1;
	private T dato2;
	
	
	
	public Pareja(D dato1, T dato2) {
		this.dato1 = dato1;
		this.dato2 = dato2;
	}



	@Override
	public String toString() {
		return "======== Parejas ========\n" + dato1 + dato2;
	}
	
	
	

	
	
	
	

	
	
}
