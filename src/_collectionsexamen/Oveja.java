package _collectionsexamen;

import java.util.Random;

public class Oveja extends Animal{
	
	private boolean lana;
	
	private static String[] nombreOvejas = {"Dolly", "Nube", "Lana", "Algodón", "Blanquita", "Copito", "Mimosa",
			"Pelusa", "Estrella", "Mariposa", "Lili", "Rosita", "Clara", "Bella"		
	};
	
	private static Random random = new Random();

	public Oveja(String nombre, double peso, Pelaje pelaje, boolean lana) {
		super(nombre, peso, pelaje);
		this.lana = lana;
	}
	
	public Oveja() {
			super(nombreOvejas[random.nextInt(nombreOvejas.length)],
					10 + random.nextInt(90),
					Pelaje.values()[random.nextInt(Pelaje.values().length)]);
			this.lana = random.nextBoolean();
	}
			

}
