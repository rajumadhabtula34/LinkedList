package com.linkedlist;

public class LinkedListMain {

    public static void main(String[] args) {

        MyNode<Integer> first = new MyNode<>(56);
        MyNode<Integer> second = new MyNode<>(30);
        MyNode<Integer> third = new MyNode<>(70);
        MyNode<Integer> fourth = new MyNode<>(60);

        LinkedList<Integer>list=new LinkedList<>();
        list.append(first);
        list.append(second);
        list.append(third);
        list.printList();
        System.out.println();
        INode<Integer> found= list.searchNode(third);
        list.afterAdd(found,fourth);
        list.printList();
        
        
        
    }
}