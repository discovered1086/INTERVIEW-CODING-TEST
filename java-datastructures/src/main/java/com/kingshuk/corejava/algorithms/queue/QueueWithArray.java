package com.kingshuk.corejava.algorithms.queue;

import lombok.Getter;

public class QueueWithArray {
    private final int[] queue;
    private int front = 0;
    private int rear = -1;
    @Getter
    private int size = 0;
    private int capacity = 0;

    public QueueWithArray(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public void enQueue(int data) {
        if (this.isFull()) {
            System.out.println("The queue is full");
            return;
        }

        if (rear == capacity - 1) {
            rear = 0;
        }

        queue[rear] = data;
        rear = (rear + 1) % capacity;
        size++;
    }

    public int deQueue() {
        if (this.isEmpty()) {
            System.out.println("The queue is empty");
            throw new RuntimeException("The queue is empty");
        }

        if (front == capacity - 1) {
            front = 0;
        }

        int result = queue[front];
        front++;
        size--;
        return result;
    }

    public int peek() {
        if (this.isEmpty()) {
            System.out.println("The queue is empty");
        }

        return queue[front];
    }

    public void printQueue() {
        if (this.isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        StringBuilder builder = new StringBuilder();

        int beginIndex;

        if (front >= rear) {
            beginIndex = rear;
        } else {
            beginIndex = front;
        }

        for (int i = beginIndex; i < capacity; i++) {
            builder.append(" ").append(queue[i]).append(" |");
        }

        System.out.println(builder);
    }
}
