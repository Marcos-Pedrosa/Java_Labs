package interfaces_funcionales2;

import java.util.function.Predicate;

public class Test {

	// Versión con nuestra propia interfaz funcional
	public static int sumaArray(int[] array, EntraEnteroSaleBoolean filtro) {
		int suma = 0;
		for (int n : array) {
			if (filtro.seSuma(n)) {
				suma += n;
			}
		}
		return suma;
	}

	// Misma idea con la interfaz estándar de Java
	public static int sumaArrayPredicate(int[] array, Predicate<Integer> filtro) {
		int suma = 0;
		for (int n : array) {
			if (filtro.test(n)) {
				suma += n;
			}
		}
		return suma;
	}

	public static void main(String[] args) {

		int[] datos = {1, 2, 3, 4, 5, 6};

		EntraEnteroSaleBoolean sumaImpares = x -> x % 2 != 0;
		Predicate<Integer> sumaPares = x -> x % 2 == 0;

		System.out.println("Suma de impares: " + sumaArray(datos, sumaImpares)); // 9
		System.out.println("Suma de pares: " + sumaArrayPredicate(datos, sumaPares));     // 12
	}
}
