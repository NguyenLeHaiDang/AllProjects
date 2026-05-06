/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Customer;
import dal.DBContext;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author nvtha
 */
public class CustomerDAO extends DBContext{
   
    public List<Customer> getAlls() {
        List<Customer> list = new ArrayList<>();
        String sql = "select * from Customers c";
        try {
            
            PreparedStatement stm = connection.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            DateTimeFormatter dateformat = DateTimeFormatter.ofPattern("yyyy-MM-dd");            
            while (rs.next()) {                
                list.add(new Customer(rs.getInt("code"), rs.getString("name"),
                        rs.getDate("dob"),
                        rs.getBoolean("gender"),
                        rs.getString("address")) );
            }
            
        } catch (SQLException ex) {
            
        }
        return list;
    }
    
    public void Delete(int code) {
        List<Customer> list = new ArrayList<>();
        String sql = "delete from Customers \n" +
"where Code =?";
        try {
            
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setInt(1, code);
            int  rs = stm.executeUpdate();
            
            
        } catch (SQLException ex) {
            
        }
         
    }
}
