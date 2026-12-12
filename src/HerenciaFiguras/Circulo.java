package HerenciaFiguras;

public class Circulo extends Figura {

	protected double radio;

	public Circulo(String color, double radio) {
		super(color);
		this.radio = radio;
	}

	@Override
	public double getArea() {
		return Math.PI * radio * radio;
	}

	@Override
	public double getPerimetro() {
		return 2 * Math.PI * radio;
	}
}
