/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controllers;

import dal.DAO;
import Models.Student;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Date;

/**
 *
 * @author KHANH
 */
public class Update extends HttpServlet {

    DAO dao;

    @Override
    public void init() {
        dao = new DAO();
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Update</title>");
            out.println("</head>");
            out.println("<body>");
            dao.loadDB1();
            dao.loadDB2();
            String temp = request.getParameter("idstu");
                int id = Integer.parseInt(temp);
                Student student = new Student();
                for (Student s : dao.getStd()) {
                    if (s.getId() == id) {
                        student = s;
                        break;
                    }
                }
            out.println("<h1>Servlet Update at " + request.getContextPath() + "</h1>");
            out.println("<form action='Update' method='post'>"
                    + "ID: <input type = 'hidden' name = 'id' value='"+student.getId()+"'><br>"
                    + "Name: <input type='text' name = 'txtName' value = '" + student.getName() + "' id = 'txt_name' /><br>"
                    + "<label>Gender</label>"
                    + " <input type='radio' name='genderId' value='Male' "
                    + (student.isGender() == true ? "checked" : "") + "> Male"
                    + " <input type='radio' name='genderId' value='Female' "
                    + (student.isGender() == false ? "checked" : "") + "> Female <br>"
                    + "<label name = 'departId' id='depart_Id'>Department: </label><br> "
                    + "<label><input type='radio' name='departId' value='AI' "
                    + (student.getDepartId().equals("AI") ? "checked" : "") + "> AI</label><br>"
                    + "<label><input type='radio' name='departId' value='IA' "
                    + (student.getDepartId().equals("IA") ? "checked" : "") + "> IA</label><br>"
                    + "<label><input type='radio' name='departId' value='JP' "
                    + (student.getDepartId().equals("JP") ? "checked" : "") + "> JP</label><br>"
                    + "<label><input type='radio' name='departId' value='En' "
                    + (student.getDepartId().equals("En") ? "checked" : "") + "> En</label><br>"
                    + "<label><input type='radio' name='departId' value='BA' "
                    + (student.getDepartId().equals("BA") ? "checked" : "") + "> BA</label><br>"
                    + "<label><input type='radio' name='departId' value='GD' "
                    + (student.getDepartId().equals("GD") ? "checked" : "") + "> GD</label><br>"
                    + "<label><input type='radio' name='departId' value='SE' "
                    + (student.getDepartId().equals("SE") ? "checked" : "") + "> SE</label><br>"
                    + "DOB: <input type='date' name='dobId' value='" + student.getDob() + "' id = 'dob_Id'/><br>"
                    + "GPA: <input type='text' name='gpaId' id = 'gpa_id' value='" + student.getGpa() + "'/><br>"
                    + "<input type='submit' value='Update' id='btnUpdate'/>"
                    + "</form>"
            );
            out.println("<br><br><a href = 'Create'>Cancel</a>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("txtName");
            String genderStr = request.getParameter("genderId");
            boolean gender = genderStr.equals("Male"); 
            String depart = request.getParameter("departId");
            String strDob = request.getParameter("dobId");
            Date dob = null;
            if (strDob != null && !strDob.isEmpty()) {
                dob = Date.valueOf(strDob);
            }            
            float gpa = Float.parseFloat(request.getParameter("gpaId"));
            Student st = new Student(id, name, gender, depart, dob, gpa);
            dao.updateStudent(st);  
        } catch (Exception e) {
            request.getRequestDispatcher("Update").forward(request, response);
        }
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
