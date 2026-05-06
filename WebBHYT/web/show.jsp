<%-- 
    Document   : show
    Created on : Aug 19, 2025, 1:42:06 PM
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
        <table border="1">
            <thead>
            <th>STT</th>
            <th>ID</th>
            <th>Name</th>
            </thead>
            <c:forEach var="u" items="${list}" varStatus="ind" >
                <tr>
                    <td>
                        ${ind.index+1}
                    </td>
                    <td>${u.getId()}</td>
                    <td>${u.getName()}</td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
