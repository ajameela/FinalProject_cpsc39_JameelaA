/*
Author: Jameela Ahmed

Class: ServiceCar.java

Description:
Class will represent a customers car object
Stores the car information that will provided by the user
Has getters and setters and toString.
*/


package carproject;

public class ServiceCar {
	
	private String customerName;
    private String brand;
    private String model;
    private int year;
    private String serviceReason;
    
    
	public ServiceCar(String customerName, String brand, String model, int year, String serviceReason) {
		super();
		this.customerName = customerName;
		this.brand = brand;
		this.model = model;
		this.year = year;
		this.serviceReason = serviceReason;
	}
	
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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

	public String getServiceReason() {
		return serviceReason;
	}

	public void setServiceReason(String serviceReason) {
		this.serviceReason = serviceReason;
	}

	@Override
	public String toString() {
		return "ServiceCar [customerName= " + customerName + ", brand= " + brand + ", model= " + model + ", year= " + year
				+ ", serviceReason= " + serviceReason + "]";
	}
    
    

}
