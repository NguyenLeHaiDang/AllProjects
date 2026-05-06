<%-- 
    Document   : show
    Created on : Aug 19, 2025, 5:11:51 PM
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
        <form action="load" method="POST">
            List of Subjects:

            <select name="listOfSubject" onchange="return this.form.submit()">
                <option value="all" >All subjects</option>
                <c:forEach var="i" items="${sessionScope.list}" varStatus="ind">
                    <option value="${i.getId()}"  ${i.getId()==subId?'selected':''} >
                        ${i.getName()}
                    </option>
                </c:forEach>
            </select>



        </form>

        List of Instructors:
        <table border="1">
            <thead>
                <tr>
                    <th>Code</th>
                    <th>Name</th>
                    <th>DOB</th>
                    <th>Gender</th>
                    <th>Subject</th>
                    <th>Select</th>
                    <th>Delete</th>
                </tr>
            </thead>
            <tbody>

                <c:forEach var="item" items="${sessionScope.listOfIns}">
                    <tr>    
                        <td id="td_code_${item.getId()}">${item.getId()}</td>
                        <td id="td_name_${item.getId()}" >${item.getName()}</td>
                        <td id="td_dob_${item.getId()}">${item.getDob()}</td>
                        <td id="td_gender_${item.getId()}">${item.isGender()==true?'Male':'Female'}</td>
                        <td id="td_subject_${item.getId()}">${item.getSubject().getName()}</td>
                        <td id="td_select_${item.getId()}">
                            <a href="load?insId=${item.getId()}">Select</a>
                        </td>
                        <td id="td_delete_${item.getId()}">
                            <a href="delete?insId=${item.getId()}&subId=${subId}">Delete</a>
                        </td>
                        <!--<td id="td_select_${item.getId()}">${item.getSubject().getName()}</td>-->

                    </tr>
                </c:forEach>
            </tbody>
        </table>

        Detail informations:
        <form action="update" method="POST">

            <table border="0">

                <tbody>
                    <tr>
                        <td>Code</td>
                        <td>
                            <input type="text" name="code" value="${ins.getId()}" />
                        </td>
                        <td>Name:</td>
                        <td>
                            <input type="text" name="name" value="${ins.getName()}" />
                        </td>
                    </tr>
                    <tr>
                        <td>Date of birth:</td>
                        <td>
                            <input type="text" name="dob" value="${ins.getDob()}" />
                        </td>
                        <td>Gender</td>
                        <td>Male <input type="radio" name="gender" value="Male" ${ins.isGender()==true?'checked':''}/>
                            Female <input type="radio" name="gender" value="Female" ${ins.isGender()==false?'checked':''} />
                        </td>
                    </tr>
                </tbody>
            </table>
                        <input type="hidden" name="subId" value="${ins.getSubject().getId()}" />
                        <input type="hidden" name="subName" value="${ins.getSubject().getName()}" />
            <input type="submit" value="Update Instructor" />
        </form>
    </body>
</html>
