package _collectionsexamen;

public class Test {

	public static void main(String[] args) {

		Corral<Animal> granja = new Corral<>("Granja mixta", 5);
		Corral<Cerdo> pocilga = new Corral<>("Pocilga", 2);

		Cerdo manolo = new Cerdo("Manolo", 120, Pelaje.RO, true);
		Cerdo repetido = new Cerdo("Manolo", 120, Pelaje.RO, true); // equals: mismo nombre, peso y pelaje

		System.out.println("Entra Manolo: " + granja.entra(manolo));
		System.out.println("Entra otro Manolo igual: " + granja.entra(repetido));

		granja.entra(new Oveja());
		granja.entra(new Oveja());
		granja.entra(new Vaca());
		granja.entra(new Gallina());
		System.out.println("Entra uno más (corral lleno): " + granja.entra(new Cerdo()));

		System.out.println();
		System.out.println(granja);
		System.out.println("Por especie: " + granja.contarPorEspecie());
		System.out.println("Por pelaje: " + granja.contarPorPelaje());

		System.out.println();
		pocilga.entra(new Cerdo());
		pocilga.entra(new Cerdo());
		System.out.println("Tercer cerdo en pocilga de 2: " + pocilga.entra(new Cerdo()));

		System.out.println();
		granja.sale(manolo);
	}
}
