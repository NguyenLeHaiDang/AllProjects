/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author nvtha
 */
public class Execute extends HttpServlet {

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
            out.println("<title>Servlet Execute</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Execute at " + request.getContextPath() + "</h1>");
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
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String xstr = request.getParameter("x");
        String ystr = request.getParameter("y");
        String op = request.getParameter("op");
        String result="";
        if (op == null) {
            response.sendRedirect("index.html");
        } else {
            int xnum = Integer.parseInt(xstr);
            int ynum = Integer.parseInt(ystr);
            if (op.equalsIgnoreCase("add")){
                result=""+(xnum+ynum);
            }else   if (op.equalsIgnoreCase("sub")){
                result=""+(xnum-ynum);
            }else   if (op.equalsIgnoreCase("mul")){
                result=""+(xnum*ynum);
            }else{
                if (ynum==0){
                    out.print("y must not be 0");
                    return;
                }else{
                    result=xnum*1.0/ynum+"";
                }
            }
        }
        out.print("Result = "+result);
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
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String xstr = request.getParameter("x");
        String ystr = request.getParameter("y");
        String op = request.getParameter("op");

        try {

            int xnum = Integer.parseInt(xstr);
            int ynum = Integer.parseInt(ystr);
            int sum = xnum + ynum;
            out.print("<h1>sum = " + sum + "</h1>");
        } catch (NumberFormatException e) {

            out.print("<h1>Input not correct!!!!!</h1>");
        }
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
