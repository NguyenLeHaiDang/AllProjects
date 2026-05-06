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
import java.util.*;

/**
 *
 * @author ADMIN
 */
public class SortData extends HttpServlet {
private DAO dao;
    public void init() {
        dao = new DAO();
    }
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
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
            out.println("<title>Servlet SortData</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SortData at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        //processRequest(request, response);
        dao.loadDB1();
        dao.loadDB2();
        request.setAttribute("DB", dao);
        request.getRequestDispatcher("Views/SortData.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        //processRequest(request, response);
        dao.loadDB1();
        dao.loadDB2();
        Collections.sort(dao.getStd(), new Comparator<Student>() {
        @Override
        public int compare(Student o1, Student o2) {
            int result = 0;
            String deptName1 = dao.getDepartment(o1.getDepartId());
            String deptName2 = dao.getDepartment(o2.getDepartId()); 
            result = deptName1.compareTo(deptName2);
            if (result != 0) {
                return result; 
            }
            result = Boolean.compare(o1.isGender(), o2.isGender()) * -1;     
            if (result != 0) {
                return result;
            }
            result = o1.getName().compareTo(o2.getName()) * -1;
            if (result != 0) {
                return result;
            }
            result = Integer.compare(o1.getId(), o2.getId()); 
            return result; 
        }
    });
        request.setAttribute("DB", dao);
        request.setAttribute("Id", request.getParameter("txt_id"));
        request.setAttribute("Name", request.getParameter("txt_name"));
        request.setAttribute("Gender", request.getParameter("txt_gender"));
        request.setAttribute("Dept", request.getParameter("txt_dept"));
        request.setAttribute("Dob", request.getParameter("txt_dob"));
        request.setAttribute("Gpa", request.getParameter("txt_gpa"));
        request.getRequestDispatcher("Views/SortData.jsp").forward(request, response);
        /* String sortField = request.getParameter("txt_sortfield");
        int direct = Integer.parseInt(request.getParameter("txt" + sortField));
        Collections.sort(dao.getStd(), new Comparator<Student>() {
        @Override
        public int compare (Student o1, Student o2) {
            switch(sortField) {
            case "Id":
                return Integer.compare(o1.getId(), o2.getId())* direct;
            case "Name":
                return o1.getName().compareTo(o2.getName())* direct;
            case "Dept":
                return o1.getDepartId().compareTo(o2.getDepartId())* direct;
            case "Gpa":
                return Float.compare(o1.getGpa(), o2.getGpa())* direct;
            case "Dob":
                int kq = 0;
                if (o1.getDob() ==null && o2.getDob() != null) kq = -1;
                else if (o1.getDob() !=null && o2.getDob() == null) kq = 1;
                else if (o1.getDob() ==null && o2.getDob() == null) kq = 0;
                else kq = o1.getDob().compareTo(o2.getDob());
                return kq*direct;
                
}
            return 0; 
}
    });
        request.setAttribute("DB", dao);
        request.setAttribute("Id", request.getParameter("txt_id"));
        request.setAttribute("Name", request.getParameter("txt_name"));
        request.setAttribute("Gender", request.getParameter("txt_gender"));
        request.setAttribute("Dept", request.getParameter("txt_dept"));
        request.setAttribute("Dob", request.getParameter("txt_dob"));
        request.setAttribute("Gpa", request.getParameter("txt_gpa"));    */
    } 

    /**
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
