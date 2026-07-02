package com.linkedlist;

public class QueueMain {
	
	public static void main(String[]args) {
		    Queue<Integer> queue=new Queue<>();
		    queue.enqueue(new MyNode<Integer>(60));
		    queue.enqueue(new MyNode<Integer>(70));
		    queue.enqueue(new MyNode<Integer>(80));
		    queue.printqueue();
	}

}
