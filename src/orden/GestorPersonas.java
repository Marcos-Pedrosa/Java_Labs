package orden;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestorPersonas {

	private GestorPersonas() {}

	
	public static List<Persona> cargarDatos(){
		
		List<Persona> personas = new ArrayList<>();
		
		personas.add(new Persona("Juan", "Pérez", 25, "12345678A"));
		personas.add(new Persona("Ana", "García", 30, "23456789B"));
		personas.add(new Persona("Luis", "Martínez", 22, "34567890C"));
		personas.add(new Persona("Juan", "García", 28, "45678901D"));
		personas.add(new Persona("Marta", "Pérez", 35, "56789012E"));
		personas.add(new Persona("Carlos", "López", 40, "67890123F"));
		personas.add(new Persona("Ana", "Martínez", 27, "78901234G"));
		personas.add(new Persona("Luis", "Pérez", 22, "89012345H"));
		personas.add(new Persona("Elena", "García", 30, "90123456I"));
		personas.add(new Persona("Carlos", "Pérez", 40, "01234567J"));
		
		return personas;

	}
	
	
	public static void listarPorNombre(List<Persona> personas) {
		listarOrdenado(personas, Comparator.comparing(Persona::getNombre));
	}
	
	public static void listarPorApellido(List<Persona> personas) {
		listarOrdenado(personas, Comparator.comparing(Persona::getApellidos));
	}
	
	public static void listarPorEdad(List<Persona> personas) {
		listarOrdenado(personas, Comparator.comparingInt(Persona::getEdad));
	}
	
	public static void listarPorDNI(List<Persona> personas) {
		listarOrdenado(personas, Comparator.comparing(Persona::getDni));
	}
	
	private static void listarOrdenado(List<Persona> personas, Comparator<Persona> criterio) {
		personas.sort(criterio);
		personas.forEach(System.out::println);
	}
}
