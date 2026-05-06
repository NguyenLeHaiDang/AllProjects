/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.*;
import java.util.List;
import java.util.Vector;
import Models.*;
import java.util.ArrayList;

/**
 *
 * @author KHANH
 */
public class DAO extends DBContext {

    public DAO() {
    }
    private String status;
    private List<Student> std;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    private List<Department> dept;
    public void loadDB1() {
    std = new Vector<>();
    String sql = "SELECT * FROM Student";
    try {
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            int id = rs.getInt("Id");
            String name = rs.getString("Name");
            boolean gender = rs.getBoolean("Gender");
            String departId = rs.getString("DepartId");
            Date dob = rs.getDate("dob");
            float gpa = rs.getFloat("Gpa");
            std.add(new Student(id, name, gender, departId, dob, gpa));
        }
    } catch (Exception e) {
        status = "Error at read student " + e.getMessage();
        e.printStackTrace();
    }
}
    public void loadDB2() {
        dept = new Vector<>();
        String sql = "select * from Department";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String id = rs.getString(1);
                String name = rs.getString(2);
                dept.add(new Department(id, name));
            }
        } catch (Exception e) {
            status = "Error at read department " + e.getMessage();
        }
    }

    public List<Department> getDept() {
        return dept;
    }

    public List<Student> getStd() {
        return std;
    }

    public void insert(int id, String name, boolean gender, String departId, Date dob, float gpa) {
        String sql = "Insert into Student values(?,?,?,?,?,?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setBoolean(3, gender);
            ps.setString(4, departId);
            ps.setDate(5, dob);
            ps.setFloat(6, gpa);

            ps.execute();

        } catch (Exception e) {
            System.out.println("Failed.");
        }
    }

    public void updateStudent(Student st) {
        String sql = "update Student "
                + "set name = ?, gender = ?, departId = ?, dob = ?, gpa = ? "
                + "where id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, st.getName());
            ps.setBoolean(2, st.isGender());
            ps.setString(3, st.getDepartId());
            ps.setDate(4, st.getDob());
            ps.setFloat(5, st.getGpa());
            ps.setInt(6, st.getId());

            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Failed.");
        }
    }

    public static void main(String[] args) {
        DAO d = new DAO();
        //d.insert(35, "test", true, "JP", null, 0);
        Student st = new Student(35, "test1", false, "JP", null, 5);
        d.updateStudent(st);
        d.deleteStudent(35);
        d.loadDB1();
        for (Student s : d.getStd()) {
            System.out.println(s.toString());

        }
    }

    public String getDepartment( String s){
        loadDB2();
        loadDB2();
        for (Department d : dept) {
            if(s.equals(d.getId()))
                return d.getDepart();
        }
        return "a";
    }
    
    public void deleteStudent(int id) {
        loadDB1();
        Student stu = new Student();
        for (Student student : std) {
            if (student.getId() == id) {
                stu = student;
                break;
            }
        }
        String sql = "delete from Student where id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ps.execute();
        } catch (Exception e) {
            System.out.println("Failed.");
        }
    }
}
