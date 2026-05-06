/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dal.DAO;
import Models.*;
import java.sql.Date;

/**
 *
 * @author ADMIN
 */
public class LoadDB_JSTL extends HttpServlet {
    private DAO dao;
    public void init() {
        dao = new DAO();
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
        Object o1 = request.getParameter("type");
        Object o2 = request.getParameter("id");
            if (o1 != null) {
                if ((o1+"").equals("0")) {
                    try {
                        int id = Integer.parseInt(o2+"");
                        request.setAttribute("update", id);
                    }
                    catch (Exception e) {
                        request.removeAttribute("update");
                    }
                }
                if ((o1+"").equals("1")) {
                    
                }
            }
        dao.loadDB1();
        dao.loadDB2();
        request.setAttribute("DB", dao);
        request.getRequestDispatcher("Views/LoadDB_JSTL.jsp").forward(request, response);   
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
            Object o1 = request.getParameter("type");
            Object o2 = request.getParameter("id");
            String dob = request.getParameter("dobId");
            int id = Integer.parseInt(request.getParameter("txtId").trim());
            String name = request.getParameter("txtName");
            boolean gender = request.getParameter("genderId") == null ? true : false;
            String departId = "AI";
            Date DOB = null;
            if (dob != null && !dob.isEmpty()) {
                DOB = Date.valueOf(dob);
            }
            float gpa = Float.parseFloat(request.getParameter("gpaId"));
            boolean insert1 = true;
            for (Student s : dao.getStd()) {
                if (s.getId() == id) {
                    insert1 = false;
                    break;
                }
            }
            Student st = new Student(id, name, gender, departId, DOB, gpa);
            if (o1!=null && insert1)
                dao.insert(id, name, gender, departId, DOB, gpa);
            if (o2!=null && insert1)
                dao.updateStudent(st);
        } catch (Exception e) {
        }
        doGet(request, response);
        //response.sendRedirect("LoadDB_JSTL.jsp");
        //request.getRequestDispatcher("Views/LoadDB_JSTL.jsp").forward(request, response);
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
