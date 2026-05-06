/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 *
 * @author ADMIN
 */
@Component
public class LibraryConfig {
@Value("${library.welcome.message}")
private String welcomeMessage;
@Value("${library.max.books}")
private int maxBooks;
public void printConfig() {
System.out.println("Message: " + welcomeMessage);
System.out.println("Max Books Allowed: " + maxBooks);
}

}