package _collectionsexamen;

import java.util.Random;

public class Vaca extends Animal{
	
	private double litros;
	
	private static Random random = new Random();
	
	private static String[] nombresVacas = {
			"Pepa", "Lola", "Mancha", "Manchita", "Marta", "Ana", "Blanca",
			"Ana", "María", "Sandra", "Juanita", "Guapa", "Chica", "Paula"};
	
	
	

	public Vaca(String nombre, double peso, Pelaje pelaje, double litros) {
		super(nombre, peso, pelaje);
		this.litros = litros;
	}
	
	
	public Vaca() {
		
		super(nombresVacas[random.nextInt(nombresVacas.length)],
				200 + random.nextInt(400),
				Pelaje.values()[random.nextInt(Pelaje.values().length)]
						);
		
		this.litros = 5 + random.nextDouble(15);
		
	}

	
}
