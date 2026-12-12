package TestGeneric2;

public class Trio <R, S, T>{
	
	private R elemento1;
	private S elemento2;
	private T elemento3;
	
	



	public Trio(R elemento1, S elemento2, T elemento3) {
		this.elemento1 = elemento1;
		this.elemento2 = elemento2;
		this.elemento3 = elemento3;
	}





	@Override
	public String toString() {
		return "Trio [elemento1=" + elemento1 + ", elemento2=" + elemento2 + ", elemento3=" + elemento3 + "]";
	}
	
	
	
	
	

}
