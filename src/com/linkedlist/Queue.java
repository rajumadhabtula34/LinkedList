package com.linkedlist;

public class Queue <K>{
	LinkedList<K> list=new LinkedList<K>();
	void enqueue(INode<K> newnode ) {
		  list.append(newnode);
	}
	void printqueue() {
	     list.printList();	
	}

}
