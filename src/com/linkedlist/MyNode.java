package com.linkedlist;

public class MyNode<K> implements INode<K>{
	
	 private K key;
	 INode<K> next;
	 public MyNode(K key) {
		// TODO Auto-generated constructor stub
		 this.key=key;
		 this.next=null;
	}

	@Override
	public K getKey() {
		// TODO Auto-generated method stub
		return key;
	}

	@Override
	public void setKey(K key) {
		// TODO Auto-generated method stub
		this.key=key;
	}

	@Override
	public INode<K> getNext() {
		// TODO Auto-generated method stub
		return next;
	}

	@Override
	public void setNext(INode<K> next) {
		// TODO Auto-generated method stub
		this.next=next;
		
		
	}

	@Override
	public String toString() {
		return "MyNode [key=" + key + ", next=" + next + "]";
	}
	
	

}
