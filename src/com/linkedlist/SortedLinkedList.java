package com.linkedlist;

public class SortedLinkedList<K extends Comparable<K>> {
          INode<K> head;
          void add(INode<K> newnode) {
        	      if(head==null||head.getKey().compareTo(newnode.getKey())>0) {
        	    	       newnode.setNext(head);
        	    	       head=newnode;
        	    	       return;
        	      }
        	      INode<K> temp=head;
        	      while((temp.getNext()!=null)&&(temp.getNext().getKey().compareTo(newnode.getKey())<0)) {
        	    	        temp=temp.getNext();
        	      }
        	      newnode.setNext(temp.getNext());
        	      temp.setNext(newnode);
        	      
          }
           void printlist() {
        	      INode<K> temp=head;
        	      while(temp!=null) {
        	    	  
        	    	  System.out.print(temp.getKey());
        	    	  if(temp.getNext()!=null) {
        	    	  System.out.print("->");
        	    	  }
        	    	  temp=temp.getNext();
        	    	  
        	      }
        	      System.out.println();
           }
          
}
