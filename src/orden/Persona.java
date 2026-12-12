package orden;

public class Persona implements Comparable<Persona> {

	private final String nombre;
	private final String apellidos;
	private final String dni;
	private final int edad;

	public Persona(String nombre, String apellidos, int edad, String dni) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
		this.dni = dni;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public String getDni() {
		return dni;
	}

	public int getEdad() {
		return edad;
	}

	@Override
	public String toString() {
		return nombre + " " + apellidos + " | Edad: " + edad + " | DNI: " + dni;
	}

	/** Orden natural: por nombre y, a igualdad, por apellidos. */
	@Override
	public int compareTo(Persona otra) {
		int resultado = this.nombre.compareTo(otra.nombre);
		if (resultado == 0) {
			return this.apellidos.compareTo(otra.apellidos);
		}
		return resultado;
	}
}
