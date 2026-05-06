/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package PresentationLayer;

import RepositoryLayer.Repository;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
    /**
    * @param args the command line arguments
    */
    public static void main(String[] args) {
        Repository repo = new Repository();
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        System.out.println("--- Library Management System ---");
        while (running) {
            System.out.println("\n1. Add Book\n2. List All Books\n3. Update Book\n4. Delete Book\n5. Exit");
            System.out.print("Select an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Year of Publication: ");
                    int year = sc.nextInt();
                    repo.addBook(title, author, year, true);
                    break;
                case 2:
                    repo.listAllBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("New Author: ");
                    String newAuthor = sc.nextLine();
                    System.out.print("New Year of Publication: ");
                    int newYear = sc.nextInt();
                    repo.updateBook(updateId, newTitle, newAuthor, newYear, true);
                    break;
                case 4:
                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();
                    repo.deleteBook(deleteId);
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting System...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        sc.close();
    }
}
