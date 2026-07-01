package com.linkedlist;

public class LinkedList<K> {
       INode<K> head;
       INode<K> tail;
        
       void add(INode<K> newnode) {
    	      if(head==null) {
    	    	    head=newnode;
    	    	    tail=newnode;
    	      }
    	      else {
    	    	     newnode.setNext(head);
    	    	     head=newnode;
    	 
    	      }
       }
       void append(INode<K> newnode) {
    	      if(head==null) {
    	    	     head=newnode;
    	    	     tail=newnode;
    	      }
    	      else {
    	    	       tail.setNext(newnode);
    	    	       tail=newnode;
    	      }
       }
       
       void printList() {
    	   INode<K> temp=head;
    	   while(temp!=null) {
    		      System.out.print(temp.getKey());
    		      if(temp.getNext()!=null) {
    		    	  System.out.print("->");  
    		      }
    		      
    		      temp=temp.getNext();
    	   }
    	   
       }
       
       
	
}
