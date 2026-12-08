/*
Author: Jameela Ahmed
Class: CarSorter.java

Description:
Class has different sorting and searching algorithms
This is used through the Car Inventory program
MergeSort, Merge, Insertion Sort, Binary Search
Got these algorithms from Zybooks and adjusted to take in car objects
*/

package carproject;

import java.util.ArrayList;



public class CarSorter {
	
	// Searches through the list of car objects with Binary search
	// after it is sorted using Insertion Sort 
	// Outputs all car objects to the user
	public static void searchByBrand(ArrayList<PrCar> cars, String brand) {
		
		// Made a copy so we do not mess with original
		ArrayList<PrCar> sortedCars = new ArrayList<>(cars);
		
		insertionSort(sortedCars);
		
		int index = binarySearch(sortedCars, brand);
		
		if(index == -1) {
			System.out.println("Brand not found.");
			return;
		}
		
		//look before this index and find where the index no longer equals the name of the brand
		int start = index; 
		while(start > 0 && sortedCars.get(start - 1).getBrand().equalsIgnoreCase(brand)) {
			start--;
		}		
		
		//print out all the branded cars
		while (start < sortedCars.size() && sortedCars.get(start).getBrand().equalsIgnoreCase(brand)){
			System.out.println(sortedCars.get(start));
			start++;
		}
		
	}
	
	
	// Sorts the car objects alphabetically by brand
	// Time Complexity: Θ(n^2)
	public static void insertionSort(ArrayList<PrCar> cars) {
		for (int i = 1; i < cars.size(); i++) {
			int j = i;
			// while (j > 0 && numbers[j] < numbers[j - 1]) {
			while (j > 0 && cars.get(j).getBrand().compareToIgnoreCase(cars.get(j - 1).getBrand()) < 0) {
				// Swap numbers[j] and numbers [j - 1]
				PrCar temp = cars.get(j);
				// numbers[j] = numbers[j + 1];
				cars.set(j, cars.get(j - 1));
				// numbers[j + 1] = temp;
				cars.set(j - 1, temp);
				j--;
			}
		}
	}
	
	// Searches for the car object with the same name as the key
	// Time Complexity: Θ(log(n))
	public static int binarySearch(ArrayList<PrCar> cars, String key) {
		int low = 0;
		int high = cars.size() - 1;

		while (high >= low) {
			int mid = (high + low) / 2;
			
			if (cars.get(mid).getBrand().compareToIgnoreCase(key) < 0) {
				low = mid + 1;
			} else if (cars.get(mid).getBrand().compareToIgnoreCase(key) > 0) {
				high = mid - 1;
			} else {
				return mid;
			}
		}

		return -1; // not found
	}
	
	//Sorts the entire list by year from oldest to newest
	public static void sortByYear(ArrayList<PrCar> cars) {
		
		if (cars == null || cars.size() <= 1) {
			System.out.println("No cars to display.");
			return;
		}
		
		mergeSort(cars, 0, cars.size() - 1);
	}
	
	// Displays the sorted cars after using sortByYear()
	public static void viewCarsSortedByYear(ArrayList<PrCar> cars) {
		if (cars == null || cars.isEmpty()) {
			System.out.println("No cars to display.");
			return;
		}

		ArrayList<PrCar> copy = new ArrayList<>(cars);
		sortByYear(copy);

		for (PrCar car : copy) {
			System.out.println(car);
		}
	}
	
	// Splits up each object from the array list
	// Until they are by themselves
	// Then calls on merge() to bring them all back together in order.
	// Time Complexity: Θ(n log(n))
	public static void mergeSort(ArrayList<PrCar> cars, int leftFirst, int rightLast) {
		if (leftFirst >= rightLast)
			return;
		
		int mid = leftFirst + (rightLast - leftFirst) / 2;
		
		mergeSort(cars, leftFirst, mid);
		mergeSort(cars, mid +1 , rightLast);
		merge(cars, leftFirst, mid, rightLast);
	}
	
	// Compares 2 car objects, which ever object has the year with the least gets put in first
	// Does this comparison and merging until there is only 1 list again
	// This time its in order
	public static void merge(ArrayList<PrCar> cars, int leftFirst, int leftLast, int rightLast) {
		int mergedSize = rightLast - leftFirst + 1;
		
		
		ArrayList<PrCar> mergedCars = new ArrayList<>(mergedSize);
		
		for(int i = 0; i < mergedSize; i++) {
			mergedCars.add(null);
		}
		
		int mergePos = 0;
		int leftPos = leftFirst;
		int rightPos = leftLast + 1;
		
		while (leftPos <= leftLast && rightPos <= rightLast) {
			if (cars.get(leftPos).getYear() <= cars.get(rightPos).getYear()) {
                mergedCars.set(mergePos, cars.get(leftPos));
                leftPos++;
            } else {
                mergedCars.set(mergePos, cars.get(rightPos));
                rightPos++;
            }
            mergePos++;
		}
		
		while (leftPos <= leftLast) {
            mergedCars.set(mergePos, cars.get(leftPos));
            leftPos++;
            mergePos++;
        }

        while (rightPos <= rightLast) {
            mergedCars.set(mergePos, cars.get(rightPos));
            rightPos++;
            mergePos++;
        }

        for (mergePos = 0; mergePos < mergedSize; mergePos++) {
            cars.set(leftFirst + mergePos, mergedCars.get(mergePos));
        }		
		
	}

}
