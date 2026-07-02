package com.linkedlist;

public class LinkedListMain {

    public static void main(String[] args) {

        MyNode<Integer> first = new MyNode<>(56);
        MyNode<Integer> second = new MyNode<>(30);
        MyNode<Integer> third = new MyNode<>(70);
        MyNode<Integer> fourth = new MyNode<>(60);

        SortedLinkedList<Integer>list=new SortedLinkedList<Integer>();
        list.add(first);
        list.add(second);
        list.add(third);
        list.add(fourth);
        
        list.printlist();
        
        
        
        
        
        
        
        
    }
}