<%-- 
    Document   : Login
    Created on : Aug 15, 2025, 1:26:51 PM
    Author     : nvtha
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="login" method="Post">
            <table border="0">
                
                <tbody>
                    <tr>
                        <td>User name</td>
                        <td>
                            <input type="text" name="uname" value="${uname}" placeholder="Enter user name" />
                        </td>
                    </tr>
                    <tr>
                        <td>Password:</td>
                        <td>
                            <input type="password" name="password" value="${password}"  placeholder="Enter password"/>
                        </td>
                    </tr>
                </tbody>
                
            </table>
                        <input type="submit" value="Login" />
                        <div>${err}</div>
        </form>
    </body>
</html>
