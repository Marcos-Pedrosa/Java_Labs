package _collections;

import java.util.Random;

public class Coche {

	private Marca marca;
	private Color color;
	
	private static Random random = new Random();
	
	
	public Coche(Marca marca, Color color) {
		this.marca = marca;
		this.color = color;
	}
	
	public Coche() {
		Marca[] marcas = Marca.values();
		Color[] colores = Color.values();
		
		this.marca = marcas[random.nextInt(marcas.length)];
		this.color = colores[random.nextInt(colores.length)];
		
		
	}

	public Marca getMarcaCoche() {
		return marca;
	}

	public Color getColor() {
		return color;
	}

	@Override
	public String toString() {
		return "Coche marca=" + marca + ", color=" + color;
	}
	
	
	
	
	
}
