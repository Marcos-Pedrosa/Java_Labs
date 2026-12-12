package interfaces_funcionales_copias;

/** Reimplementación de las interfaces funcionales de java.util.function para entender cómo funcionan. */
public class Test {

	public static void main(String[] args) {

		_Supplier<String> devuelveString = () -> "Hola";
		System.out.println(devuelveString.get());

		_Consumer<Double> muestraDoble = x -> System.out.println(x * 2);
		muestraDoble.accept(5.0);

		_BiConsumer<String, Integer> muestraEdad = (x, y) -> System.out.println(x + " tiene " + y + " años");
		muestraEdad.accept("Ana", 25);

		_Function<String, Integer> longitud = x -> x.length();
		System.out.println(longitud.apply("dsada"));

		_Predicate<String> estaVacio = s -> s.isEmpty();
		System.out.println(estaVacio.test("") + " " + estaVacio.test("a"));

		_BiFunction<Integer, Integer, Integer> suma = (a, b) -> a + b;
		System.out.println(suma.apply(2, 3));

		_BiPredicate<String, String> iguales = (a, b) -> a.equals(b);
		System.out.println(iguales.test("a", "a"));

		_UnaryOperator<String> mayusculas = s -> s.toUpperCase();
		System.out.println(mayusculas.apply("hola"));

		_BinaryOperator<Integer> maximo = (a, b) -> a > b ? a : b;
		System.out.println(maximo.apply(7, 3));
	}
}
