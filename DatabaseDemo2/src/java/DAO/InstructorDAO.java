/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Instructor;
import Model.Subject;
import dal.DBContext;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author nvtha
 */
public class InstructorDAO extends DBContext {

    public List<Instructor> getAllInstructor() {
        List<Instructor> list = new ArrayList<>();
        String sql = "Select i.InstructorID id,i.InstructorName name,\n"
                + "i.BirthDate dob,i.Gender gender,i.SubjectID subId,s.SubjectName subName\n"
                + "from Instructors i\n"
                + "left join Subjects s on s.SubjectID = i.SubjectID ";
        try {

            PreparedStatement stm = connection.prepareStatement(sql);

            ResultSet rs = stm.executeQuery();
            DateTimeFormatter dateformat = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            while (rs.next()) {
                list.add(new Instructor(rs.getString("id"), rs.getString("name"),
                        rs.getDate("dob").toLocalDate().format(dateformat),
                        rs.getBoolean("gender"),
                        new Subject(rs.getString("subId"),
                                rs.getString("subName"))));
            }

        } catch (SQLException ex) {
            System.getLogger(InstructorDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return list;
    }

    public List<Instructor> getAllInstructorbySubId(String subId) {
        List<Instructor> list = new ArrayList<>();
        String sql = "Select i.InstructorID id,i.InstructorName name,\n"
                + "i.BirthDate dob,i.Gender gender,i.SubjectID subId,s.SubjectName subName\n"
                + "from Instructors i\n"
                + "left join Subjects s on s.SubjectID = i.SubjectID where s.SubjectID=?";
        try {

            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setString(1, subId);
            ResultSet rs = stm.executeQuery();
            DateTimeFormatter dateformat = DateTimeFormatter.ofPattern("yyyy-MM-dd");

            while (rs.next()) {
                list.add(new Instructor(rs.getString("id"), rs.getString("name"),
                        rs.getDate("dob").toLocalDate().format(dateformat),
                        rs.getBoolean("gender"),
                        new Subject(rs.getString("subId"),
                                rs.getString("subName"))));
            }

        } catch (SQLException ex) {
            System.getLogger(InstructorDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return list;
    }

    public void delete(String id) {

        String sql = "delete from Instructors\n"
                + "where InstructorID=?";
        try {

            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setString(1, id);
            int numofdeletedrow = stm.executeUpdate();

        } catch (SQLException ex) {

        }

    }

    public void update(Instructor ins) {

        String sql = "update Instructors\n"
                + "set InstructorName=?,\n"
                + " BirthDate=?,\n"
                + " Gender=?,\n"
                + " SubjectID=?\n"
                + " \n"
                + "where InstructorID=?";
        try {
            
            PreparedStatement stm = connection.prepareStatement(sql);
            stm.setString(1, ins.getName());
            stm.setString(2, ins.getDob());
            stm.setBoolean(3, ins.isGender() );
            stm.setString(4, ins.getSubject().getId());
            stm.setString(5, ins.getId());
            stm.executeUpdate();
             
        } catch (SQLException ex) {

        }
    }

    public static void main(String[] args) {
        List<Instructor> list = new InstructorDAO().getAllInstructorbySubId("NWC202");
        for (Instructor i : list) {
            System.out.println(i.getSubject().getId());
        }
    }
}
