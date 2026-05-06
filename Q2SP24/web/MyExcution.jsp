<%-- 
    Document   : MyExcution
    Created on : Aug 14, 2025, 4:36:51 PM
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
                        <td>Enter an integer array:</td>
                        <td><input type="text" name="num" value="${num}" /></td>
                    </tr>
                    <tr>
                        <td>Choose an option:</td>
                        <td>
                            Odd<input type="radio" name="op" value="Odd"   ${op.equals("Odd")?'checked':''}   />
                            Even<input type="radio" name="op" value="even"   ${op.equals("even")?'checked':''}/>
                        </td>
                    </tr>
                      <tr>
                        <td>Result</td>
                        <td>
                            <input type="text" name="result" value="${result}" readonly="readonly" />
                        </td>
                    </tr>
                    <tr>
                        <td>
                            <input type="submit" value="SUM" />
                        </td>
                        <td>
                            ${err}
                        </td>
                    </tr>
                </tbody>
            </table>

        </form>
                        <p></p>  
                        
                        List of Excutions
                        <table border="1">
                            <thead>
                                <tr><th>TT</th>
                                    <th>Array</th>
                                    <th>Option</th>
                                    <th>Result</th>
                                </tr>
                            </thead>
                            <tbody>                             
                        <c:forEach var="x" items="${list}" varStatus="st">
                                 <tr>
                                    <td>${st.index+1}</td>
                                    <td>${x.getArr()}</td>
                                    <td>${x.getOp()}</td>
                                    <td>${x.getResult()}</td>                                     
                                </tr>
                        </c:forEach>                              
                                
                            </tbody>
                        </table>

    </body>
</html>
