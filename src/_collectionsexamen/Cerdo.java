package _collectionsexamen;

import java.util.Random;

public class Cerdo extends Animal{
	
	private boolean iberico;
	
	private static String[] nombreCerdos = { "Manolo", "Pepa", "Babe", "Chorizo", "Rosita", "Trufita", "Cletus",
			"Toribio", "Lulu", "Gordi", "Rocco", "Ferdinando", "Chanchito", "Panchito"
	};
	
	private static Random random = new Random();

	public Cerdo(String nombre, double peso, Pelaje pelaje, boolean iberico) {
		super(nombre, peso, pelaje);
		this.iberico = iberico;
	}
	
	public Cerdo() {
		super(nombreCerdos[random.nextInt(nombreCerdos.length)],
				20 + random.nextInt(160),
				Pelaje.values()[random.nextInt(Pelaje.values().length)]
						);
		
		this.iberico = random.nextBoolean();
	}

}
