import com.kingshuk.corejava.algorithms.queue.QueueWithArray;

void main() {
    QueueWithArray queueWithArray = new QueueWithArray(10);

    queueWithArray.printQueue();

    for (int i = 0; i < 10; i++) {
        queueWithArray.enQueue(i);
    }

    queueWithArray.printQueue();

    System.out.println(queueWithArray.deQueue());

    queueWithArray.printQueue();

    for (int i = 0; i < queueWithArray.getSize() / 2; i++) {
        System.out.println(queueWithArray.deQueue());
    }

    queueWithArray.printQueue();

    for (int i = 0; i < queueWithArray.getSize() / 2; i++) {
        queueWithArray.enQueue(i);
    }

    System.out.println(queueWithArray.peek());
    queueWithArray.printQueue();
}
