package TurismoApp;

import java.util.List;

public class Test {

	public static void main(String[] args) {

		List<Alojamiento> alojamientos = List.of(
			new Hotel("Giralda Center", "Sevilla", 40, 95.0, 4),
			new Hostal("Casa Triana", "Sevilla", 12, 45.0),
			new Apartamento("Loft Alameda", "Sevilla", 2, 70.0));

		alojamientos.forEach(Alojamiento::show);
		System.out.println();

		Alojamiento hostal = alojamientos.get(1);
		System.out.println("Reservar 2 habitaciones: " + hostal.reservar(2));
		System.out.println("Reservar 20 habitaciones: " + hostal.reservar(20));
		hostal.show();
		System.out.println();

		for (Alojamiento a : alojamientos) {
			System.out.printf("%s: 1 habitación, 3 noches = %.2f€\n",
					a.getNombre(), a.precioTotal(1, 3));
		}
	}
}
