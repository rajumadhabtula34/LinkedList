package com.linkedlist;

public class QueueMain {
	
	public static void main(String[]args) {
		    Queue<Integer> queue=new Queue<>();
		    queue.enqueue(new MyNode<Integer>(60));
		    queue.enqueue(new MyNode<Integer>(70));
		    queue.enqueue(new MyNode<Integer>(80));
		    
		    while(!queue.isEmpty()) {
		    	  System.out.println("pop : " + queue.dequeue().getKey());
		    	  System.out.println("queue");
		    	  queue.printqueue();
		    	  System.out.println();
		    }
	}

}
