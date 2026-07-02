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
		   INode<K> temp=head;
		   head=head.getNext();
		   return temp;
	   }
	   INode<K> poplast(){
		      if(head==null) {
		    	     return head;
		      }
		      if(head==tail) {
		    	    INode <K> temp=head;
		    	    head=null;
		    	    tail=null;
		    	    return temp;
		      }
		      INode <K> temp=head;
		      while(temp.getNext()!=tail) {
		    	     temp=temp.getNext();
		      }
		      INode<K> newnode=tail;
		      temp.setNext(null);
		      return newnode;
		      
		      
	   }
	   INode<K> searchNode(INode<K> node){
		       INode<K> temp=head;
		       while(temp!=null) {
		       if(temp.getKey().equals(node.getKey())) {
		    	      return temp;
		       }
		       else {
		       temp=temp.getNext();
		       }
		       }
		       return null;
 	   }
	   public void afterAdd(INode<K> third, INode<K> fourth) {
		   
		   INode <K>temp=third.getNext();
		   third.setNext(fourth);
		   fourth.setNext(temp);
		   
	   }
	   public INode<K> deleteNode(INode<K> deletenode) {
		      INode<K> temp=head;
		      INode<K> prev=null;
		      while(temp!=null) {
		    	     if(temp.getKey().equals(deletenode.getKey())) {
		    	    	    if(prev==null) {
		    	    	    	   head=temp.getNext();
		    	    	    }
		    	    	    else {
		    	    	    	   prev.setNext(temp.getNext());
		    	    	    }
		    	    	    if(temp==tail) {
		    	    	    	  prev=tail;
		    	    	    }
		    	    	    return temp;
		    	    	    
		    	     }
		    	     prev=temp;
		    	     temp=temp.getNext();
		    	    
		      }
		      return null;
	   }
	   
	    public int size() {
	    	      int size=0;
	    	      INode<K> temp=head;
	    	      while(temp!=null) {
	    	    	     size++;
	    	    	     temp=temp.getNext();
	    	      }
	    	      return size;
	    }
       
       
	
}
