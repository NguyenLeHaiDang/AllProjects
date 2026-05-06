<%-- 
    Document   : Login
    Created on : Oct 23, 2025, 11:11:08 AM
    Author     : ADMIN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>${Err}</h1>
        <form action="Login" method="post">
            Username: <input type="text" name="user"/> <br>
            Password: <input type="password" name="pass"/> <br>
            Role: <input type="number" name="role"/> <br>
            <input type="submit" value="Log In"/>
        </form>
    </body>
</html>
