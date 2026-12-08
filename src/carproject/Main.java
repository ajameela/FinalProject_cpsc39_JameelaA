/*
Author: Jameela Ahmed
Class: Main.java

Description:
This class will run the whole car project 

Allows the user to view, search, sort, 
and count cars from a cvs file

Also has a Service Car feature that customers can 
add their car for servicing and uses the FIFO principle
Then saves the queue to a different csv file.
*/


package carproject;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {

		// load the csv file into the arraylist of PrCar objects called cars 
		//This list will be utilized throughout the file
		ArrayList<PrCar> cars = loadCars("Car_Data.csv");
		
		ServiceQueue serviceQueue = new ServiceQueue();

		System.out.println(cars.get(0));
		System.out.println(cars.get(1999));

		Scanner input = new Scanner(System.in);

		int choice = 0;

//		Tested to see if the hashtable works 
//		HashTable<String, Integer> test = new HashTable<>();
//		test.insert("Toyota", 5);
//		System.out.println(test.get("Toyota"));

		while (choice != 10) {
			System.out.println();
			System.out.println("1. Display Cars");
			System.out.println("2. Average Year");
			System.out.println("3. Cars in the Chosen Year");
			System.out.println("4. Oldest Cars");
			System.out.println("5. Newest Cars");
			System.out.println("6. Count by Brand");
			System.out.println("7. Ordered by Year");
			System.out.println("8. Search by Brand");
			System.out.println("9. Service Car");
			System.out.println("10. Exit");

			choice = input.nextInt();

			if (choice == 1) {
				for (PrCar car : cars) {
					System.out.println(car);
				}
			}

			if (choice == 2) {
				System.out.println(averageYear(cars));
			}

			if (choice == 3) {
				System.out.print("Enter year: ");

				int year = input.nextInt();

				findYear(cars, year);
			}

			if (choice == 4) {
				oldestYear(cars);
			}

			if (choice == 5) {
				newestYear(cars);
			}

			if (choice == 6) {

			    System.out.print("Enter brand: ");
			    String brand = input.next().toLowerCase();
			    
			    countBrands(cars, brand);
			}
			
			if (choice == 7) {
				CarSorter.viewCarsSortedByYear(cars);
			}
			
			if (choice == 8) {
				System.out.println("Enter Brand: ");
				String brand = input.next();
				
				// Uses insertion sort and binary search
				CarSorter.searchByBrand(cars, brand);
			}
			
			if (choice == 9) {
				
				// clears the left over data after choosing 9
				input.nextLine();
				
				System.out.print("Customer Name: ");
			    String customerName = input.nextLine();

			    System.out.print("Brand: ");
			    String brand = input.nextLine();

			    System.out.print("Model: ");
			    String model = input.nextLine();

			    System.out.print("Year: ");
			    int year = input.nextInt();
			    
			    input.nextLine();			    		    		    

			    System.out.print("Service Reason: ");
			    String reason = input.nextLine();
			    
			    ServiceCar customerCar = new ServiceCar(customerName, brand, model, year, reason);
			    
			    serviceQueue.enqueue(customerCar);
			    
			    //saves the the queue'd car into a csv file
			    saveServiceCar(customerCar);
			    
			    System.out.println();
			    System.out.println("Thank you, " + customerName + "!");
			    System.out.println(customerCar + "\nhas been added to the Service Queue.");
			    
			    System.out.println();
			    System.out.println("Current Service Queue: ");
			    serviceQueue.printQueue();
			}

		}

		input.close();

	}
	
	
	// Method that allows us to save each car that is put into Queue for servicing
	public static void saveServiceCar(ServiceCar car) {

	    try {
	        FileWriter writer =
	                new FileWriter("ServiceList.csv", true);

	        writer.write(car.getCustomerName() + "," + car.getBrand() + "," + car.getModel() + "," + 
	        		car.getYear() + "," + car.getServiceReason() + "\n");

	        writer.close();

	    } catch (IOException e) {
	        System.out.println("Error saving service car.");
	    }
	}

	// Loads the car data from the csv file
	public static ArrayList<PrCar> loadCars(String filename) {

		ArrayList<PrCar> cars = new ArrayList<>();

		try {

			
			Scanner file = new Scanner(new File(filename));

			// Skips first line *the headers*
			file.nextLine();

			while (file.hasNextLine() && cars.size() < 2000) {
				String line = file.nextLine();

				String[] parts = line.split(",");

				PrCar car = new PrCar(parts[0], parts[1], parts[2], Integer.parseInt(parts[3]), parts[4], parts[5],
						Double.parseDouble(parts[6]));

				cars.add(car);

			}

			file.close();

			System.out.println(cars.size() + " have been added to the list");

		} catch (FileNotFoundException e) {
			System.out.println("File not found");
		}

		return cars;

	}

	
	// Returns the average year of the whole list
	public static int averageYear(ArrayList<PrCar> cars) {

		int totalYear = 0;
		int average = 0;

		for (PrCar car : cars) {
			totalYear += car.getYear();

		}

		average = totalYear / cars.size();
		return average;

	}

	// Returns the year of the newest cars in inventory 
	// along with the list of car objects with that year
	public static void newestYear(ArrayList<PrCar> cars) {
		int newestYear = cars.get(0).getYear();

		for (PrCar car : cars) {

	        if (car.getYear() > newestYear) {
	            newestYear = car.getYear();
	        }
	    }

		System.out.println();
		System.out.println("Newest Year: " + newestYear);
		System.out.println("Here are all the cars with that same year:");
		
		for (PrCar car : cars) {

	        if (car.getYear() == newestYear) {
	            System.out.println(car);
	        }
	    }

	}

	// Linearly searches through the list and finds what the oldest year would be
	public static void oldestYear(ArrayList<PrCar> cars) {
		int oldestYear = cars.get(0).getYear();

		for (PrCar car : cars) {
//			if (car.getYear() < oldestCar.getYear()) {
//				oldestCar = car;
//			}
			
			if (car.getYear() < oldestYear) {
	            oldestYear = car.getYear();
	        }
		}

		System.out.println();
		System.out.println("Oldest Year: " + oldestYear);
		System.out.println("Here are all the cars with that same year:");
		
		for (PrCar car : cars) {

	        if (car.getYear() == oldestYear) {
	            System.out.println(car);
	        }
	    }

	}

	
	// Returns count of cars with a certain brand, input from the user.
	public static void countBrands(ArrayList<PrCar> cars, String searchedBrand) {

		HashTable<String, Integer> brandCounts = new HashTable<>();

		// Grouping the cars by brand name and counting how many in each
		for (PrCar car : cars) {
			String brand = car.getBrand().toLowerCase();

			Integer count = brandCounts.get(brand);

			if (count == null)
				brandCounts.insert(brand, 1);
			else
				brandCounts.insert(brand, count + 1);
		}

		Integer count = brandCounts.get(searchedBrand);

		if (count == null)
			System.out.println("No cars found for " + searchedBrand);
		else
			System.out.println("Current Count: " + count);

	}


	// Returns all car objects with the year from user input
	public static void findYear(ArrayList<PrCar> cars, int year) {
		boolean found = false;

		for (PrCar car : cars) {
			if (car.getYear() == year) {
				found = true;

				System.out.println();
				System.out.println(car);
			}
		}

		// In case there are NO cars found with that Year.
		if (!found) {
			System.out.println("No cars found.");
		}

	}

}
