import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String rollNo = request.getParameter("roll_no");
        String name = request.getParameter("student_name");
        String status = request.getParameter("status");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/webapp", "root", "yourpassword");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendance (roll_no, student_name, status) VALUES (?, ?, ?)");
            ps.setString(1, rollNo);
            ps.setString(2, name);
            ps.setString(3, status);

            int i = ps.executeUpdate();
            if (i > 0) {
                out.println("<h3>Attendance Submitted Successfully!</h3>");
            }

            con.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}
