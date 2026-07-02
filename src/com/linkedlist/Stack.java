package com.linkedlist;

public class Stack <K> {
         private LinkedList<K> list=new LinkedList<K>();
         void push(INode<K> newnode) {
        	    list.add(newnode);
         }
         void printStack() {
        	    list.printList();
         }
}
