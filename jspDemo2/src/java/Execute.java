/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import Model.LisOfNum;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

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
        processRequest(request, response);
    }

     public  boolean isPrime(int n){
         if (n<2) return false;
         for (int i = 2; i <= n/2; i++) {
             if (n%i==0) return false;
         }
         return true;
     }
     public boolean isPerfect(int n){
         int cnt=0;
         for (int i = 1; i <= n/2; i++) {
             if (n%i==0) cnt+=i;
         }
         return cnt==n;
     }
     public boolean isExists(LisOfNum l, List<LisOfNum> list){
         for (LisOfNum i : list) {
             if (i.getNum().equals(l.getNum()) 
                     && i.getOpt().equals(l.getOpt()) )
                 return true;
         }
         return false;
     }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //processRequest(request, response);
    String numstr = request.getParameter("num");
    String opt = request.getParameter("opt");
    
        request.setAttribute("num",numstr);
        request.setAttribute("opt",opt);
    List<LisOfNum> list =(List<LisOfNum> ) getServletContext().getAttribute("list");
    if (list==null){
        list= new ArrayList<>();
    }
    String result="";
    int n=0;
        try {
            n=Integer.parseInt(numstr);
            if (opt.equalsIgnoreCase("Prime")){
                for (int i = 2; i <= n; i++) {
                    if (isPrime(i)){
                        result+=i+", ";
                    }
                }
                
            }else{
                for (int i = 1; i <= n; i++) {
                    if (isPerfect(i)){
                        result+=i+", ";
                    }
                }
            }
            
            LisOfNum obj = new LisOfNum(numstr, opt, result);
                if (!isExists(obj, list)){
                    list.add(obj);
                }
                
        } catch (NumberFormatException e) {
            request.setAttribute("err","Input wrong!!!!!");
        }
        getServletContext().setAttribute("list", list);
        request.setAttribute("result",result);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    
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
