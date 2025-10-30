import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String empId = request.getParameter("emp_id");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/webapp", "root", "yourpassword");

            Statement st = con.createStatement();
            String query = "SELECT * FROM employee";
            if (empId != null && !empId.isEmpty()) {
                query += " WHERE emp_id=" + empId;
            }

            ResultSet rs = st.executeQuery(query);

            out.println("<h2>Employee Records</h2>");
            out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Department</th><th>Salary</th></tr>");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getInt(1) + "</td><td>" +
                            rs.getString(2) + "</td><td>" +
                            rs.getString(3) + "</td><td>" +
                            rs.getDouble(4) + "</td></tr>");
            }
            out.println("</table>");

            con.close();
        } catch (Exception e) {
            out.println(e);
        }
    }
}
