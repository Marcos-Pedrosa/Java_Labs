package counter;

public class TestPostIt {

	public static void main(String[] args) {
		PostIt p1 = new PostIt("rosa", "AA", 50, 50);
		System.out.printf("%dx%d, %s, %s\n", p1.alto, p1.ancho, p1.color, p1.msg);
	}
}
