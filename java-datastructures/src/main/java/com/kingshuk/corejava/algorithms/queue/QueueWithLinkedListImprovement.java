package com.kingshuk.corejava.algorithms.queue;


import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class QueueWithLinkedListImprovement {
    private QueueListNode front;
    private QueueListNode rear;
    @Getter
    private int size;

    public boolean isEmpty() {
        return size == 0;
    }


    public void enQueue(int data){
        QueueListNode newNode = new QueueListNode(data, null);

        if(isEmpty()){
            front = rear = newNode;
        }else{
            QueueListNode temp = rear;
            temp.setNext(newNode);
            rear = newNode;
        }

        size++;
    }

    public int deQueue(){
        if(isEmpty()){
            throw new RuntimeException("Queue is empty");
        }

        int result = front.getVal();
        front = front.getNext();
        size--;

        //If there are no more elements, we need to move the rear to null so that it can again start taking
        //New elements.
        //Note: It's actually working without this. Have to check this later
        if(isEmpty()){
          rear = null;
        }
        return result;
    }

    //Assignment
    public int peek(){
        if(isEmpty()){
            throw new RuntimeException("Queue is empty");
        }

        return front.getVal();
    }

    public void traverseList() {
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        QueueListNode currentNode = front;

        while (currentNode != null) {
            System.out.println(currentNode);
            currentNode = currentNode.getNext();
        }
    }
}
