package _collectionsexamen;
import java.util.Objects;


public class Animal {
	
	private int id;
	private String nombre;
	private double peso;
	private Pelaje pelaje;
	
	private static int nextId = 0;
	



	
	
	public Animal(String nombre, double peso, Pelaje pelaje) {
		
		this.id = nextId++;
		this.nombre = nombre;
		this.peso = peso;
		this.pelaje = pelaje;
		
	}



	public String getNombre() {
		return nombre;
	}

	public double getPeso() {
		return peso;
	}

	public Pelaje getPelaje() {
		return pelaje;
	}

	@Override
	public String toString() {
		return String.format("%s #%d %s (%.1f kg, pelaje %s)",
				getClass().getSimpleName(), id, nombre, peso, pelaje.getNombre());
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre, pelaje, peso);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Animal other = (Animal) obj;
		return Objects.equals(nombre, other.nombre) && pelaje == other.pelaje
				&& Double.doubleToLongBits(peso) == Double.doubleToLongBits(other.peso);
	}

	
	

	
	
	

}
