package singleclassesvector;

public class Run {

	public static void main(String[] args) {
		Vector v1 = new Vector(5);
		Vector v2 = new Vector(1);

		v1.opera(v2, '+');
		v1.opera(v2, '-');
		v1.opera(5);

		// Desbordamiento: devuelve null y avisa en lugar de lanzar una excepción
		new Vector(Integer.MAX_VALUE).opera(2);
	}
}
