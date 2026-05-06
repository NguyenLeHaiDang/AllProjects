/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Stack;

/**
 *
 * @author ADMIN
 */
import java.util.Scanner;

public class Stack{
    public static String Validate(Scanner sc) {
        String input;
        do {
            System.out.print("Enter a non-empty string: ");
            input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Invalid input. Please try again.");
            }
        } while (input.isEmpty());
        return input;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = Validate(sc);
        ArrayStack stack = new ArrayStack(input.length());
        System.out.println("\nPushing characters onto stack:");
        for (char c : input.toCharArray()) {
            stack.push(c);
        }
        StringBuilder reversed = new StringBuilder();
        System.out.println("\nPopping characters to reverse string:");
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        System.out.println("\nOriginal string: " + input);
        System.out.println("Reversed string: " + reversed);

    }
}
class ArrayStack {
    private char[] stack;
    private int top;
    private int capacity;
    public ArrayStack(int capacity) {
        this.capacity = capacity;
        stack = new char[capacity];
        top = -1;
    }
    public boolean isEmpty() {
        return top == -1;
    }
    public boolean isFull() {
        return top == capacity - 1;
    }
    public void push(char value) {
        if (isFull()) {
            System.out.println("Stack is full. Cannot push.");
            return;
        }
        stack[++top] = value;
        printStack();
    }
    public char pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
            return '\0';
        }
        char removed = stack[top--];
        printStack();
        return removed;
    }
    public char peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Nothing to peek.");
            return '\0';
        }
        return stack[top];
    }
    public void printStack() {
        System.out.print("Stack state: ");
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }
        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}


