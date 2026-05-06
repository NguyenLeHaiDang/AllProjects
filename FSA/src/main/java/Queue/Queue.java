/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Queue;

/**
 *
 * @author ADMIN
 */
    import java.util.Scanner;

public class Queue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int capacity = Validate(sc, "Enter queue capacity: ");
        ArrayQueue queue = new ArrayQueue(capacity);
        while (true) {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Check empty queue");
            System.out.println("5. Exit");
            int choice = Validate(sc, "Choose an option: ");
            switch (choice) {
                case 1:
                    int customerId = Validate(sc, "Enter integer: ");
                    queue.enqueue(customerId);
                    break;
                case 2:
                    queue.dequeue();
                    break;
                case 3:
                    queue.peek();
                    break;
                case 4:
                    System.out.println(queue.isEmpty() ? "Queue is empty." : "Queue is not empty.");
                    break;
                case 5:
                    System.out.println("Exiting program.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
    public static int Validate(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.print("Enter an integer: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
class ArrayQueue {
    private int[] queue;
    private int front, rear, size, capacity;
    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }
    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isFull() {
        return size == capacity;
    }
    public void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot enqueue.");
            return;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;
        printQueue();
    }
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return;
        }
        int removed = queue[front];
        front = (front + 1) % capacity;
        size--;
        System.out.println("Dequeued element: " + removed);
        printQueue();
    }
    public void peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Nothing to peek.");
            return;
        }
        System.out.println("First element: " + queue[front]);
    }
    public void printQueue() {
        System.out.print("Current Queue: ");
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % capacity] + " ");
        }
        System.out.println();
    }
}

