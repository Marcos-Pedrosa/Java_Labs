package _12InheritanceAfter;

public class _1_OverviewAfter {

	public static void main(String args[]) {

		AnimalMejorado[] animales = {
			new GatoMejorado(6, "rojo", true),
			new PerroMejorado(40.5, "azul"),
			new GatoMejorado(10, "verde", true),
			new PerroMejorado(25, "verde"),
			new GatoMejorado(10, "negro", false),
			new PerroMejorado(30, "blanco"),
			new OsoMejorado(5, "blanco")
		};

		for (AnimalMejorado animal : animales) {
			animal.identificar();

			String infoCascabel = "";
			if (animal instanceof GatoMejorado gato) {
				infoCascabel = gato.tieneCascabel() ? "Tiene cascabel" : "No tiene cascabel";
			}

			System.out.printf(" y peso %.1f Kg de color %s. %s\n",
					animal.getPeso(), animal.getColor(), infoCascabel);

			if (animal instanceof OsoMejorado oso) {
				oso.rugir(5);
				System.out.println();
			}
		}

		double sumaPesos = 0;
		for (AnimalMejorado animal : animales) {
			sumaPesos += animal.getPeso();
		}

		System.out.printf("La suma de los pesos de todos los animales es %.1f Kg.\n", sumaPesos);
	}
}
