package counter;

import java.util.ArrayList;
import java.util.List;

public class Ciudad {

	private final String nombre;
	private final List<Counter> listaCounters = new ArrayList<>();

	public Ciudad(String nombre, int numCounters) {
		this.nombre = nombre;
		for (int i = 0; i < numCounters; i++) {
			listaCounters.add(new Counter());
		}
	}

	public List<Counter> getListaCounters() {
		return listaCounters;
	}

	public String getNombre() {
		return nombre;
	}

	@Override
	public String toString() {
		return "Ciudad [nombre=" + nombre + ", contadores=" + listaCounters.size() + "]";
	}
}
