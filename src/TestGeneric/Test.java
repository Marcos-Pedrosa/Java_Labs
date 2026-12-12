package TestGeneric;

public class Test {

	public static void main(String[] args) {

		CajaString cs1 = new CajaString("hola");
		CajaString cs2 = new CajaString("adios");
		System.out.println(cs1);
		System.out.println(cs2);

		CajaArticulo ca1 = new CajaArticulo(new Articulo("iphone"));
		CajaArticulo ca2 = new CajaArticulo(new Articulo("tele"));
		System.out.println(ca1);
		System.out.println(ca2);
	}
}
