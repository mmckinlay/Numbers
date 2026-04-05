package calc;

/*
 * Use pythagoras to calculate PI
 */
public class MyPi {

	private double radius = 0.5;
	private double sides = 4;
	private double a = radius;
	private double b = radius;
	private double c = 0.0;
	
	public static void main(String[] args) {
		MyPi mp = new MyPi();
		mp.setup();
		for (int i=0; i<30; i++) {
			mp.iterate();
		}
	}
	
	private void setup() {
		this.c = calc_C();
		calc_estimate();
	}
	
	private void iterate() {
		this.sides = 2 * this.sides;
		this.a = 0.5 * this.c;
		this.b = calc_B();
		this.c = calc_C();
		System.out.print("sides: " + this.sides);
		System.out.print(" a: " + this.a);
		System.out.print(" b: " + this.b);
		System.out.print(" c: " + this.c);
		System.out.println();
		calc_estimate();
	}
	
	private double calc_B() {
		return this.radius - Math.sqrt(this.radius*this.radius - this.a*this.a);
	}
	
	private double calc_C() {
		return Math.sqrt(this.a*this.a + this.b*this.b);
	}
	
	private double calc_estimate() {
		double result = (this.sides * this.c);
		System.out.println("Estimate: " + result);
		return result;
	}

}
