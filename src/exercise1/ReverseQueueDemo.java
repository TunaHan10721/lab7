package exercise1;

public class ReverseQueueDemo {

    public static void reverseQueue(Queue queue1, Queue queue2) {
        // Base case: stop when queue1 is empty
        if (queue1.isEmpty()) {
            return;
        }

        // Remove the front element from queue1
        int value = queue1.dequeue();

        // Process the remaining elements
        reverseQueue(queue1, queue2);

        // After recursion returns, insert into queue2
        queue2.enqueue(value);
    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();

        // QUESTIONS:
        // 1. What would happen if we placed queue2.enqueue(value) before the recursive call?
        // The queue would NOT be reversed. It would copy the elements into queue2
        // in the same order: 10 -> 20 -> 30 -> 40 -> 50.

        // 2. What is the time complexity?
        // O(n), because we dequeue and enqueue each element one time.
    }
}