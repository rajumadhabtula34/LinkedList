package com.linkedlist;

public class Stack <K> {
         private LinkedList<K> list=new LinkedList<K>();
         void push(INode<K> newnode) {
        	    list.add(newnode);
         }
         void printStack() {
        	    list.printList();
         }
         INode<K> peek() {
        	    return list.head;
         }
         INode<K> pop() {
        	    return list.pop();
         }
         boolean isEmpty() {
        	  return list.head==null;
        	 
         }
}

