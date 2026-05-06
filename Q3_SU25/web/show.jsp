<%-- 
    Document   : show.jsp
    Created on : Aug 21, 2025, 3:00:00 PM
    Author     : nvtha
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="show" method="POST">
            Customer name:
            <input id="txtName" type="text" name="name" value="${name}" />
            <input type="submit" value="Filter by name" id="btnFilter"/>
        </form>
            </br>
            List of Customers:
            <table border="1">
                <thead>
                    <tr>
                        <th>Code</th>
                        <th>Name</th>
                        <th>Date of birth</th>
                        <th>Gender</th>
                        <th>Address</th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>
                
                <c:forEach var="item" items="${sessionScope.listOfCus}">
                    <tr>
                        <td id="td_code_${item.getCode()}">${item.getCode()}</td>
                        <td id="td_name_${item.getCode()}" >${item.getName()}</td>
                        <td id="td_dob_${item.getCode()}">${item.getDob()}</td>
                        <td id="td_gender_${item.getCode()}">${item.isGender()==true?'Male':'Female'}</td>
                        <td id="td_address_${item.getCode()}">${item.getAddress()}</td>
                        <td id="td_delete_${item.getCode()}">
                            <a href="delete?code=${item.getCode()}" >Delete</a>
                        </td>

                    </tr>
                </c:forEach>
                </tbody>
            </table>

            
    </body>
</html>
