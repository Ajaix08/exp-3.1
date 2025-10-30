<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Attendance</title>
</head>
<body>
    <h2>Student Attendance Portal</h2>
    <form action="AttendanceServlet" method="post">
        Roll No: <input type="text" name="roll_no"><br><br>
        Student Name: <input type="text" name="student_name"><br><br>
        Status:
        <select name="status">
            <option value="Present">Present</option>
            <option value="Absent">Absent</option>
        </select><br><br>
        <input type="submit" value="Submit">
    </form>
</body>
</html>
