class Queue {
    int front = -1; // Points to the first element of the queue
    int rear = -1;  // Points to the last element of the queue
    int size = 5;   // Size of the queue
    int[] queue = new int[size]; // Array to store queue elements

    // Enqueue operation to add an element to the queue
    public void enqueue(int data) {
        if (rear == size - 1) {
            System.out.println("The Queue is Full !!");
        } else {
            if (front == -1 && rear == -1) { // Initialize front when adding the first element
                front = rear = 0;
                queue[rear] = data;
            System.out.println("Enqueued: " + data);
            rear++;

            }
        }
    }

    // Dequeue operation to remove an element from the queue
    public void dequeue() {
        if (front == -1 || front > rear) {
            System.out.println("The Queue is Empty !!");
        } else {
            System.out.println("Dequeued: " + queue[front]);
            front++;
            // Reset the queue when all elements are dequeued
            if (front > rear) {
                front = rear = -1;
            }
        }
    }

    // Peek operation to view the front element without removing it
    public void peek() {
        if (front == -1 || front > rear) {
            System.out.println("The Queue is Empty !!");
        } else {
            System.out.println("Front element: " + queue[front]);
        }
    }

    // Method to check if the queue is empty
    public boolean isEmpty() {
        return front == -1 || front > rear;
    }

    // Method to check if the queue is full
    public boolean isFull() {
        return rear == size - 1;
    }
}

public class queueUsingArrays {
    public static void main(String[] args) {
        Queue queue = new Queue();

        // Adding elements to the queue
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60); // This will print "The Queue is Full !!"

        // Viewing the front element
        queue.peek();

        // Removing elements from the queue
        queue.dequeue();
        queue.dequeue();
        queue.peek();

        // Checking if the queue is empty
        System.out.println("Is the queue empty? " + queue.isEmpty());

        // Removing all elements
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue(); // This will print "The Queue is Empty !!"

        // Final check
        System.out.println("Is the queue empty? " + queue.isEmpty());
    }
}
