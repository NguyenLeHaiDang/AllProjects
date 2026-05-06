/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.University;
import dal.DBContext;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;


/**
 *
 * @author nvtha
 */
public class UnivertsityDAO extends DBContext{
    public  List<University> getAllUni(){
         List<University> list=new ArrayList();
        try {
           
            String sql="select u.UniversityID id, u.UniversityName name from University u";
            PreparedStatement pre = connection.prepareStatement(sql);
            ResultSet rs=pre.executeQuery();
            while (rs.next()){
                list.add(new University(rs.getString("id"), rs.getString("name")));
               // System.out.println(rs.getString("id")+" "+rs.getString("name"));
            }
            
        } catch (SQLException ex) {
            System.getLogger(UnivertsityDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return list;
    }
    public static void main(String[] args) {
        UnivertsityDAO obj = new UnivertsityDAO();
        if (obj.connection==null){
            System.out.println("Can not connect to DB");
        }else{
            System.out.println("Connected!!!!!!!");
            List <University> list= obj.getAllUni();
            for (University u : list) {
                System.out.println(u.getId()+" "+u.getName());
            }
        }
    }
    
}
