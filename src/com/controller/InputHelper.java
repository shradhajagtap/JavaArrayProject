package com.controller;

import java.util.Scanner;

import com.service.ParkingVehiclesDetails;
import com.service.Vehicle;

public class InputHelper {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Vehicle v = new ParkingVehiclesDetails();
		
		boolean flag = true;		
		while (flag) {
		
		System.out.println("--------------------------------");
		System.out.printf("%-5s %-15s%n", "No.", "Available Vehicle Type");
		System.out.println("--------------------------------");

		System.out.printf("%-5d %-15s%n", 1, "Car");
		System.out.printf("%-5d %-15s%n", 2, "Bike");
		System.out.printf("%-5d %-15s%n", 3, "Cycle");
		System.out.printf("%-5d %-15s%n", 4, "Auto");
		System.out.printf("%-5d %-15s%n", 5, "Mini Bus");

		System.out.println("--------------------------------");
		
		
		System.out.println("---------------------------------------------");
		System.out.printf("%-5s %-35s%n", "No.", "Option");
		System.out.println("---------------------------------------------");

		System.out.printf("%-5c %-35s%n", 'A', "Park Vehicle");
		System.out.printf("%-5c %-35s%n", 'B', "Display Vehicles");
		System.out.printf("%-5c %-35s%n", 'C', "Search for Vehicle");
		System.out.printf("%-5c %-35s%n", 'D', "Count Types of Vehicles");
		System.out.printf("%-5c %-35s%n", 'E', "Exit");


		System.out.println("---------------------------------------------");
		System.out.println("Enter your choice: ");

		char choice = sc.next().toUpperCase().charAt(0);
		
		
		switch(choice) {
		
		case 'A':{
			v.addVehicle();
			break;
		}
		
		case 'B':{
			v.displayVehicles();
			break;
		}
		
		case 'C':{
			v.searchVehicles();
			break;
		}
		
		case 'D':{
			v.countVehiclesByType();
			break;
		}
		
		case 'E':{
			System.out.println("Thank you for visiting..... ");
			break;
		}
		}
		
	}
	}
}
