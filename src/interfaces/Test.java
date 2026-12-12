package interfaces;

import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {

		List<Volador> voladores = new ArrayList<>();
		voladores.add(new Mosquito(0.2));
		voladores.add(new Mosquito(0.5));
		voladores.add(new Loro(2.5));
		voladores.add(new Loro(1.6));
		voladores.add(new Pajaro(0.3));

		for (Volador volador : voladores) {
			volador.despega();
			volador.planea();
			volador.aterriza();
		}

		System.out.println();

		// Los loros también son mascotas y hacen ruido, gracias a las otras interfaces
		Loro loro = new Loro(1.2);
		Mascota mascota = loro;
		HaceRuido ruido = loro;
		mascota.acariciar();
		ruido.emitirSonido();
		new Oso(250).emitirSonido();
	}
}
