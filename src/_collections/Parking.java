package _collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Parking {

	private static final Random random = new Random();

	private final String nombre;
	private final int totalPlazas;
	private final List<Coche> listaCoches = new ArrayList<>();

	public Parking(String nombre, int totalPlazas) {
		this.nombre = nombre;
		this.totalPlazas = totalPlazas;
	}

	public boolean entraCoche(Coche c) {
		boolean hayPlazas = listaCoches.size() < totalPlazas;
		boolean puedeEntrar = hayPlazas && !listaCoches.contains(c);

		if (puedeEntrar) {
			listaCoches.add(c);
			System.out.println("Ha entrado: " + c);
		} else {
			System.out.println("No ha podido entrar: " + c);
		}
		return puedeEntrar;
	}

	public boolean saleCoche(Coche c) {
		return listaCoches.remove(c);
	}

	public boolean saleCocheAleatorio() {
		if (listaCoches.isEmpty()) {
			return false;
		}
		return saleCoche(listaCoches.get(random.nextInt(listaCoches.size())));
	}

	public boolean vaciaParking() {
		if (listaCoches.isEmpty()) {
			System.out.println("El Parking ya está vacío");
			return false;
		}
		listaCoches.clear();
		System.out.println("El Parking se ha vaciado");
		return true;
	}

	public void reportParking() {
		System.out.println("LISTADO DE COCHES");
		System.out.println("-----------------");
		System.out.printf("Parking: %s\n", nombre);
		for (Coche coche : listaCoches) {
			System.out.println(coche);
		}

		System.out.println();
		System.out.printf("Nº Total de Plazas Coches: %d\n", totalPlazas);
		System.out.printf("Nº Total de Coches: %d\n", listaCoches.size());
		System.out.printf("Nº de plazas libres: %d\n", totalPlazas - listaCoches.size());
	}
}
