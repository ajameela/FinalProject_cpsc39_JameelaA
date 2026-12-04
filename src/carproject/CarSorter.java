package carproject;

import java.util.ArrayList;
import java.util.Comparator;

public class CarSorter {
	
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
	
	public static void mergeSort(ArrayList<PrCar> cars, int leftFirst, int rightLast) {
		if (leftFirst >= rightLast)
			return;
		
		int mid = leftFirst + (rightLast - leftFirst) / 2;
		
		mergeSort(cars, leftFirst, mid);
		mergeSort(cars, mid +1 , rightLast);
		merge(cars, leftFirst, mid, rightLast);
	}
	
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
