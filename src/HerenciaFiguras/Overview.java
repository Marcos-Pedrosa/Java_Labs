package HerenciaFiguras;

public class Overview {

	public static void main(String[] args) {

		Figura[] figuras = {
			new Cuadrado("verde", 5),
			new Cuadrado("amarillo", 2),
			new Rectangulo("azul", 2, 7),
			new Rectangulo("verde", 10, 15),
			new Circulo("rojo", 5),
			new Circulo(null, 10)
		};

		figuras[0].show();
		figuras[0].cambiarColor("morado"); // inválido: se mantiene el color
		figuras[0].show();
		System.out.println();

		double sumaAreas = 0;
		double sumaPerimetros = 0;

		for (Figura figura : figuras) {
			sumaAreas += figura.getArea();
			sumaPerimetros += figura.getPerimetro();
		}

		System.out.printf("La suma de las areas es: %.2f.\n", sumaAreas);
		System.out.printf("La suma de los perímetros es: %.2f.\n", sumaPerimetros);
		System.out.printf("La media de las areas es: %.2f.\n", sumaAreas / figuras.length);
		System.out.printf("La media de los perímetros es: %.2f.\n", sumaPerimetros / figuras.length);
	}
}
