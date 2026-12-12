package _collectionsexamen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Corral<T extends Animal> {

	private static int nextId = 0;

	private final int idCorral;
	private final String nombre;
	private final int capacidadMax;
	private final List<T> estancia = new ArrayList<>();

	public Corral(String nombre, int capacidadMax) {
		this.idCorral = nextId++;
		this.nombre = nombre;
		this.capacidadMax = capacidadMax;
	}

	public boolean entra(T a) {
		if (estancia.contains(a) || estancia.size() >= capacidadMax) {
			return false;
		}
		return estancia.add(a);
	}

	public boolean sale(T a) {
		boolean salio = estancia.remove(a);
		if (salio) {
			System.out.printf("Ha salido el animal %s\n", a);
		}
		return salio;
	}

	/** Número de animales de cada color de pelaje. */
	public Map<Pelaje, Integer> contarPorPelaje() {
		Map<Pelaje, Integer> conteo = new HashMap<>();
		for (T animal : estancia) {
			conteo.merge(animal.getPelaje(), 1, Integer::sum);
		}
		return conteo;
	}

	/** Número de animales de cada especie (Cerdo, Oveja...). */
	public Map<String, Integer> contarPorEspecie() {
		Map<String, Integer> conteo = new HashMap<>();
		for (T animal : estancia) {
			conteo.merge(animal.getClass().getSimpleName(), 1, Integer::sum);
		}
		return conteo;
	}

	@Override
	public String toString() {
		return String.format("Corral #%d '%s' (%d/%d): %s", idCorral, nombre,
				estancia.size(), capacidadMax, estancia);
	}
}
