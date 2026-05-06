/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package SingleLinkedList;

/**
 *
 * @author ADMIN
 */
public class SingleLinkedList {
    // Defining node
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    // Defining list
    static class SinglyLinkedList {
        private Node head;
        // Head insertion
        public void InsertAtHead(int value) {
            Node newNode = new Node(value);
            newNode.next = head;
            head = newNode;
            System.out.println("Inserted " + value + " at head");
            PrintList();
        }
        // Tail insertion
        public void InsertAtTail(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
                System.out.println("Inserted " + value + " as the first node");
                PrintList();
                return;
            }
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
            System.out.println("Inserted " + value + " at tail");
            PrintList();
        }
        // Delete node by value
        public void DeleteByValue(int value) {
            if (head == null) {
                System.out.println("Cannot delete. List is empty.");
                return;
            }
            // If head needs to be deleted
            if (head.data == value) {
                head = head.next;
                System.out.println("Deleted value " + value);
                PrintList();
                return;
            }
            Node current = head;
            while (current.next != null && current.next.data != value) {
                current = current.next;
            }
            if (current.next == null) {
                System.out.println("Value " + value + " not found in the list.");
            } else {
                current.next = current.next.next;
                System.out.println("Deleted value " + value);
                PrintList();
            }
        }
        // Traversal and print
        public void PrintList() {
            if (head == null) {
                System.out.println("List is empty.");
                return;
            }
            Node current = head;
            System.out.print("List: ");
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        System.out.println("Initial list of 10 integers\n");
        // Build list of 10 integers
        for (int i = 1; i <= 10; i++) {
            list.InsertAtTail(i);
        }
        System.out.println("\n--- Performing operations ---\n");
        // Insert operations
        list.InsertAtHead(17);
        list.InsertAtTail(95);
        // Delete operations
        list.DeleteByValue(5);    // delete existing value
        list.DeleteByValue(123);  // attempt to delete non-existent value
    }
}

