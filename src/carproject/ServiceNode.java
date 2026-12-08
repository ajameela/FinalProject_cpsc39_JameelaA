/*
Author: Jameela Ahmed
Class: ServiceNode.java

Description:
This class will be a single node 
that has a reference to the next node

Will be the start of the linked list or chain
that a Queue will be able to utilize.
*/

package carproject;

public class ServiceNode {
	
	public ServiceCar car;
	public ServiceNode next;
	
	public ServiceNode(ServiceCar newCar) {
		car = newCar;
		next = null;
	}
}
