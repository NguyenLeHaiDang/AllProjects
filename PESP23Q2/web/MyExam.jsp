<%-- 
    Document   : MyExam.jsp
    Created on : Aug 15, 2025, 3:32:32 PM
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
        <form action="exe" method="POST">
            <table border="0">

                <tbody>
                    <tr>
                        <td>Code</td>
                        <td>
                            <input type="text" name="code" value="${code}" />
                        </td>
                    </tr>
                    <tr>
                        <td>Name:</td>
                        <td>
                            <input type="text" name="name" value="${name}" />
                        </td>
                    </tr>
                    <tr>
                        <td>Position:</td>
                        <td>
                            <select name="position">
                                <option></option>
                                <option ${position.equals("Pos1")?'selected':''}>Pos1</option>
                                <option ${position.equals("Pos2")?'selected':''}>Pos2</option>
                                <option ${position.equals("Pos3")?'selected':''}>Pos3</option>
                                <option ${position.equals("Pos4")?'selected':''}>Pos4</option>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td>Salary:</td>
                        <td>
                            <input type="text" name="salary" value="${salary    }" />
                        </td>
                    </tr>
                    <tr>
                        <td></td>
                        <td>
                            <input type="submit" value="CREATE" />
                            <div>${err}</div>
                        </td>
                    </tr>
                </tbody>
            </table>

        </form>

        <p>
            List of Players
        <table border="1">
            <thead>
                <tr>
                    <th>Code</th>
                    <th>Name</th>
                    <th>Position</th>
                    <th>Salary</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${sessionScope.list}">
                    <tr>
                        <td>${p.getCode()}</td>
                        <td>${p.getName()}</td>
                        <td>${p.getPosition()}</td>
                        <td>${p.getSalary()}</td>
                        
                    </tr>
                </c:forEach>
            </tbody>
        </table>

    </p>

</body>
</html>
