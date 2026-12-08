12/7 ReadMe
The title of the project is called Car Inventory
The program allows the user to interact in different ways with the current inventory of cars from a CSV file.
Features include Displaying cars, the average year, cars within a chosen year, oldest cars, newest cars, 
count by brand, ordered by year, search by brand, and Services the users Car.  

The user is able to run the program through the console to navigate each option presented to the user. 

Data Structures Used:
ArrayList, Hash Table, and Queue

Sorting/Searching Algorithms Used:
Merge Sort
Insertion Sort
Binary Search

11/30 Progress Note:

Added 2 java classes for the implementation of a Hash Table. 
	One class was for a single item or the start of creating each node. 
	The other java class holds all of the methods that allow us to hash,insert, get, etc.

Added to the display option "6. Number of Cars by Brand" to output the current inventory of cars with that specific brand.
	Based on the users input.
	
Added to the display menu option "7. Sort Cars by Year" where it uses mergeSort to sort the whole list by year and print out
	Without disrupting original list. 

Changed:
	
		4. Oldest Year will now output all the cars if they have the same year.
		5. Newest Year will now output all the cars if they have the same year.
