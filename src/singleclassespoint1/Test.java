package singleclassespoint1;

public class Test {

	public static void main(String[] args) {

		// y = -3 está fuera del tablero: se ajusta a 0
		Point p1 = new Point((byte) 5, (byte) -3, "red", '+');
		p1.showSimple();

		Point p2 = new Point(p1);
		p2.showSimple();

		Point p3 = new Point((byte) 3, (byte) 5);
		p3.showSimple();

		// Bajamos hasta chocar con el borde: down() devuelve false
		for (int i = 0; i < 7; i++) {
			System.out.println(p3.down());
			p3.showSimple();
		}

		p1.show();
	}
}
