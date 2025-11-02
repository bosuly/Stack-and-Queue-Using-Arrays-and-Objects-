/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queuemian;

/**
 *
 * @author USER
 */
public class queue {
    int maxSize;
    int front, rear;
    int[] queue;

    // Constructor
    queue(int size) {
        maxSize = size;
        queue = new int[maxSize];
        front = 0;
        rear = -1;
    }

    // Enqueue: add element at the rear
    void enqueue(int value) {
        if (isFull()) {
            System.out.println("⚠️ Queue Overflow! Cannot enqueue " + value);
        } else {
            queue[++rear] = value;
            System.out.println("✅ Enqueued: " + value);
        }
    }

    // Dequeue: remove element from the front
    void dequeue() {
        if (isEmpty()) {
            System.out.println("⚠️ Queue Underflow! No element to dequeue.");
        } else {
            int removed = queue[front++];
            System.out.println("🗑️ Dequeued: " + removed);
        }
    }

    // Peek: view the front element
    void peek() {
        if (isEmpty()) {
            System.out.println("⚠️ Queue is empty. Nothing to peek.");
        } else {
            System.out.println("👀 Front element: " + queue[front]);
        }
    }

    // Check if queue is empty
    boolean isEmpty() {
        return front > rear;
    }

    // Check if queue is full
    boolean isFull() {
        return rear == maxSize - 1;
    }

    // Display queue contents
    void display() {
        if (isEmpty()) {
            System.out.println("⚠️ Queue is empty.");
        } else {
            System.out.print("📦 Queue contents (front → rear): ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }
}