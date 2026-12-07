package carproject;

public class ServiceQueue {
	
	private ServiceNode front;
    private ServiceNode end;

    public ServiceQueue() {
        front = null;
        end = null;
    }
	
    
    public void enqueue(ServiceCar newCar) {

        ServiceNode newNode = new ServiceNode(newCar);

        if(front == null) {
            front = newNode;
        }
        else {
            end.next = newNode;
        }

        end = newNode;
    }
    
    public ServiceCar dequeue() {
    	
    	if(front == null) {
    	    return null;
    	}

        ServiceCar servicedCar = front.car;

        front = front.next;

        if(front == null) {
            end = null;
        }

        return servicedCar;
    }
    
    public ServiceCar peek() {
    	if(front == null) {
    	    return null;
    	}
    	
        return front.car;
    }
    
    public boolean isEmpty() {
        return front == null;
    }
    
    public void printQueue() {
    	ServiceNode current = front;
    	
    	if (current == null) {
    		System.out.println("Queue is empty.");
    		return;
    	}
    	
    	while(current != null) {
    		System.out.println(current.car);
    		current = current.next;
    	}
    }

}
