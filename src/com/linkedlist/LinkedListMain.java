package com.linkedlist;

public class LinkedListMain {

    public static void main(String[] args) {

        MyNode<Integer> first = new MyNode<>(56);
        MyNode<Integer> second = new MyNode<>(30);
        MyNode<Integer> third = new MyNode<>(70);

        LinkedList<Integer>list=new LinkedList<>();
        list.append(first);
        list.append(second);
        list.append(third);
        System.out.println("before pop:");
        list.printList();
        System.out.println();
        System.out.println("deleted node :");
        System.out.print(list.poplast());
        System.out.println("after pop");
        list.printList();
    }
}