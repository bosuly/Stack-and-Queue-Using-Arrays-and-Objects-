/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arraymain;

/**
 *
 * @author USER
 */
public class stackarrayclass {
 
    int maxSize;
    int top;
    int[] stack;

    // Constructor
    stackarrayclass(int size) {
        maxSize = size;
        stack = new int[maxSize];
        top = -1;
    }

    // Push: Add element on top
    void push(int value) {
        if (isFull()) {
            System.out.println("️ Stack Overflow! Cannot push " + value);
        } else {
            stack[++top] = value;
            System.out.println(" Pushed: " + value);
        }
    }

    // Pop: Remove element from top
    void pop() {
        if (isEmpty()) {
            System.out.println("⚠️ Stack Underflow! No element to pop.");
        } else {
            int popped = stack[top--];
            System.out.println("🗑️ Popped: " + popped);
        }
    }

    // Peek: View top element
    void peek() {
        if (isEmpty()) {
            System.out.println("⚠️ Stack is empty. Nothing to peek.");
        } else {
            System.out.println("👀 Top element: " + stack[top]);
        }
    }

    // Check if empty
    boolean isEmpty() {
        return top == -1;
    }

    // Check if full
    boolean isFull() {
        return top == maxSize - 1;
    }

    // Display all elements
    void display() {
        if (isEmpty()) {
            System.out.println("⚠️ Stack is empty.");
        } else {
            System.out.print("📦 Stack contents (top → bottom): ");
            for (int i = top; i >= 0; i--) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }
}