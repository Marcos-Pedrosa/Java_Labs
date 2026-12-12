package singleclassespoint1;

public class Point {

	private static final byte MAX_X = 12;
	private static final byte MAX_Y = 7;

	private byte x;
	private byte y;
	private String colour;
	private char symbol;

	public Point() {
		this((byte) 0, (byte) 0);
	}

	public Point(byte x, byte y) {
		this(x, y, "black", '*');
	}

	public Point(byte x, byte y, String colour, char symbol) {
		this.x = (byte) Math.max(0, Math.min(MAX_X, x));
		this.y = (byte) Math.max(0, Math.min(MAX_Y, y));
		this.colour = esColorValido(colour) ? colour : "black";
		this.symbol = symbol;
	}

	public Point(String colour, char symbol) {
		this((byte) 0, (byte) 0, colour, symbol);
	}

	public Point(Point copiaPoint) {
		this(copiaPoint.x, copiaPoint.y, copiaPoint.colour, copiaPoint.symbol);
	}

	private static boolean esColorValido(String colour) {
		return "red".equals(colour) || "green".equals(colour) || "yellow".equals(colour)
				|| "blue".equals(colour) || "purple".equals(colour);
	}

	public void showSimple() {
		System.out.printf("%sPoint %c de color %s (%d, %d)\033[0m\n", codigoColor(), symbol, colour, x, y);
	}

	public void show() {
		for (int f = MAX_Y; f >= 0; f--) {
			System.out.print(f + " ");
			for (int c = 0; c <= MAX_X; c++) {
				System.out.print("+--");
			}
			System.out.println('+');

			System.out.print("  ");
			for (int c = 0; c <= MAX_X; c++) {
				System.out.print(f == y && c == x ? "| " + symbol : "|  ");
			}
			System.out.println("|");
		}
	}

	public boolean up() {
		if (y == MAX_Y) {
			return false;
		}
		y++;
		return true;
	}

	public boolean down() {
		if (y == 0) {
			return false;
		}
		y--;
		return true;
	}

	public boolean left() {
		if (x == 0) {
			return false;
		}
		x--;
		return true;
	}

	public boolean right() {
		if (x == MAX_X) {
			return false;
		}
		x++;
		return true;
	}

	public String codigoColor() {
		return switch (colour) {
			case "red" -> "\033[31m";
			case "green" -> "\033[32m";
			case "yellow" -> "\033[33m";
			case "blue" -> "\033[34m";
			case "purple" -> "\033[35m";
			default -> "\033[30m";
		};
	}
}
