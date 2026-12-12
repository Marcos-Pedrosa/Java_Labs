package _collections;

public enum Marca {

	WV("Volkswagen"),
	BM("BMW"),
	SE("SEAT"),
	FO("FORD"),
	KI("KIA");
	
	
	String marcaCoche;

	private Marca(String marcaCoche) {
		this.marcaCoche = marcaCoche;
	}
	
	public String getMarcaCoche() {
		return marcaCoche;
	}
	
	@Override
	public String toString() {
		return marcaCoche;
	}
	
	
}
