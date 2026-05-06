<%-- 
    Document   : FilterData
    Created on : Oct 6, 2025, 9:19:57 AM
    Author     : ADMIN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <script src='js/myScript.js'></script>
    </head>
    <body>
        <h1>Student Information</h1>
        <p> Filter Department and/or Gender </p>
        <form action='FilterData' method="post" id='frmFilter'>
            Gender Combobox:
            <select name='cbbFilterGender' onchange='myFun()'>
                <option value="Male" ${Gender.equals("Male")?"selected":""}>Male</option>
                <option value="Female" ${Gender.equals("Female")?"selected":""}>Female</option>
            </select><br>
            Department Radio:
            <input type='radio' name='rdbFilterDept' value ='all' ${Filter.equals("all")?"checked":""} onclick='myFun()'> All<br>
            <c:forEach items="${DB.dept}" var="de">
                <input type='radio' name='rdbFilterDept' value ='${de.id}' ${Filter.equals(de.id)?"checked":""} onclick='myFun()'> ${de.depart}<br>
            </c:forEach>
            Department Combobox:
            <select name='cbbFilterDept' id="depart_Id" onchange='myFun()'>
                <option value='all' ${Filter.equals("all")?"selected":""}>All</option>
            <c:forEach items="${DB.dept}" var="de">
                <option value="${de.id}" ${Filter.equals(de.id)?"selected":""}>${de.depart}</option>
            </c:forEach>
            </select><br>
            Conditions:
            <select name='condition' onchange='myFun()'>
                <option value='and' ${Condition.equals("and")?"selected":""}>AND</option>
                <option value='or' ${Condition.equals("or")?"selected":""}>OR</option>
            </select><br>
                <input type='submit' name='btnFilter' value='Filter' hidden/>
        </form>
            <table>
                <c:forEach items="${DB.std}" var="s" varStatus="st">
            <c:if test="${Condition.equals('and') ? ((Filter.equals('all') || s.departId.equals(Filter)) && 
                         (Gender.equals('all') || (s.gender ? 'Male' : 'Female').equals(Gender))) : ((Filter.equals('all') || s.departId.equals(Filter)) ||
                         (Gender.equals('all') || (s.gender ? 'Male' : 'Female').equals(Gender))) }">
        <tr>
            <td id='td_${st.index}_id'>${s.id}</td>
            <td id='td_${st.index}_name'>${s.name}</td>
            <td id='td_${st.index}_gender'>${s.gender?"Male":"Female"}</td>
            <td id='td_${st.index}_departId'>${DB.getDepartment(s.departId)}</td>
            <td id='td_${st.index}_dob'>${s.dob}</td>
            <td id='td_${st.index}_gpa'>${s.gpa}</td>
        </tr>
        </c:if>
        </c:forEach>
            </table>
    </body>
</html>
