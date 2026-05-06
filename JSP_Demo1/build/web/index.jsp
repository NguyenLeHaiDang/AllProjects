<%-- 
    Document   : index
    Created on : Aug 13, 2025, 3:11:19 PM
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
        
        <form action="count" method="POST">
            <table border="0">
                 
                <tbody>
                    <tr>
                        <td>Enter an integer n1:</td>
                        <td><input type="text" name="num1" value="${num1}" /></td>
                        
                    </tr>
                    <tr>
                        <td>Enter an integer n2:</td>
                        <td><input type="text" name="num2" value="${num2}" /></td>
                        
                    </tr>
                    <tr>
                        <td colspan="2">
                            
                            <input type="radio" name="Op" value="Add" ${Op.equals('Add')?'checked':''} />Add
                            <input type="radio" name="Op" value="Sub" ${Op.equals('Sub')?'checked':''}/>Sub
                            <input type="radio" name="Op" value="Mul" ${Op.equals('Mul')?'checked':''}/>Mul
                            <input type="radio" name="Op" value="Div" ${Op.equals('Div')?'checked':''}/>Div
                        </td>
                    </tr>
                    <tr>
                        <td>Result:</td>
                        <td>
                            <input type="text" name="result" value="${result}" readonly="readonly" />
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <input type="reset" value="RESET" />
                            <input type="submit" value="Exe" />
                        </td>
                        <td>${err}</td>
                    </tr>
                </tbody>
            </table>

        </form>
                    
                    <h2>List of Operations</h2>   
                    <input type="submit" value="Clear list" />
                    <table border="1">
                        <thead>
                            <tr>
                                <th  style="text-align:  center; background-color: bisque;">TT</th>
                                <th  style="text-align:  center; background-color: bisque;">Num1</th>
                                <th  style="text-align:  center; background-color: bisque;">Num2</th>
                                <th  style="text-align:  center; background-color: bisque;">Operation</th>
                                <th  style="text-align:  center; background-color: bisque;">Result</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${list}" var="x" varStatus="ind" >
                            <tr>
                                <td style="text-align:  center;">${ind.index+1}</td>
                                <td style="text-align:  center;">${x.getNum1()}</td>
                                <td style="text-align:  center;">${x.getNum2()}</td>
                                <td style="text-align:  center;">${x.getOp()}</td>
                                <td style="text-align:  center;">${x.getResult()}</td>
                            </tr>
                             </c:forEach>
                        </tbody>
                    </table>

                    
    </body>
</html>
