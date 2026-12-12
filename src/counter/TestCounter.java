package counter;

import java.util.List;

public class TestCounter {

	public static void main(String[] args) {

		List<Ciudad> ciudades = List.of(
			new Ciudad("Santander", 10500),
			new Ciudad("Vigo", 11200),
			new Ciudad("Córdoba", 10850),
			new Ciudad("Pamplona", 11000),
			new Ciudad("Oviedo", 10750),
			new Ciudad("Salamanca", 11100),
			new Ciudad("Almería", 10900),
			new Ciudad("Burgos", 10650),
			new Ciudad("Huelva", 11050),
			new Ciudad("Lugo", 10300));

		ciudades.forEach(System.out::println);
		System.out.println();

		for (Ciudad ciudad : ciudades) {
			long consumoTotal = 0;

			for (Counter counter : ciudad.getListaCounters()) {
				counter.increment25Vueltas();
				consumoTotal += counter.getValue();
			}
			System.out.println("Consumo total de " + ciudad.getNombre() + ": " + consumoTotal + ".");
		}

		// Lo mismo con streams: consumo total de todas las ciudades
		long total = ciudades.stream()
				.flatMap(c -> c.getListaCounters().stream())
				.mapToLong(Counter::getValue)
				.sum();
		System.out.println("\nConsumo total de todas las ciudades: " + total + ".");
	}
}
