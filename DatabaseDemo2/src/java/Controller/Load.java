/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.InstructorDAO;
import DAO.SubjectDAO;
import Model.Instructor;
import Model.Subject;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

/**
 *
 * @author nvtha
 */
public class Load extends HttpServlet {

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
            out.println("<title>Servlet Load</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Load at " + request.getContextPath() + "</h1>");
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
        HttpSession ses = request.getSession();
        String insId = request.getParameter("insId");
        
        List<Subject> list = (List<Subject>) ses.getAttribute("list");
        if (list == null) {
            list = new SubjectDAO().getAllSubject();
        }
        ses.setAttribute("list", list);
        List<Instructor> listOfIns = new InstructorDAO().getAllInstructor();
        
        if (insId != null) {
            System.out.println("get Ins");
            for (Instructor i : listOfIns) {
                if (i.getId().equals(insId)) {
                    request.setAttribute("ins", i);
                    System.out.println(i.getId());
                }
            }
        }
        request.setAttribute("listOfIns", listOfIns);
        request.getRequestDispatcher("show.jsp").forward(request, response);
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
        String subId = request.getParameter("listOfSubject");

        request.setAttribute("subId", subId);
        HttpSession ses = request.getSession();

        List<Subject> list = (List<Subject>) ses.getAttribute("list");
        if (list == null) {
            list = new SubjectDAO().getAllSubject();
        }
        //List<Subject> list = new SubjectDAO().getAllSubject();
        ses.setAttribute("list", list);

        List<Instructor> listOfIns;
        if (subId.equalsIgnoreCase("all")) {
            listOfIns = new InstructorDAO().getAllInstructor();
        } else {
            listOfIns = new InstructorDAO().getAllInstructorbySubId(subId);
        }
         
        
        ses.setAttribute("listOfIns", listOfIns);
        request.getRequestDispatcher("show.jsp").forward(request, response);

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
