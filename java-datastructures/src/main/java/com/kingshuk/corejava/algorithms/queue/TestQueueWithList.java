import com.kingshuk.corejava.algorithms.queue.QueueWithLinkedList;

void main() {
    long start = System.currentTimeMillis();
    QueueWithLinkedList queueWithArray = new QueueWithLinkedList(5);

    queueWithArray.traverseList();

    for (int i = 0; i < 5; i++) {
        queueWithArray.enQueue(i);
    }

    System.out.println("==================Before first enqueue================");
    queueWithArray.traverseList();
    System.out.println("==================After first enqueue================");

    System.out.println("==================before single dequeue================");
    System.out.println(queueWithArray.deQueue());

    queueWithArray.traverseList();
    System.out.println("==================After single dequeue================");

    System.out.println("==================before bulk dequeue================");

    for (int i = 0; i < queueWithArray.getSize() / 2; i++) {
        System.out.println(queueWithArray.deQueue());
    }

    queueWithArray.traverseList();
    System.out.println("==================After bulk dequeue================");
    System.out.println("==================before bulk enqueue================");

    for (int i = 0; i < queueWithArray.getSize() / 2; i++) {
        queueWithArray.enQueue(i);
    }

    queueWithArray.traverseList();
    System.out.println("==================Final print================");

    long end = System.currentTimeMillis();
    Duration duration = Duration.ofMillis(end - start);

    System.out.println("Time taken for the operation: "+ duration.toMillis()+" milliseconds");

}
