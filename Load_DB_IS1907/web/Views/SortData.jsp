<%-- 
    Document   : SortData
    Created on : Oct 13, 2025, 7:56:25 AM
    Author     : ADMIN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <script>
            function mySubmit(x) {
                var obj = document.getElementById("txt" + x);
                obj.value = parseInt(obj.value)*(-1);
                document.getElementById("txtSortField").value = x;
                document.getElementById("frmSort").submit();
            }
        </script>
    </head>
    <body>
        <h1>Student Information</h1>
        <form action='SortData' method="post" id='frmSort'>
            <input type='text' name='txtId' id='txt_id' value='${Id!=null?Id:1}'>
            <input type='text' name='txtName' id='txt_name' value='${Name!=null?Name:1}'>
            <input type='text' name='txtGender' id='txt_gender' value='${Gender!=null?Gender:1}'>
            <input type='text' name='txtDept' id='txt_dept' value='${Dept!=null?Dept:1}'>
            <input type='text' name='txtDob' id='txt_dob' value='${Dob!=null?Dob:1}'>
            <input type='text' name='txtGpa' id='txt_gpa' value='${Gpa!=null?Gpa:1}'>
            <input type="submit" value="Sort Students">
            <!-- <input type='text' name='txtSortField' id='txt_sortfield'> -->
        </form>
        <table>
            <thead>
                <tr>
                    <th onclick='mySubmit("Id")'>ID</th>
                    <th onclick='mySubmit("Name")'>Name</th>
                    <th onclick='mySubmit("Gender")'>Gender</th>
                    <th onclick='mySubmit("Dept")'>Department</th>
                    <th onclick='mySubmit("Dob")'>DOB</th>
                    <th onclick='mySubmit("Gpa")'>GPA</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${DB.std}" var='s' varStatus="st">
                <tr>
                    <td id='td_${st.index}_id'>${s.id}</td>
                    <td id='td_${st.index}_name'>${s.name}</td>
                    <td id='td_${st.index}_gender'>${s.gender?"Male":"Female"}</td>
                    <td id='td_${st.index}_departId'>${DB.getDepartment(s.departId)}</td>
                    <td id='td_${st.index}_dob'>${s.dob}</td>
                    <td id='td_${st.index}_gpd'>${s.gpa}</td>
                </tr>
                </c:forEach>
            </tbody>
        </table>

    </body>
</html>
