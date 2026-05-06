/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.*;
import java.util.List;
import Model.*;
import java.util.ArrayList;

/**
 *
 * @author KHANH
 */
public class DAO extends DBContext {

    public DAO() {
    }
    private String status;
    private List<User> users;
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void loadDB1() {
    String sql = "SELECT * FROM user WHERE user = ? AND pass = ?;";
    try {
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            String name = rs.getString("username");
            String password = rs.getString("pass");
            int id = rs.getInt("roleId");
            users.add(new User(name, password, id));
        }
    } catch (SQLException e) {
        status = "Error at read user" + e.getMessage();
    }
}
    public List<User> getUsers() {
        return users;
    }
    
}