/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testPackage;

import RepositoryLayer.DBSQL;
import java.sql.Connection;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

/**
 *
 * @author ADMIN
 */
public class TestClass {
    @Test
    public void testConnection() { 
        try (Connection conn = DBSQL.getConnection()) { 
            assertNotNull(conn, "Database connection should not be null");
            assertFalse(conn.isClosed(), "Database connection should be open");
            System.out.println("Success: Connected to the Library Management Database!");
        } catch (SQLException e) {
            System.err.println("Connection Failed!");
            e.printStackTrace();
            fail("Test failed due to database connection error.");
        }
    }
}
