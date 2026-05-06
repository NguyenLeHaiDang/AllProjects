/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Subject;
import dal.DBContext;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
/**
 *
 * @author nvtha
 */
public class SubjectDAO extends DBContext{
    public  List<Subject> getAllSubject(){
            List<Subject> list = new ArrayList();
        try {
            String sql="Select s.SubjectID id ,s.SubjectName name from Subjects s";
            PreparedStatement stm = connection.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()){
                list.add(new Subject(rs.getString("id")
                        , rs.getString("name")));
            }
           
        } catch (SQLException ex) {
            System.getLogger(SubjectDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
         return list;
    }
}
