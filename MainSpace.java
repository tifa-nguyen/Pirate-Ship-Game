import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class MainSpace {

	static Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		System.out.print("Please enter the number of Space Objects between 1 and 9: ");
		int objNum = userinput();
		System.out.print("\n");
		
		while (true) {
			if (objNum < 0 || objNum > 9) {
				System.out.print("Please enter a number between 1 and 9: ");
				objNum = userinput();
				System.out.print("\n");
			}
			else {
				break;
			}
		}
				
		ArrayList<SpaceObject> spaceArr = new ArrayList<SpaceObject>();
		
		for (int i = 0; i < objNum; i++) {
			System.out.println("What Space Object would you like to create?");
			System.out.println("[1] Cargo Ship");
			System.out.println("[2] Pirate Ship");
			System.out.println("[3] Space Station");
			System.out.print("Option: ");
			int menuSelect = userinput();
			scan.nextLine();
			System.out.print("\n");
			
			switch (menuSelect) {
			case 1:
				CargoShip cargoObj = new CargoShip();
				System.out.print("What is the Cargo Ship's name? ");
				cargoObj.setname(scan.nextLine());
				System.out.print("\n");
				cargoObj.setarrpos(i);
				spaceArr.add(cargoObj);
				break;
			case 2:
				PirateShip pirateObj = new PirateShip();
				System.out.print("What is the Pirate Ship's name? ");
				pirateObj.setname(scan.nextLine());
				System.out.print("\n");
				pirateObj.setarrpos(i);
				spaceArr.add(pirateObj);
				break;
			case 3:
				SpaceStation stationObj = new SpaceStation();
				System.out.print("What is the Space Stations's name? ");
				stationObj.setname(scan.nextLine());
				System.out.print("\n");
				stationObj.setarrpos(i);
				spaceArr.add(stationObj);
				break;
			default:
				System.out.println("This is not a valid option. Please select again.");
				break;
			}
		}
		
		for (SpaceObject i : spaceArr) {	// Checks if any two SpaceObjects have the same starting (x, y) coordinates and replaces.
			for (int j = 0; j < objNum; j++) {
				if (i.getxcords() == spaceArr.get(j).getxcords()) {
					if (i.getycords() == spaceArr.get(j).getycords()) {
						Random rand = new Random();
						int min = 1;
						int max = 10;
						
						spaceArr.get(j).setxcords(rand.nextInt(max - min + 1) + min);
						spaceArr.get(j).setycords(rand.nextInt(max - min + 1) + min);
					}
				}
			}
		}
		
		while (true)
			do {
				System.out.println(showuniverse(spaceArr));
				
				for (SpaceObject i : spaceArr) {
					System.out.println(i);
				}
				
				System.out.println("\nWhich ship do you wish to do something with?");
				System.out.println("[0] Quit the program");
				for (int i = (0 + 1); i < (objNum + 1); i++) {
					System.out.println("[" + i + "] Ship " + i);
				}
				System.out.print("Option: ");
				int shipSelect = userinput();
				System.out.print("\n");
				
				switch (shipSelect) {
				case 0:	// User option to quit the program.
					System.out.println("Ending program.");
					System.exit(0);
				default:
					System.out.println("Menu:");
					System.out.println("[1] Change ship type");
					System.out.println("[2] Move ship");
					System.out.print("Option: ");
					int shipmenu = userinput();
					scan.nextLine();
					System.out.print("\n");
					
					switch (shipmenu) {
					case 1:
						System.out.println("What Space Object would you like to create?");
						System.out.println("[1] Cargo Ship");
						System.out.println("[2] Pirate Ship");
						System.out.println("[3] Space Station");
						System.out.print("Option: ");
						int shiptype = userinput();
						scan.nextLine();
						System.out.print("\n");
						
						switch (shiptype) {
						case 1:
							if (spaceArr.get(shipSelect - 1).gettype() == "C") {
								System.out.println("This is already a Cargo Ship!\n");
							}
							else {
								CargoShip cargoObj = new CargoShip();
								cargoObj.setname(spaceArr.get(shipSelect - 1).getname());
								cargoObj.setdate(spaceArr.get(shipSelect - 1).getdate());
								cargoObj.setxcords(spaceArr.get(shipSelect - 1).getxcords());
								cargoObj.setycords(spaceArr.get(shipSelect - 1).getycords());
								cargoObj.setarrpos(spaceArr.get(shipSelect - 1).getarrpos());							
								spaceArr.set((shipSelect - 1), cargoObj);
							}
							break;
						case 2:
							if (spaceArr.get(shipSelect - 1).gettype() == "P") {
								System.out.println("This is already a Pirate Ship!\n");
							}
							else {
								PirateShip pirateObj = new PirateShip();
								pirateObj.setname(spaceArr.get(shipSelect - 1).getname());
								pirateObj.setdate(spaceArr.get(shipSelect - 1).getdate());
								pirateObj.setxcords(spaceArr.get(shipSelect - 1).getxcords());
								pirateObj.setycords(spaceArr.get(shipSelect - 1).getycords());
								pirateObj.setarrpos(spaceArr.get(shipSelect - 1).getarrpos());	
								spaceArr.set((shipSelect - 1), pirateObj);
							}
							break;
						case 3:
							if (spaceArr.get(shipSelect - 1).gettype() == "S") {
								System.out.println("This is already a Space Station!\n");
							}
							else {
								SpaceStation stationObj = new SpaceStation();
								stationObj.setname(spaceArr.get(shipSelect - 1).getname());
								stationObj.setdate(spaceArr.get(shipSelect - 1).getdate());
								stationObj.setxcords(spaceArr.get(shipSelect - 1).getxcords());
								stationObj.setycords(spaceArr.get(shipSelect - 1).getycords());
								stationObj.setarrpos(spaceArr.get(shipSelect - 1).getarrpos());	
								spaceArr.set((shipSelect - 1), stationObj);
							}
							break;
						default:
							System.out.println("This is not a valid option. Please select again.");
							break;
						}
						break;
					case 2:
						if (spaceArr.get(shipSelect - 1).gettype() == "S") {
							System.out.println("You cannot move a Space Station.");
							break;
						}
						else {
							System.out.println("Which direction do you wish to move?");
							System.out.println("[1] North");
							System.out.println("[2] South");
							System.out.println("[3] West");
							System.out.println("[4] East");
							int moveSelect = userinput();
							
							switch (moveSelect) {
							case 1:
								int x = 0;
								int y = -1;
								if (spaceArr.get(shipSelect - 1).gettype() == "C") {
									SpaceObject tempPirate = new CargoShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((CargoShip) tempPirate).moveShip(x, y);
								}
								else if (spaceArr.get(shipSelect - 1).gettype() == "P") {
									SpaceObject tempPirate = new PirateShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((PirateShip) tempPirate).moveShip(x, y);
								}
								break;
							case 2:
								x = 0;
								y = 1;
								if (spaceArr.get(shipSelect - 1).gettype() == "C") {
									SpaceObject tempPirate = new CargoShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((CargoShip) tempPirate).moveShip(x, y);
								}
								else if (spaceArr.get(shipSelect - 1).gettype() == "P") {
									SpaceObject tempPirate = new PirateShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((PirateShip) tempPirate).moveShip(x, y);
								}
								break;
							case 3:
								x = -1;
								y = 0;
								if (spaceArr.get(shipSelect - 1).gettype() == "C") {
									SpaceObject tempPirate = new CargoShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((CargoShip) tempPirate).moveShip(x, y);
								}
								else if (spaceArr.get(shipSelect - 1).gettype() == "P") {
									SpaceObject tempPirate = new PirateShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((PirateShip) tempPirate).moveShip(x, y);
								}
								break;
							case 4:
								x = 1;
								y = 0;
								if (spaceArr.get(shipSelect - 1).gettype() == "C") {
									SpaceObject tempPirate = new CargoShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((CargoShip) tempPirate).moveShip(x, y);
								}
								else if (spaceArr.get(shipSelect - 1).gettype() == "P") {
									SpaceObject tempPirate = new PirateShip();
									tempPirate = spaceArr.get(shipSelect - 1);
									((PirateShip) tempPirate).moveShip(x, y);
								}
								break;
							default:
								System.out.print("Please select a valid option");
								break;
							}
						}
						break;
					default:
						System.out.print("Please select a valid option");
						break;
					}
					
					for (SpaceObject i : spaceArr) {	// Checks if any a CargoShip and PirateShip are next to each other. PirateShip steals from CargoShip.
						for (int j = 0; j < objNum; j++) {
							if (i.gettype() == "P" && spaceArr.get(j).gettype() == "C") {
								if (i.getxcords() == spaceArr.get(j).getxcords()) {
									if ((i.getycords() == (spaceArr.get(j).getycords() + 1)) || (i.getycords() == (spaceArr.get(j).getycords() - 1))) {
										SpaceObject tempCargo = new CargoShip();
										SpaceObject tempPirate = new PirateShip();
										
										tempCargo = spaceArr.get(j);
										tempPirate = i;
										
										int cargo = ((CargoShip) tempCargo).getcargo();
										int booty = ((PirateShip) tempPirate).getbooty();
										
										booty += cargo;
										cargo = 0;
										
										((CargoShip) tempCargo).setcargo(cargo);
										((PirateShip) tempPirate).setbooty(booty);
										
										System.out.println("[" + i.gettype() + i.getarrpos() + "] stole cargo from [" + spaceArr.get(j).gettype() + spaceArr.get(j).getarrpos() + "]!");
									}
								}
								else if (i.getycords() == spaceArr.get(j).getycords()) {
									if ((i.getxcords() == (spaceArr.get(j).getxcords() + 1)) || (i.getxcords() == (spaceArr.get(j).getxcords() - 1))) {
										SpaceObject tempCargo = new CargoShip();
										SpaceObject tempPirate = new PirateShip();
										
										tempCargo = spaceArr.get(j);
										tempPirate = i;
										
										int cargo = ((CargoShip) tempCargo).getcargo();
										int booty = ((PirateShip) tempPirate).getbooty();
										
										booty += cargo;
										cargo = 0;
										
										((CargoShip) tempCargo).setcargo(cargo);
										((PirateShip) tempPirate).setbooty(booty);
										
										System.out.println("[" + i.gettype() + i.getarrpos() + "] stole cargo from [" + spaceArr.get(j).gettype() + spaceArr.get(j).getarrpos() + "]!");
									}
								}
							}
							if (i.gettype() == "C" && spaceArr.get(j).gettype() == "P") {
								if (i.getxcords() == spaceArr.get(j).getxcords()) {
									if ((i.getycords() == (spaceArr.get(j).getycords() + 1)) || (i.getycords() == (spaceArr.get(j).getycords() - 1))) {
										SpaceObject tempCargo = new CargoShip();
										SpaceObject tempPirate = new PirateShip();
										
										tempPirate = spaceArr.get(j);
										tempCargo = i;
										
										int cargo = ((CargoShip) tempCargo).getcargo();
										int booty = ((PirateShip) tempPirate).getbooty();
										
										booty += cargo;
										cargo = 0;
										
										((CargoShip) tempCargo).setcargo(cargo);
										((PirateShip) tempPirate).setbooty(booty);
										
										System.out.println("[" + spaceArr.get(j).gettype() + spaceArr.get(j).getarrpos() + "] stole cargo from [" + i.gettype() + i.getarrpos() + "]!");
									}
								}
								else if (i.getycords() == spaceArr.get(j).getycords()) {
									if ((i.getxcords() == (spaceArr.get(j).getxcords() + 1)) || (i.getxcords() == (spaceArr.get(j).getxcords() - 1))) {
										SpaceObject tempCargo = new CargoShip();
										SpaceObject tempPirate = new PirateShip();
										
										tempPirate = spaceArr.get(j);
										tempCargo = i;
										
										int cargo = ((CargoShip) tempCargo).getcargo();
										int booty = ((PirateShip) tempPirate).getbooty();
										
										booty += cargo;
										cargo = 0;
										
										((CargoShip) tempCargo).setcargo(cargo);
										((PirateShip) tempPirate).setbooty(booty);
										
										System.out.println("[" + spaceArr.get(j).gettype() + spaceArr.get(j).getarrpos() + "] stole cargo from [" + i.gettype() + i.getarrpos() + "]!");
									}
								}
							}
						}
					}
					
					for (SpaceObject i : spaceArr) {    // Checks if any two SpaceObjects have the same (x, y) coordinates and destroys them.
                        for (int j = 0; j < objNum; j++) {
                            if (i.getxcords() == spaceArr.get(j).getxcords()) {
                                if (!(i == spaceArr.get(j))) {
                                    if (i.getycords() == spaceArr.get(j).getycords()) {
                                        System.out.println("[" + i.gettype() + i.getarrpos() + "] and [" + spaceArr.get(j).gettype() + spaceArr.get(j).getarrpos() + "] were destroyed.");
                                        objNum -= 2;
                                        if (objNum <= 0) {
                                        	spaceArr.clear();
                                        	System.out.println("All Space Objects have been destroyed.");
                                        	System.exit(0);
                                        }
                                        else {                                        
	                                        spaceArr.remove(i);
	                                        spaceArr.remove(j);
                                        }
                                    }
                                }
                            }
                        }
                    }
										
				}				
			}
			while (true);
	}
	
	public static String showuniverse(ArrayList<SpaceObject> tempArr) {
		int unirow = 10;
		int unicol = 10;

		StringBuilder uniLoop = new StringBuilder();
		for (int i = 0; i < unirow; i++) {
			uniLoop = uniLoop.append("|");
			for (int j = 0; j < unicol; j++) {
				String tempString = "**|";
				for (SpaceObject k : tempArr) {
					if (k.getxcords() == (j + 1) && k.getycords() == (i + 1)) {
						tempString = k.gettype() + k.getarrpos() + "|";
					}
				}
				uniLoop.append(tempString);
			}
			uniLoop = uniLoop.append("\n");
		}
		
		return uniLoop.toString();
	}
	
	public static int userinput() {	// Validate if user input was a valid number.
		while (true) {
			try {
				return scan.nextInt();
			}
			catch (InputMismatchException e) {
				scan.next();
				System.out.print("That's not a number. Please try again: ");
			}
		}
	}
}
