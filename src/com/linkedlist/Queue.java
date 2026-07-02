package com.linkedlist;

public class Queue <K>{
	LinkedList<K> list=new LinkedList<K>();
	void enqueue(INode<K> newnode ) {
		  list.append(newnode);
	}
	void printqueue() {
	     list.printList();	
	}
	INode<K> dequeue(){
		  return list.pop();
	}
	boolean isEmpty() {
		   return list.head==null;
	}
	
	

}
