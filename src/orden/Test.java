package orden;

import java.util.List;

public class Test {

	public static void main(String[] args) {

		List<Persona> personas = GestorPersonas.cargarDatos();

		System.out.println("Por nombre:");
		GestorPersonas.listarPorNombre(personas);

		System.out.println("\nPor apellido:");
		GestorPersonas.listarPorApellido(personas);

		System.out.println("\nPor edad:");
		GestorPersonas.listarPorEdad(personas);

		System.out.println("\nPor DNI:");
		GestorPersonas.listarPorDNI(personas);
	}
}
