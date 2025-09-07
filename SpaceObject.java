import java.util.Random;

public abstract class SpaceObject {
	private String shipname;
	private int shipdate;
	private int xcords;
	private int ycords;
	private String type;
	private int arrpos;
	
	public SpaceObject() {		
		Random rand = new Random();
		int min = 1;
		int max = 10;
		this.setxcords(rand.nextInt(max - min + 1) + min);
		this.setycords(rand.nextInt(max - min + 1) + min);
		
		int shipmin = 2500;
		int shipmax = 3500;
		this.setdate(rand.nextInt(shipmax - shipmin + 1) + shipmin);
	}
	
	public String toString() {
		StringBuilder stringLoop = new StringBuilder();
		stringLoop = stringLoop.append("[" + gettype() + getarrpos() + "] [Name: " + this.shipname + "] [Year built: " + this.shipdate + "]");
	
		return stringLoop.toString();
	}
	
	public String getID () {
		StringBuilder objID = new StringBuilder();
		objID = objID.append("ID: " + this.gettype() + this.getarrpos() + "\n");
		
		return objID.toString();
	}
	
	// Setters and Getters
	public void setname(String shipname) {
		this.shipname = shipname;
	}
    public String getname() {
    	return shipname;
    }
    public void setdate(int shipdate) {
		this.shipdate = shipdate;
	}
    public int getdate() {
    	return shipdate;
    }
    public void setxcords(int xcords) {
    	this.xcords = xcords;
    }
    public int getxcords() {
    	return xcords;
    }
    public void setycords(int ycords) {
    	this.ycords = ycords;
    }
    public int getycords() {
    	return ycords;
    }    
    public void settype (String type) {
    	this.type = type;
    }    
    public String gettype () {
    	return type;
    }    
    public void setarrpos (int arrpos) {
    	this.arrpos = arrpos;
    }
    public int getarrpos () {
    	return arrpos;
    }
}
