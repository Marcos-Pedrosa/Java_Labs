package _collections;

public enum Color {

	RO("Rojo"),
	NA("Naranja"),
	AM("Amarillo"),
	VE("Verde"),
	AZ("Azul"),
	IN("Índigo"),
	VI("Violeta");
	
	String nombreColor;
	
	private Color(String nombreColor) {
		
		this.nombreColor = nombreColor;
		
		
	}

	public String getNombreColor() {
		return nombreColor;
	}
	
	
	@Override
	public String toString() {
		return nombreColor;
	}
	
	
}
