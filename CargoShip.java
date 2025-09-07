import java.util.Random;

public class CargoShip extends SpaceObject implements CanMove {

	private int cargo;
	
	public CargoShip() {
		Random rand = new Random();
		int min = 50;
		int max = 100;
		this.setcargo(rand.nextInt(max - min) + 1);
		super.settype("C");
	}

	public String toString() {
		StringBuilder stringLoop = new StringBuilder();
		stringLoop = stringLoop.append(super.toString());
		stringLoop = stringLoop.append(" [Ship's location: (" + super.getxcords() + ", " + super.getycords() + ")] [Ship's cargo: " + this.getcargo() + "]");
	
		return stringLoop.toString();
	}
	
	public void setcargo(int cargo) {
		this.cargo = cargo;
	}

	public int getcargo() {
		return cargo;
	}
	
	public void moveShip(int xMove,int yMove) {
		int xAxis = super.getxcords();
		int yAxis = super.getycords();
		 
		xAxis += xMove;
		yAxis += yMove;
		
		if (xAxis > 10) {
			xAxis -= 1;
		}
		else if (xAxis < 1) {
			xAxis += 1;
		}
		else if (yAxis > 10) {
			yAxis -= 1;
		}
		else if (yAxis < 1) {
			yAxis += 1;
		}
		 		 
		super.setxcords(xAxis);
		super.setycords(yAxis);
	}
}