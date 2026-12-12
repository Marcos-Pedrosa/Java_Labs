package TestGeneric3;

import java.util.ArrayList;
import java.util.List;

public class Trio<A> {

	private final List<A> elementos = new ArrayList<>(3);

	public Trio(A pos1, A pos2, A pos3) {
		elementos.add(pos1);
		elementos.add(pos2);
		elementos.add(pos3);
	}

	@Override
	public String toString() {
		return "Trio " + elementos;
	}
}
