package com.kingshuk.corejava.algorithms.stack.usecases;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class StackWithLinkedList<T> {
    private int length;
    private GenericListNode<T> top;

    public void push(T data) {
        GenericListNode<T> genericListNode = GenericListNode.<T>builder()
                .val(data)
                .next(top)
                .build();

        top = genericListNode;
        length++;
    }

    public void printStack() {
        if (this.isEmpty()) {
            System.out.println("Stack is empty");
//            throw new RuntimeException("Stack is empty");
        }

        GenericListNode<T> currentNode = top;
        System.out.println("==============================");
        while (currentNode != null) {
            System.out.println(currentNode);
            currentNode = currentNode.getNext();
        }
    }

    public T pop() {
        if (this.isEmpty()) {
            System.out.println("Stack is empty");
            throw new RuntimeException("Stack is empty");
        }
        T result = top.getVal();
        top = top.getNext();
        length--;
        return result;
    }

    public T peek() {
        if (this.isEmpty()) {
            System.out.println("Stack is empty");
            throw new RuntimeException("Stack is empty");
        }
        return top.getVal();
    }

    public int size() {
        return length;
    }

    public boolean isEmpty() {
        return length == 0;
    }
}
