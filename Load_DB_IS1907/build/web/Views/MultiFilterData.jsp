<%-- 
    Document   : MultiFilterData
    Created on : Oct 9, 2025, 11:02:19 AM
    Author     : ADMIN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Student Information</h1>
        <form action='MultiFilterData' method="post" id='frmMultiFilter'>
            Gender Combobox:
            <select name='cbbFilterGender' onchange='mySubmit()'>
                <option value="Male" ${Gender.equals("Male")?"selected":""}>Male</option>
                <option value="Female" ${Gender.equals("Female")?"selected":""}>Female</option>
            </select><br>
            Gender Radio: <br>
                <input type='radio' name='radGender' value='Male' ${Gender.equals("Male") ? "checked" : ""}> Male<br>
                <input type='radio' name='radGender' value='Female' ${Gender.equals("Female") ? "checked" : ""}> Female<br>
            <input type='checkbox' name='chkDept' value='all' ${depart.contains("all")?"checked":""} onclick='mySubmit()'/>All<br>
            Department Filter: <br>
            <c:forEach items="${DB.dept}" var="de">
                <input type='checkbox' name='chkDept' value='${de.id}' ${depart.contains(de.id)?"checked":""} onclick='mySubmit()'/>${de.depart} <br>
            </c:forEach>
            Conditions:
            <select name="condition" id="condition_Id" onchange='mySubmit()'>
                <option value="and" ${Condition.equals("and")?"selected":""}>AND</option>
                <option value="or" ${Condition.equals("or")?"selected":""}>OR</option>
            </select><br>
                <input type='submit' name='btnMultiFilter' value='Filter' onclick="mySubmit()"/> <br>
        </form>
        <table>
            
            <c:forEach items="${DB.std}" var="s" varStatus="st">
                <c:if test = '${depart.contains("all") || depart.contains(s.departId)}'>
                <tr>
                    <td>${s.id}</td>
                    <td>${s.name}</td>
                    <td>${s.gender}</td>
                    <td>${s.departId}</td>
                    <td>${s.dob}</td>
                    <td>${s.gpa}</td>
                </tr>
                </c:if>
            </c:forEach>
        </table>
    </body>
</html>
