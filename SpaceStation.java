import java.util.Random;

public class SpaceStation extends SpaceObject {
	private int humans;
	
	public SpaceStation() {
		Random rand = new Random();
		int min = 100;
		int max = 1000;
		this.sethumans(rand.nextInt(max - min) + 1);
		super.settype("S");
	}

	public String toString() {
		StringBuilder stringLoop = new StringBuilder();
		stringLoop = stringLoop.append(super.toString());
		stringLoop = stringLoop.append(" [Station's location: (" + super.getxcords() + ", " + super.getycords() + ")] [Number of humans on station: " + this.gethumans() + "]");
			
		return stringLoop.toString();
	}
	
	public void sethumans(int humans) {
		this.humans = humans;
	}
	public int gethumans() {
		return humans;
	}
}

