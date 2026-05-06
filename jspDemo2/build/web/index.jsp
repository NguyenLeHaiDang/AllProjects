<%-- 
    Document   : index
    Created on : Aug 14, 2025, 1:33:19 PM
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
                        <td>Enter an integer n:</td>
                        <td>
                            <input type="text" name="num" value="${num}" />
                        </td>
                    </tr>
                    <tr>
                        <td>Options:</td>
                        <td>
                            <select name="opt">
                                <option ${opt.equals("Prime")?'selected':''}>Prime</option>
                                <option ${opt.equals("Perfect")?'selected':''}>Perfect</option>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td>Result:</td>
                        <td>
                            <input type="text" name="result" value="${result}" readonly="readonly" />
                        </td>
                    </tr>
                    <tr>
                        <td><input type="submit" value="Submit" /></td>
                        <td> ${err}</td>
                    </tr>
                </tbody>
            </table>

        </form>
                    <div style="margin-left: 50px;  ">
            <div>List of Results</div>  
            <table border="1">
                <thead>
                    <tr>
                        <th style="text-align: center">TT</th>
                        <th style="text-align: center">Number</th>
                        <th style="text-align: center">Option</th>
                        <th style="text-align: center">Result</th>

                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="x" varStatus="st" items="${list}">
                    <tr>
                        <td>${st.index+1}</td>
                        <td style="text-align: center;">${x.getNum()}</td>
                        <td>${x.getOpt()}</td>
                        <td>${x.getResult()}</td>
                         
                    </tr>
                </c:forEach>
                    
                     
                </tbody>
            </table>
        </div>  
    </body>
</html>
