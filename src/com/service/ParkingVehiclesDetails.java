package com.service;

import java.util.Scanner;

import com.model.Parking;

public class ParkingVehiclesDetails implements Vehicle{

	Parking[] vehicles = new Parking[5];
	int vehicleCount = 0;
	Scanner sc = new Scanner(System.in);
	
	@Override
	public void addVehicle() {
				
		Parking parking = new Parking();
		
		System.out.println("Enter owner first name : ");
		String ownerFirstName = sc.next();
		
		System.out.println("Enter owner Last name : ");
		String ownerLastName = sc.next();
		
		ownerFirstName = ownerFirstName.substring(0, 1).toUpperCase() + ownerFirstName.substring(1);
		ownerLastName = ownerLastName.substring(0, 1).toUpperCase() + ownerLastName.substring(1);
		
		String ownerName = (ownerFirstName.concat(" " +ownerLastName));
		
		parking.setOwnerName(ownerName);
		//System.out.println(ownerName);

	
		
		System.out.println("Enter Vehicle number : ");
		String vehicleNum = sc.next().toUpperCase();
		
		if(vehicleNum.matches("^[A-Z]{2}[0-9]{2}[A-Z]{1,3}[0-9]{4}$")) {
			parking.setVehicleNumber(vehicleNum);
		}
		else {
			System.out.println("Please enter proper vehicle number...... For Ex. MH12AB1234");
			return;
		}
		
		
		System.out.println("Enter vehicle type : ");
		String vType = sc.next();
		
		if (vType.equalsIgnoreCase("Car") || vType.equalsIgnoreCase("Bike") || vType.equalsIgnoreCase("Cycle") || vType.equalsIgnoreCase("Auto") || vType.equalsIgnoreCase("Mini Bus")) {
			parking.setVehicleType(vType);
			
			vehicles[vehicleCount] = parking;
			vehicleCount++; 
			
			System.out.println("Your vehicle add successfully...... Thank you......");
		}
		else {
			System.out.println("Parking not available for this vehicle.....");
			return;
		}
		
	}

	@Override
	public void displayVehicles() {
		
		System.out.println("Enter vehicle number : ");
		String vehicleNum = sc.next().toUpperCase();
		
		for (int i = 0; i < vehicleCount; i++) {
		
		if (vehicleNum.equals(vehicles[i].getVehicleNumber())) {
			System.out.println("--------------------------------");
			System.out.printf("%-20s %-15s%n", "Vehicle Number", "Vehicle Type");
			System.out.println("--------------------------------");

			System.out.printf("%-20s %-15s%n", vehicles[i].getVehicleNumber(), vehicles[i].getVehicleType());

			System.out.println("--------------------------------");
			return;
		}
		
		}
			System.out.println("Invalid vehicle number..... Please try again");
	}

	@Override
	public void searchVehicles() {
		
		System.out.println("Enter owner first name : ");
		String ownerFirstName = sc.next();
		
		System.out.println("Enter owner Last name : ");
		String ownerLastName = sc.next();
		
		ownerFirstName = ownerFirstName.substring(0, 1).toUpperCase() + ownerFirstName.substring(1);
		ownerLastName = ownerLastName.substring(0, 1).toUpperCase() + ownerLastName.substring(1);
		
		String oName = (ownerFirstName.concat(" " +ownerLastName));
		
		boolean found = false;

		for (int i = 0; i < vehicleCount; i++) {

		    if (oName.equalsIgnoreCase(vehicles[i].getOwnerName())) {

		        System.out.println("------------------------------------------------");
		        System.out.printf("%-20s %-15s%n", "Owner Name", "Vehicle Type");
		        System.out.println("------------------------------------------------");

		        System.out.printf("%-20s %-15s%n", vehicles[i].getOwnerName(), vehicles[i].getVehicleType());

		        System.out.println("------------------------------------------------");

		        found = true;
		    }
		}

		if (!found) {
		    System.out.println("Invalid Name..... Please try again");
		}
	}

	@Override
	public void countVehiclesByType() {
		
		System.out.println("Enter vehicle type : ");
		String vType = sc.next().toUpperCase();
		
		int count = 0;
		
		for (int i = 0; i < vehicleCount; i++ ) {
			
			if (vType.equals(vehicles[i].getVehicleType().toUpperCase())) {
	            count++;
	        }
			
		}
		    if (count > 0) {
		        System.out.println("--------------------------------");
		        System.out.println("Vehicle Type : " + vType);
		        System.out.println("Total Count  : " + count);
		        System.out.println("--------------------------------");
		    }
		    else {
		        System.out.println("This type of vehicle is not available......");
		    }
			
		
	
	}

}










