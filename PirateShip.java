
public class PirateShip extends SpaceObject implements CanMove{
	private int booty;
	
	public PirateShip() {
		this.setbooty(0);
		super.settype("P");
	}

	public String toString() {
		StringBuilder stringLoop = new StringBuilder();
		stringLoop = stringLoop.append(super.toString());
		stringLoop = stringLoop.append(" [Ship's location: (" + super.getxcords() + ", " + super.getycords() + ")] [Ship's booty: " + this.getbooty() + "]");
	
		return stringLoop.toString();
	}
	
	public void setbooty(int booty) {
		this.booty = booty;
	}

	public int getbooty() {
		return booty;
	}

	public void moveShip(int xMove,int yMove) {
		 int xAxis = super.getxcords();
		 int yAxis = super.getycords();
		 
		 if ((xAxis == 1 && xMove == -1) || (xAxis == 10 && xMove == 1)) {
			 yAxis += yMove;
		 }
		 else if ((yAxis == 1 && yMove == -1) || (yAxis == 10 && yMove == 1)) {
			 xAxis += xMove;
		 }
		 else {
			 xAxis += xMove;
			 yAxis += yMove;
		 }
		 
		 super.setxcords(xAxis);
		 super.setycords(yAxis);
	}
}
