package counter;

import java.util.Random;

public class Counter {

	private static final Random RANDOM = new Random();
	private static int nextId = 1;

	private final int id;
	private int value;
	private final int maxValue;
	private final String model;

	public Counter(int value, String model) {
		this.id = nextId++;
		this.value = value;
		this.maxValue = 50_000;
		this.model = model;
	}

	public Counter() {
		this.id = nextId++;
		this.value = 0;
		this.maxValue = 50_000;
		this.model = "COUNTER " + id;
	}

	public int getValue() {
		return value;
	}

	public int getMaxValue() {
		return maxValue;
	}

	public String getModel() {
		return model;
	}

	public void show() {
		System.out.printf("Contador Modelo: %s, Value: %d/%d.\n", model, value, maxValue);
	}

	public boolean increment() {
		return increment(1);
	}

	/** Suma n al valor si no se supera el máximo; devuelve false si no cabe. */
	public boolean increment(int n) {
		if (value + n <= maxValue) {
			value += n;
			return true;
		}
		return false;
	}

	/** Simula 25 vueltas, sumando en cada una entre 250 y 1000 unidades. */
	public void increment25Vueltas() {
		for (int i = 0; i < 25; i++) {
			increment(RANDOM.nextInt(250, 1001));
		}
	}

	public boolean reset() {
		if (value >= maxValue) {
			value = 0;
			return true;
		}
		return false;
	}
}
