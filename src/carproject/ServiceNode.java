package carproject;

public class ServiceNode {
	
	public ServiceCar car;
	public ServiceNode next;
	
	public ServiceNode(ServiceCar newCar) {
		car = newCar;
		next = null;
	}
}
