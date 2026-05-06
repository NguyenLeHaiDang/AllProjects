<%-- 
    Document   : LoadDB_JSTL
    Created on : Oct 2, 2025, 10:50:41 AM
    Author     : HAIDANG-LAPTOP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <% int index=0; %>
        <h1>Student Information</h1>
        <table border="1">
            <c:forEach items="${DB.std}" var="st" varStatus="status">               
                    <c:set var="stU" value="${st}"/>
                <tr>
                    <!-- Using scriptlet
                    <td id='id_<%=index%>_id'>${st.id}</td>
                    <td id='id_<%=index%>_name'>${st.name}</td>
                    <td id='id_<%=index%>_gender'>${st.gender?"Male":"Female"}</td>
                    <td id='id_<%=index%>_depart'>${DB.getDepartment(st.departId)}</td>
                    <td id='id_<%=index%>_dob'>${st.dob}</td>
                    <td id='id_<%=index%>_gpa'>${st.gpa}</td> -->
                    <td id='id_${status.index}_id'>${st.id}</td>
                    <td id='id_${status.index}_name'>${st.name}</td>
                    <td id='id_${status.index}_gender'>${st.gender?"Male":"Female"}</td>
                    <td id='id_${status.index}_depart'>${DB.getDepartment(st.departId)}</td>
                    <td id='id_${status.index}_dob'>${st.dob}</td>
                    <td id='id_${status.index}_gpd'>${st.gpa}</td>
                    <td><a id = 'a_update_${st.id}' href ='LoadDB_JSTL?type=0&id=${st.id}'>Update</a></td>
                    <td><a id = 'a_delete_${st.id}' href ='LoadDB_JSTL?type=0&id=${st.id}'>Delete</a></td>
                </tr>
            </c:forEach>
        </table>
            <h2>Create Student</h2>
    <form action="LoadDB_JSTL" method="post">
        ID: <input type="text" name="txtId" id="txt_id" value = '${stU!=null?stU.id:""}' required/><br>
        Name: <input type="text" name="txtName" id="txt_name" value = '${stU!=null?stU.id:""}' required/><br>
        Gender Checkbox: <br>
                    <input type="checkbox" name="gender" value="Male" id="male">Male<br>
                    <input type="checkbox" name="gender" value="Female" id="female">Female<br>
        Gender Radio: <br>
                    <input type="radio" name="radGender" value="Male" id="Male">Male<br> 
                    <input type="radio" name="radGender" value="Female" id="Female">Female<br>
        Gender Combobox: <br>
                    <select name="SelectGender" id="gender">
                        <option value="Male">Male</option>
                        <option value="Female">Female</option>
                    </select><br>
                    Department Radio:<br>
                    <c:forEach items="${DB.dept}" var="de">
                        <input type="radio" name="departId" value="${de.depart}" id="${de.depart}">${de.depart}<br>
                    </c:forEach>
        Department:
        <select name="departId" id="depart_Id">
            <c:forEach items="${DB.dept}" var="de">
                <option value="${de.id}" ${stU!=null&&de.id.equals(stU.departId?"selected":"")}>${de.depart}</option>
            </c:forEach>
        </select><br>
        DOB: <input type="date" name="dobId" id="dob_Id" value='${stU!=null?stU.dob:""}'/><br>
        GPA: <input type="text" name="gpaId" id="gpa_id" value='${stU!=null?stU.gpa:""}' required/><br>
        <input type="submit" value="Add Student" id="btn_Add" name="btn_Add"/>
    </form>
    </body>
</html>
