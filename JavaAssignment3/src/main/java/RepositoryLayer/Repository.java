/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package RepositoryLayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author ADMIN
 */
public class Repository {
    public void addBook(String title, String author, int year, boolean available) {
        String sql = "INSERT INTO Books (title, author, published_year, available) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBSQL.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setInt(3, year);
            pstmt.setBoolean(4, available);
            pstmt.executeUpdate();
            System.out.println("Book added successfully.");
        } catch (SQLException e) {
            System.err.println("Error inserting book: " + e.getMessage());
        }
    }
    public void listAllBooks() {
        String sql = "SELECT * FROM Books";
        try (Connection conn = DBSQL.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("book_id") +
                        ", Title: " + rs.getString("title") +
                        ", Author: " + rs.getString("author") +
                        ", Year: " + rs.getInt("published_year") +
                        ", Available: " + rs.getBoolean("available"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateBook(int id, String title, String author, int year, boolean available) {
        String sql = "UPDATE Books SET title = ?, author = ?, published_year = ?, available = ? WHERE book_id = ?";
        try (Connection conn = DBSQL.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setInt(3, year);
            pstmt.setBoolean(4, available);
            pstmt.setInt(5, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Book ID " + id + " updated successfully.");
            } else {
                System.out.println("Book ID " + id + " not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error updating book: " + e.getMessage());
        }
    }
    public void deleteBook(int id) {
        String sql = "DELETE FROM Books WHERE book_id = ?";
        try (Connection conn = DBSQL.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Book ID " + id + " deleted successfully.");
            } else {
                System.out.println("Book ID " + id + " not found.");
            }
        } catch (SQLException e) {
            System.err.println("Error deleting book: " + e.getMessage());
        }
    }
}
