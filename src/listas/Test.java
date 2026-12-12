package listas;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Test {

	public static void main(String[] args) {

		// --- Lista de libros ---
		List<String> libros = new ArrayList<>();
		libros.add("Cien años de soledad");
		libros.add("1984");
		libros.add("El Alquimista");
		libros.add("El Principito");
		libros.add("El retrato de Dorian Gray");

		for (String libro : libros) {
			System.out.println(libro);
		}

		System.out.println("\n===================\n");

		// --- 20 números aleatorios entre 1 y 100 ---
		Random r = new Random();
		List<Integer> num = new ArrayList<>();
		for (int i = 0; i < 20; i++) {
			num.add(r.nextInt(100) + 1);
		}
		System.out.println(num);
		mostrarEstadisticas(num);

		// --- Nos quedamos solo con los menores de 50 (recorrido inverso para poder borrar) ---
		for (int i = num.size() - 1; i >= 0; i--) {
			if (num.get(i) >= 50) {
				num.remove(i);
			}
		}

		System.out.println();
		System.out.println(num);
		mostrarEstadisticas(num);
	}

	private static void mostrarEstadisticas(List<Integer> numeros) {
		if (numeros.isEmpty()) {
			System.out.println("No hay números.");
			return;
		}

		int suma = 0;
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;

		for (int n : numeros) {
			suma += n;
			max = Math.max(max, n);
			min = Math.min(min, n);
		}

		System.out.println("Suma: " + suma);
		System.out.printf("Media: %.2f\n", (double) suma / numeros.size());
		System.out.println("Max: " + max);
		System.out.println("Min: " + min);
	}
}
