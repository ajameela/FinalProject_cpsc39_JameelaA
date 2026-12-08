/*
Author: Jameela Ahmed
Class: PrCar.java

Description:
Creates the car objects of the program
Stores info like Car ID, brand, model, year, etc
Includes functions for getting and setting car info
*/

package carproject;


public class PrCar {

	private String carID;
	private String brand;
	private String model;
	private int year;
	private String fuelType;
	private String color;
	private double mileage;

	// This is the constructor for the car object that 
	// we can use later to initialize car objects from user input
	public PrCar(String carID, String brand, String model, int year, String fuelType, String color, double mileage) {
		super();
		this.carID = carID;
		this.brand = brand;
		this.model = model;
		this.year = year;
		this.fuelType = fuelType;
		this.color = color;
		this.mileage = mileage;
	}

	public String getCarID() {
		return carID;
	}

	public void setCarID(String carID) {
		this.carID = carID;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getMileage() {
		return mileage;
	}

	public void setMileage(double mileage) {
		this.mileage = mileage;
	}

	//Returns a formated output more readable to humans
	//Otherwise it would output a reference to the memory address.
	@Override
	public String toString() {
		return "PrCar [carID= " + carID + ", brand= " + brand + ", model= " + model + ", year= " + year + ", fuelType= "
				+ fuelType + ", color= " + color + ", mileage= " + mileage + "]";
	}

}
