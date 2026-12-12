package TestGeneric1;

public class Persona {
	
	private String nombre;
	private int edad;



	
	
	public Persona(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}





	@Override
	public String toString() {
		return "Persona: " + nombre + ", edad: " + edad + "\n";
	}
	
	

}
