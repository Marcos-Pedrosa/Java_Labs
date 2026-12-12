package singleclassesdado;

public class TestDado {

	public static void main(String[] args) {

		Dado d1 = new Dado(6, "amarillo");
		d1.show();

		System.out.println("Pintar de rojo: " + d1.pintar("rojo"));
		System.out.println("Pintar de rojo otra vez: " + d1.pintar("rojo"));
		System.out.println("Pintar de morado: " + d1.pintar("morado"));

		for (int i = 0; i < 12; i++) {
			d1.lanzarDado();
		}
		System.out.println(d1);
	}
}
