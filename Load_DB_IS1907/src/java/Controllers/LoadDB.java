/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controllers;

import dal.DAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import Models.*;

/**
 *
 * @author ADMIN
 */
public class LoadDB extends HttpServlet {
    DAO dao;
    public void init() throws ServletException {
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
        DAO dao = new DAO();
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoadDB</title>");
            out.println("<style>"
                    + "table, th, td {"
                    + "  border: 1px solid white;"
                    + "  border-collapse: collapse;"
                    + "}"
                    + "th, td {"
                    + "  background-color: #96D4D4;"
                    + "}"
                    + "</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LoadDB at " + request.getContextPath() + "</h1>");
            dao.loadDB1();
            dao.loadDB2();
            out.println("<form method='post' action='LoadDB'>"
                    + "<input type='submit' value='go to create/delete student page'/>"
                    + "</form>");
            String tbl = "<table>";
            int index = 0;
            for (Student s : dao.getStd()) {
                tbl += "<tr>";
                tbl += "<td id = 'td_" + index + "_id'>" + s.getId() + "</td>";
                tbl += "<td id = 'td_" + index + "_name'>" + s.getName() + "</td>";
                tbl += "<td id = 'td_" + index + "_gender'>" + (s.isGender() == true  ? "Male":"Female") + "</td>";
                tbl += "<td id = 'td_" + index + "_departmentId'>" + s.getDepartId() + "</td>";
                tbl += "<td id = 'td_" + index + "_dob'>" + s.getDob() + "</td>";
                tbl += "<td id = 'td_" + index + "_gpa'>" + s.getGpa() + "</td>";
                index++;
                tbl += "</tr>";
            }
            tbl += "</table>";
            out.print(tbl + "<br>" + "<br>");          
            index = 0;
            tbl = "<table>";
            for (Department d : dao.getDept()) {
                tbl += "<tr>";
                tbl += "<td id = 'td_" + index + "_id'> " + d.getId() + "</td>";
                tbl += "<td id = 'td_" + index + "_department'> " + d.getDepart()+ "</td>";
                index++;
                tbl += "</tr>";        
            }
            tbl += "</table>";
            out.print(tbl);  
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
        //processRequest(request, response);
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<form action='Create' method='post'>\n"
                    + "ID: <input type='text' name='txtId' id = 'txt_id' required/><br>"
                    + "Name: <input type='text' name = 'txtName' id = 'txt_name' required/><br>"
                    + "Gender Radio: <br> "
                    + "<input type='radio' name='txtGender' value='Male' id='Male'>Male<br> "
                    + "<input type='radio' name='txtGender' value='Female' id='Female'>Female<br>"
                    + "Gender Combobox: <br>"
                    + "<select name='txtGender' id='gender'>"
                    + "    <option value='Male'>Male</option>"
                    + "    <option value='Female'>Female</option>"
                    + "    <option value='Other'>Other</option>"
                    + "</select><br>"
                    + "Department:<br>"
                    + "<input type='radio' name='departId' value='AI' id='AI'>AI<br>"
                    + "<input type='radio' name='departId' value='IA' id='IA'>IA<br>"
                    + "<input type='radio' name='departId' value='JP' id='JP'>JP<br>"
                    + "<input type='radio' name='departId' value='En' id='En'>En<br>"
                    + "<input type='radio' name='departId' value='BA' id='BA'>BA<br>"
                    + "<input type='radio' name='departId' value='GD' id='GD'>GD<br>"
                    + "<input type='radio' name='departId' value='SE' id='SE'>SE<br>"
                    + "DOB: <input type='date' name = 'dobId' id = 'dob_Id'/><br>"
                    + "GPA: <input type='text' name='gpaId' id = 'gpa_id' required/><br>"
                    + "<input type='submit' value='Create' id='btnCreate'/>"
                    + "</form>");
            dao.loadDB1();
            dao.loadDB2();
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
                tbl += "<td> <a href = 'Update?id="+s.getId()+"&name="+s.getName()+"&gender="+s.isGender()
                        +"&dob="+s.getDob()+"&gpa="+s.getGpa()+"'>Update</a> "
                        + "<a href = 'Delete?idstu="+s.getId()+"'>Delete</a></td>";
                index++;
                tbl += "</tr>";

            }
            tbl += "</table>";
            out.print(tbl + "<br>" + "<br>");
            out.println("</html>");
            boolean c = false;
            try {
                int id = 0;
                id = Integer.parseInt(request.getParameter("id"));
                Student student = new Student();
                for (Student s : dao.getStd()) {
                    if (id == s.getId()) {
                        c = true;
                        break;
                    }
                }
                if (c) {
                    out.println("Do you delete this student?");
                    out.print("<form action='Delete' method='get'>"
                            + "<input type='hidden' name='delete' value='delete'>"
                            + "<button type='submit'>Delete</button>"
                            + "</form>");
                    out.println("<button><a href = 'LoadDB'>Cancel</a></button>");
                }else{
                    out.println("Not Find");
                    out.println("<a href = 'LoadDB'>Back</a>");
                }
                
            } catch (Exception e) {
                out.println("Error");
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
