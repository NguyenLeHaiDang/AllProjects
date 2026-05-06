<%-- 
    Document   : index
    Created on : Sep 22, 2025, 9:27:57 AM
    Author     : HAIDANG-LAPTOP
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Form</title>
</head>
<body>
    <h2>Employee Form</h2>
    <form action="EmployeeServlet" method="post">
        <label for="id">ID:</label>
        <input type="text" name="id"  required><br><br>

        <label for="name">Name:</label>
        <input type="text" name="name" id="name" required><br><br>

        <label>Gender:</label>
        <input type="radio" name="gender" value="Male" required> Male
        <input type="radio" name="gender" value="Female"> Female
        <br><br>

        <label for="department">Department:</label>
        <select name="department" id="department">
            <option value="IT">IT</option>
            <option value="HR">HR</option>
            <option value="Finance">Finance</option>
            <option value="Marketing">Marketing</option>
        </select>
        <br><br>

        <label for="date">Date of Birth:</label>
        <input type="date" name="date" id="date" required><br><br>

        <label for="gpa">GPA:</label>
        <input type="number" name="gpa" id="gpa" step="0.01" min="0" max="4" required><br><br>

        <input type="submit" value="Submit">
    </form>
</body>
</html>

