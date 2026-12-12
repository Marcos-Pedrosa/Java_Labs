package _collectionsexamen;

import java.util.Random;

public class Gallina extends Animal{
	
	private int huevos;
	
	private static String[] nombreGallinas = {"Clara", "Blanquita", "Rosita", "Pepa", "Margarita", "Lola", "Nina",
			"Gorda", "Dorada", "Pollita", "Cleo", "Lili", "Manchita", "Chispa"
			};
	
	private static Random random = new Random();	
	
	public Gallina(String nombre, double peso, Pelaje pelaje, int huevos) {
		super(nombre, peso, pelaje);
		this.huevos = huevos;
	}
	
	
	
	public Gallina() {
		super(nombreGallinas[random.nextInt(nombreGallinas.length)],
				1 + random.nextInt(3),
				Pelaje.values()[random.nextInt(Pelaje.values().length)]
				);
		
		this.huevos = random.nextInt(6);
	}
	
	
	
	
	



}
