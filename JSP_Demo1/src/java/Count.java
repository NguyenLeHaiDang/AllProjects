/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import Model.Operation;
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
public class Count extends HttpServlet {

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
            out.println("<title>Servlet Count</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Count at " + request.getContextPath() + "</h1>");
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
    public boolean isPrime(int n){
        if (n<2) return false;
        for (int i = 2; i <= n/2; i++) {
            if (n%i==0) return false;
        }
        return true;
    }
    public  boolean  isExist(Operation o, List<Operation> list){
        for (Operation op : list) {
            if (op.getNum1().equals(o.getNum1()) 
                && op.getNum2().equals(o.getNum2())  
                    && op.getOp().equals(o.getOp()) )                    
                  return true;
        }
        return false;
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
        String nstr1=request.getParameter("num1");
        String nstr2=request.getParameter("num2");
        String op=request.getParameter("Op");
        request.setAttribute("Op", op);
       request.setAttribute("num1", nstr1);
       request.setAttribute("num2", nstr2);
        List<Operation> list;
        list= (List<Operation>)getServletContext().getAttribute("list");
        if (list==null){
            list=new ArrayList<>();
        }
        
        if (op==null){
            request.setAttribute("err","Chon mot phep toan truoc");
            request.getRequestDispatcher("index.jsp").forward(request, response);

        }
        int num1=0,num2=0;
        String result="";
        String opstr="";
        try{
            num1=Integer.parseInt(nstr1);
            num2=Integer.parseInt(nstr2);
            
            if (op.equalsIgnoreCase("add")){
                opstr="+";
                result=""+(num1+num2);
            }else if (op.equalsIgnoreCase("sub")){
                opstr="-";
                result=""+(num1-num2);
            }else if (op.equalsIgnoreCase("mul")){
                opstr="*";
                result=""+(num1*num2);
            }else {
                if (num2==0){
                     request.setAttribute("err","Mau so phai khac 0");
                }else{
                    result=""+(num1*1.0/num2);
                    opstr="/";
                }
                 
            }
            
            request.setAttribute("result",result);
            Operation o = new Operation(nstr1, nstr2, opstr, result);
            if (!isExist(o, list))
            list.add(o);
        }catch(NumberFormatException e){
            request.setAttribute("err","Ban phai nhap 2 so nguyen");
        }
       
       getServletContext().setAttribute("list", list);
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
