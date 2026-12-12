package interfaces_funcionales;

import java.util.function.Function;

public class Prueba{

	
	
	public int cuadrado(int valor) {
		
		return valor * valor;
	}
	
	
	public int cubo(int valor) {
		return valor * valor * valor;
	}
	
	
	public int doble(int valor) {
		return valor * 2;
	}
	
	
	public int triple(int valor) {
		return valor * 3;
	}
	
	
	public int polinomio(int valor) {
		return 5 * cubo(valor) + 7 * cuadrado(valor) + 9; 
	}
	
	public int polinomioVariable(int valor, int a, int b, int c) {
		return a * cubo(valor) + b * cuadrado(valor) + c;
	}
	
	
	
	
	public static void main(String[] args) {
		System.out.println(new Prueba().cubo(2));
		System.out.println();
		Function<Integer, Integer> cubo = x -> x * x * x;
		System.out.println(cubo.apply(2));
		
		OperaEntraEnteroSaleEntero cuadrado = x -> x * x ;
		System.out.println(cuadrado.operar(2));
		
		OperaEntraEnteroSaleEntero doble = x -> x * 2;
		System.out.println(doble.operar(2));
		
		OperaEntraEnteroSaleEntero triple = x -> x * 3;
		System.out.println(triple.operar(2));
		
		OperaEntraEnteroSaleEntero polinomio = x -> 5 * (x * x * x) + 7 * (x * x) + 9;
		System.out.println(polinomio.operar(2));
		
		OperaEntraCuatroEnterosSaleEntero polinomioVariable = (x, a, b, c) -> a * (x * x * x) + b * (x * x) + c;
		System.out.println(polinomioVariable.operar(2, 5, 7, 9));
		
		
		
		Function<Integer, Double> mitad = x -> x / 2.;
		System.out.println(mitad.apply(5));
		
		OperaEntraEnteroSaleDouble cuartaParte = x -> x / 4.;
		System.out.println(cuartaParte.operar(5));
		
		OperaEntraEnteroSaleDouble decimaParte = x -> x / 10.;
		System.out.println(decimaParte.operar(5));
		
		OperaEntraEnteroSaleDouble nsimaParte = x -> 1.0 / x;
		System.out.println(nsimaParte.operar(5));
		
		OperaEntraEnteroEnteroSaleDouble enesimaParte = (x,y) -> (double)x / y;
		System.out.println(enesimaParte.opera(100, 25));
		


	
	}
	

}
