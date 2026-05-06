<%-- 
    Document   : Hello
    Created on : Sep 29, 2025, 9:03:33 AM
    Author     : HAIDANG-LAPTOP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>PRJ302_IS1907</h1>
        scriptlet 
        <%=1+1 %><br>
        <%int a = 12; %><%= a%> <br>
        <%! final double PI = 3.1415;%> <br>
        <%@page import="java.util.*" %> <br>
        EL: 1+1 = ${1+1}<br>    
    </body>
</html>
