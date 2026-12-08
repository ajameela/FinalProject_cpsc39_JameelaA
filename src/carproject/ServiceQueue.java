/*
Author: Jameela Ahmed
Class: ServiceQueue.java

Description:
Creates a queue for servicing car objects
Uses a linked list of ServiceNode objects
Options include enqueue, dequeue, peek
This allows us to keep the objects in FIFO order;
*/

package carproject;

public class ServiceQueue {
	
	private ServiceNode front;
    private ServiceNode end;

    public ServiceQueue() {
        front = null;
        end = null;
    }
	
    //Add a new car to the end of the queue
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
    
    //Removes and returns the first car in the queue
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
    
    // Returns the first car without removing it
    public ServiceCar peek() {
    	if(front == null) {
    	    return null;
    	}
    	
        return front.car;
    }
    
    // Checks whether the queue is empty
    public boolean isEmpty() {
        return front == null;
    }
    
    // Prints the current queue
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
