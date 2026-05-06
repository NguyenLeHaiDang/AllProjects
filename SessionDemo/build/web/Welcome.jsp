<%-- 
    Document   : Welcome
    Created on : Aug 15, 2025, 1:37:48 PM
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
        <h1>Hello ${sessionScope.uname} </h1>
        <input type="button" value="Refesh" />
        <c:if test="${sessionScope.uname!= null}" >
            <p>Noi dung duoc xem</p>
            
            
        </c:if>
    </body>
</html>
