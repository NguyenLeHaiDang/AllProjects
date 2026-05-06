/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package DoubleLinkedList;

/**
 *
 * @author ADMIN
 */
public class DoubleLinkedList {
    //Defining node
    static class Node {
        int data;
        Node prev;
        Node next;
        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }
    //Defining list
    static class DoublyLinkedList {
        private Node head;
        private Node tail;
        //Head insertion
        public void insertAtHead(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = tail = newNode;
            } else {
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            }
            System.out.println("Inserted " + value + " at head");
            printForward();
        }
        //Tail insertion
        public void insertAtTail(int value) {
            Node newNode = new Node(value);
            if (tail == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
            System.out.println("Inserted " + value + " at tail");
            printForward();
        }
        //Delete node by value
        public void deleteByValue(int value) {
            if (head == null) {
                System.out.println("Cannot delete. List is empty.");
                return;
            }
            Node current = head;
            while (current != null && current.data != value) {
                current = current.next;
            }
            if (current == null) {
                System.out.println("Value " + value + " not found.");
                return;
            }
            //Head deletion
            if (current == head) {
                head = head.next;
                if (head != null) {
                    head.prev = null;
                } else {
                    tail = null;
                }
            }
            //Tail deletion
            else if (current == tail) {
                tail = tail.prev;
                tail.next = null;
            }
            //Middle node deletion
            else {
                current.prev.next = current.next;
                current.next.prev = current.prev;
            }
            System.out.println("Deleted value " + value);
            printForward();
        }
        //Forward traversal
        public void printForward() {
            if (head == null) {
                System.out.println("List is empty.");
                return;
            }
            System.out.print("Forward: ");
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " <-> ");
                current = current.next;
            }
            System.out.println("null");
        }
        //Backward traversal
        public void printBackward() {
            if (tail == null) {
                System.out.println("List is empty.");
                return;
            }
            System.out.print("Backward: ");
            Node current = tail;
            while (current != null) {
                System.out.print(current.data + " <-> ");
                current = current.prev;
            }
            System.out.println("null");
        }
    }
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        System.out.println("List with 10 integers:\n");
        for (int i = 1; i <= 10; i++) {
            list.insertAtTail(i);
        }
        System.out.println("\nTraversal in both directions:");
        list.printForward();
        list.printBackward();
        System.out.println("\nOperations\n");
        list.insertAtHead(37);
        list.insertAtTail(21);
        list.deleteByValue(5);     // delete existing
        list.deleteByValue(15);   // delete non-existent
        System.out.println("\nFinal traversal:");
        list.printForward();
        list.printBackward();
    }
}
