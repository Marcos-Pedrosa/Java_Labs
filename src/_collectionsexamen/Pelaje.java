package _collectionsexamen;

public enum Pelaje {
	
	RO("Rojo"),
	BL("Blanco"),
	NE("Negro"),
	MA("Marrón"),
	GR("Gris");
	
	
	String colorPelaje;

	private Pelaje(String colorPelaje) {
		this.colorPelaje = colorPelaje;
	}
	

	public String getNombre() {
		return colorPelaje;
	}
	
	

}
