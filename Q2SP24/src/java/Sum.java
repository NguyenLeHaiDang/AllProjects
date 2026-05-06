/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import Model.ArrrOfResult;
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
public class Sum extends HttpServlet {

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
            out.println("<title>Servlet Sum</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Sum at " + request.getContextPath() + "</h1>");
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

    public  boolean isExist(ArrrOfResult obj,List<ArrrOfResult> list){
        for (ArrrOfResult o : list) {
            if (o.getArr().equals(obj.getArr())
                    &&o.getOp().equals(obj.getOp()) )
                return true;
        }
        return false;
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nStr = request.getParameter("num");
        String op = request.getParameter("op");
        request.setAttribute("num",nStr);
        request.setAttribute("op",op);
        String result="";
        List<ArrrOfResult> list =(List<ArrrOfResult>) getServletContext().getAttribute("list");
        if (list==null){
            list= new ArrayList<>();
        }
        int sum=0;
        String[] arrstr=nStr.split("[,\\s]");
        int n;
        if (op==null){
            request.setAttribute("err","Choose an option first");
                    request.getRequestDispatcher("MyExcution.jsp").forward(request, response);

        }
        try {
            
            if (op.equalsIgnoreCase("Odd")){
                for (String s : arrstr) {
                    n=Integer.parseInt(s);
                    if (n%2!=0){
                        sum+=n;
                    }
                }
            }else{//even
                for (String s : arrstr) {
                    n=Integer.parseInt(s);
                    if (n%2==0){
                        sum+=n;
                    }
                }
            }
            ArrrOfResult obj = new ArrrOfResult(nStr, op, sum+"");
            if (!isExist(obj, list)){
                list.add(obj);
            }else{
                request.setAttribute("err","Excution Existed!!!");
            }
            request.setAttribute("result",sum);
            
        } catch (NumberFormatException e) {
            request.setAttribute("err","Err");
        }
        
        getServletContext().setAttribute("list", list);
        request.getRequestDispatcher("MyExcution.jsp").forward(request, response);
        
        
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
