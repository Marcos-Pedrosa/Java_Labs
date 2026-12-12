package _collections;

public class Test {

	public static void main(String[] args) {

		Parking p1 = new Parking("Parking Este", 5);

		Coche[] coches = {
			new Coche(Marca.BM, Color.AM),
			new Coche(Marca.WV, Color.AZ),
			new Coche(Marca.KI, Color.IN),
			new Coche(),
			new Coche(Marca.BM, Color.AM),
			new Coche(),
			new Coche(Marca.SE, Color.RO)
		};

		// Los 5 primeros caben; el sexto y el séptimo encuentran el parking lleno
		for (Coche coche : coches) {
			p1.entraCoche(coche);
		}

		// Un coche que ya está dentro no puede volver a entrar
		p1.entraCoche(coches[0]);

		p1.saleCocheAleatorio();
		System.out.println();
		p1.reportParking();

		System.out.println();
		p1.vaciaParking();
		p1.vaciaParking();
		p1.saleCocheAleatorio();
	}
}
