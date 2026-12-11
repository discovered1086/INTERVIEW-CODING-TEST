package com.kingshuk.corejava.algorithms.queue;


import lombok.Getter;

public class QueueWithLinkedList {
    private final int capacity;
    private QueueListNode front;
    private QueueListNode rear;
    @Getter
    private int size;

    public QueueWithLinkedList(int capacity){
        this.capacity = capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enQueue(int data){
        if(isFull()){
            System.out.println("The queue is full");
            return;
        }

        if(isEmpty()){
            front = rear = new QueueListNode(data, null);
        }else{
            QueueListNode temp = rear;
            QueueListNode newNode = new QueueListNode(data, null);
            newNode.setNext(temp);
            rear = newNode;
        }

        size++;
    }

    public int deQueue(){
        if(isEmpty()){
            throw new RuntimeException("Queue is empty");
        }

        int result = front.getVal();
        QueueListNode currentNode = rear;

        while (currentNode.getNext() != front) {
            currentNode = currentNode.getNext();
        }
        currentNode.setNext(null);
        front = currentNode;
        size--;
        return result;
    }

    public void traverseList() {
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        QueueListNode currentNode = rear;

        while (currentNode != null) {
            System.out.println(currentNode);
            currentNode = currentNode.getNext();
        }
    }
}
