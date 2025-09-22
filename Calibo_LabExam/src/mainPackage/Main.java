package mainPackage;

import java.util.ArrayDeque;
import java.util.Scanner;
import java.util.Stack;

class Warehouse{
	String code;
	String name;
	int quantity;
	
	public Warehouse(String code, String name, int quantity) {
		this.code = code;
		this.name = name;
		this.quantity = quantity;
	}
	
	public String displayWarehouse() {
		return code+" | "+name+" | "+quantity;
	}
}
	
class Truck{
	String plateNum;
	String driver;
	
	public Truck(String plateNum, String driver) {
		this.plateNum = plateNum;
		this.driver = driver;
	}
	
	public String displayTruck() {
		return plateNum +" | "+ driver;
		
	}
}

public class Main {
	
	static Scanner sc = new Scanner(System.in);
	static Stack<Warehouse> WarehouseStack = new Stack<>();
	static ArrayDeque<Truck> queueTruck = new ArrayDeque<>();

	public static void main(String[] args) {
		
		String menu = "Welcome to Warehouse!\n"
		             +"[1] - Store Item\n"
		             +"[2] - view warehouse\n"
		             +"[3] - register arriving truck\n"
		             +"[4] - view waiting trucks\n"
		             +"[5] - load next truck\n"
		             +"[0] - exit";
		
	  int choice;
	  
	  do {
		  System.out.println(menu);
		  choice = getUserInput();
		  
		  switch(choice) {
		  case 1 -> storeItem();
		  case 2 -> viewWarehouse();
		  case 3 -> registerTruck();
		  case 4 -> viewTrucks();
		  case 5 -> loadTruck();
		  case 0 -> System.out.println("shutting down. . .");
		  }
		  
		
	  }while(choice != 0);

	}

	private static void loadTruck() {
		System.out.println(" --load truck-- ");
		WarehouseStack.pop();
		queueTruck.poll();
		
		System.out.println("truck has been loaded");
		
	}

	private static void viewTrucks() {
		System.out.println(" --view waiting trucks-- ");
		
		System.out.println("FRONT →");
		for(Truck display: queueTruck) {
			System.out.println(display.displayTruck());
		}
		System.out.println("← REAR");
	}

	private static void registerTruck() {
		System.out.println(" --register truck-- ");
		System.out.println("Enter plate number:  ");
		String plateNum = sc.nextLine();
		
		System.out.println("Enter driver:  ");
		String driver = sc.nextLine();
		
		Truck t = new Truck(plateNum , driver);
		queueTruck.add(t);
		
		System.out.println("your truck has been registered");
		
	}

	private static void viewWarehouse() {
		System.out.println(" --view warehouse-- ");
		
		System.out.println("TOP →");
		for(Warehouse display: WarehouseStack) {
			System.out.println(display.displayWarehouse());
		}
		
		System.out.println("← BOTTOM");
		
	}

	private static void storeItem() {
		System.out.println(" --Store Item-- ");
		System.out.println("Enter code:  ");
		String code = sc.nextLine();
		
		System.out.println("Enter name:  ");
		String name = sc.nextLine();
		
		System.out.println("Enter quantity:  ");
		int quantity = sc.nextInt();
		
		Warehouse w = new Warehouse(code, name, quantity);
		WarehouseStack.add(w);
		
		System.out.println("your item has been stored");
		
	}

	private static int getUserInput() {
		
		while(true) {
			try {
				
				String output = sc.nextLine();
				return Integer.parseInt(output);
				
			}catch(NumberFormatException e) {
				
			}
		}
	}
	
}
