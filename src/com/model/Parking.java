package com.model;

public class Parking {

	private String vehicleNumber;
	private String ownerName;
	private String vehicleType;
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	@Override
	public String toString() {
		return "Parking [vehicleNumber=" + vehicleNumber + ", ownerName=" + ownerName + ", vehicleType=" + vehicleType
				+ "]";
	}
	
	
	
	
}
