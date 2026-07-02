package com.linkedlist;

public class StackMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> stack=new Stack<>();
		stack.push(new MyNode<Integer>(70));
		stack.push(new MyNode<Integer>(40));
		stack.push(new MyNode<Integer>(50));
		stack.printStack();
		
		while(!stack.isEmpty()) {
			   System.out.println("peek : "+stack.peek());
			   System.out.println("pop : "+stack.pop());
		}
		
		

	}

}
