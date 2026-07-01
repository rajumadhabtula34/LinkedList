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
	   public void insert(INode<K> first,INode<K> newnode) {
		   
		// TODO Auto-generated method stub
		   INode<K> temp=first.getNext();
		   first.setNext(newnode);
		   newnode.setNext(temp);
		
	   }
	   INode<K> pop() {
		   INode temp=head;
		   head=head.getNext();
		   return temp;
	   }
       
       
	
}
