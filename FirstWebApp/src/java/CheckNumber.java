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
public class CheckNumber extends HttpServlet {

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
            out.println("<title>Servlet CheckNumber</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CheckNumber at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
 
    
    public  boolean isPrime(int n){
        if (n<2) return false;
        for (int i = 2; i <= n/2; i++) {
            if (n%i==0) return false;
            
        }
        return true;
    }
    public  boolean  isPerfect(int n){
        
        return true;
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //viet code o doget
        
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
        String nstr= request.getParameter("num");
        String op=request.getParameter("op");
        PrintWriter out = response.getWriter();
        try{
            int num=Integer.parseInt(nstr);
            if (op.equalsIgnoreCase("prime")){
                out.print("List of Prime numbers:");
                for (int i = 2; i <= num; i++) {
                if (isPrime(i)){
                    out.print(" "+i);
                }
            }
            }else{
                out.print("List of Perfect numbers:");
                for (int i = 2; i <= num; i++) {
                if (isPerfect(i)){
                    out.print(" "+i);
                }
            }
            }
            
            
        }catch (NumberFormatException e){
            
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
