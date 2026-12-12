package Universo;

import java.time.Year;

public class Persona {

	private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";
	private static long nextPersonaID = 0;

	private final int personaID;
	private final String nombre;
	private final String primerApellido;
	private final String segundoApellido;
	private final int dniSinLetra;
	private final int anioNacimiento;
	private final char genero;
	private final Planeta planeta;

	public Persona(String nombre, String primerApellido, String segundoApellido,
			int dniSinLetra, int anioNacimiento, char genero, Planeta planeta) {
		this.personaID = (int) ++nextPersonaID;
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.segundoApellido = segundoApellido;
		this.dniSinLetra = dniSinLetra;
		this.anioNacimiento = anioNacimiento;
		this.genero = genero;
		this.planeta = planeta;
	}

	/** La letra del DNI se calcula a partir del número (resto de dividir entre 23). */
	public char getLetraDNI() {
		return LETRAS_DNI.charAt(dniSinLetra % 23);
	}

	public String getDNI() {
		return String.format("%08d%c", dniSinLetra, getLetraDNI());
	}

	public int getEdad() {
		return Year.now().getValue() - anioNacimiento;
	}

	@Override
	public String toString() {
		return String.format("#%d %s %s %s (%c), DNI %s, %d años, planeta %s",
				personaID, nombre, primerApellido, segundoApellido, genero,
				getDNI(), getEdad(), planeta);
	}
}
