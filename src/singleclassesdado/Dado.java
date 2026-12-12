package singleclassesdado;

import java.util.Arrays;

public class Dado {

	private static final int TAM_HISTORICO = 10;

	private final int caras;
	private String color;
	private final int[] historico = new int[TAM_HISTORICO];
	private int lanzamientos = 0;

	public Dado(int caras, String color) {
		// Entre 5 y 12 caras
		this.caras = Math.max(5, Math.min(12, caras));
		this.color = esColorValido(color) ? color : "negro";
	}

	private static boolean esColorValido(String color) {
		return "rojo".equalsIgnoreCase(color)
				|| "verde".equalsIgnoreCase(color)
				|| "amarillo".equalsIgnoreCase(color);
	}

	public int lanzarDado() {
		int numero = (int) (Math.random() * caras) + 1;
		historico[lanzamientos % TAM_HISTORICO] = numero;
		lanzamientos++;
		return numero;
	}

	/** Pinta el dado solo con un color válido y distinto del actual. */
	public boolean pintar(String nuevoColor) {
		boolean colorValido = esColorValido(nuevoColor) && !nuevoColor.equalsIgnoreCase(color);
		if (colorValido) {
			color = nuevoColor;
		}
		return colorValido;
	}

	/** Últimos lanzamientos (como máximo 10), del más antiguo al más reciente. */
	public int[] getHistorico() {
		int total = Math.min(lanzamientos, TAM_HISTORICO);
		int[] resultado = new int[total];
		int inicio = lanzamientos > TAM_HISTORICO ? lanzamientos % TAM_HISTORICO : 0;
		for (int i = 0; i < total; i++) {
			resultado[i] = historico[(inicio + i) % TAM_HISTORICO];
		}
		return resultado;
	}

	public void show() {
		System.out.printf("Dado de %d caras, de color %s, resultado del lanzamiento: %d\n",
				caras, color, lanzarDado());
	}

	@Override
	public String toString() {
		return "Dado " + caras + " caras, " + color + ", histórico " + Arrays.toString(getHistorico());
	}
}
