/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controllers;

import Models.Student;
import dal.DAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.sql.Date;
import java.util.List;

/**
 *
 * @author KHANH
 */
public class Create extends HttpServlet {

    DAO dao;

    /**
     *
     */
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
            out.println("<title>Servlet Create</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Create at " + request.getContextPath() + "</h1>");
            out.println("<form action='Create' method='post'><br>"
                    + "ID: <input type='text' name='txtId' id = 'txt_id' required/><br>"
                    + "Name: <input type='text' name = 'txtName' id = 'txt_name' required/><br>"
                    + "Gender: <input type='checkbox' name='gender' value='Male' id='male'>Male<br>"
                    + "<input type='checkbox' name='gender' value='Female' id='female'>Female<br>"
                    + "Gender Radio: <br>" 
                    + "<input type='radio' name='radGender' value='Male' id='Male'>Male<br> " 
                    + "<input type='radio' name='radGender' value='Female' id='Female'>Female<br>" 
                    + "Gender Combobox: <br>" 
                    + "<select name='SelectGender' id='gender'>" 
                    + "<option value='Male'>Male</option>" 
                    + "<option value='Female'>Female</option>" 
                    + "</select><br>"
                    + "Department: <select name = 'departId' id='depart_Id'>"
                    + "            <option value='AI'>AI</option>"
                    + "            <option value='IA'>IA</option>"
                    + "            <option value='JP'>JP</option>"
                    + "            <option value='En'>En</option>"
                    + "            <option value='BA'>BA</option>"
                    + "            <option value='GD'>GD</option>"
                    + "            <option value='SE'>SE</option>"
                    + "            </select><br>"
                    + "DOB: <input type='date' name = 'dobId' id = 'dob_Id'/><br>"
                    + "GPA: <input type='text' name='gpaId' id = 'gpa_id' required/><br>"
                    + "     <input type='submit' value='Create' id='btnCreate'/>"
                    + "        </form>");
            dao.loadDB1();
            String tbl = "<table>";
            int index = 0;
            for (Student s : dao.getStd()) {
                tbl += "<tr>";
                tbl += "<td id = 'td_" + index + "_id'>" + s.getId() + "</td>";
                tbl += "<td id = 'td_" + index + "_name'>" + s.getName() + "</td>";
                tbl += "<td id = 'td_" + index + "_gender'>" + (s.isGender() == true ? "Male" : "Female") + "</td>";
                tbl += "<td id = 'td_" + index + "_departmentId'>" + s.getDepartId() + "</td>";
                tbl += "<td id = 'td_" + index + "_dob'>" + s.getDob() + "</td>";
                tbl += "<td id = 'td_" + index + "_gpa'>" + s.getGpa() + "</td>";
                tbl += "<td id = 'td_" + index + "_services'> <a href = 'Update?idstu="+s.getId()+"&namestu="+s.getName()+"&genderstu="+s.isGender()
                        +"&dobstu="+s.getDob()+"&gpastu="+s.getGpa()+"'>UPDATE</a> "
                        + "<a href = 'Delete?idstu="+s.getId()+"'>DEL</a></td>";
                index++;
                tbl += "</tr>";

            }
            tbl += "</table>";
            out.print(tbl + "<br>" + "<br>");
            //out.print(temp);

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
            String temp = request.getParameter("dobId");
            int id = Integer.parseInt(request.getParameter("txtId").trim());
            String name = request.getParameter("txtName");
            boolean gender = request.getParameter("genderId") == null ? true : false;
            String departId = request.getParameter("departId");
            Date dob = null;

            if (temp != null && !temp.isEmpty()) {
                dob = Date.valueOf(temp);
            }

            float gpa = Float.parseFloat(request.getParameter("gpaId"));

            boolean insert1 = true;
            for (Student s : dao.getStd()) {
                if (s.getId() == id) {
                    insert1 = false;
                    break;
                }
            }

            if (insert1) {
                dao.insert(id, name, gender, departId, dob, gpa);
            }

        } catch (Exception e) {
            request.getRequestDispatcher("LoadDB").forward(request, response);
        }

        processRequest(request, response);
        //request.getRequestDispatcher("LoadDB").forward(request, response);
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
