<%@page import="java.sql.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>View Employees</title>
    </head>
    <body>
        <h1>Employees List</h1>
        <table border="1" cellpadding="5" cellspacing="0">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Salary</th>
                <th>Designation</th>
                <th>Edit</th>
            </tr>
            <%
                try {
                    Class.forName("org.apache.derby.jdbc.ClientDriver");
                    Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/emp", "app", "app");
                    Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery("SELECT * FROM staff");
                    while (rs.next()) {
            %>
            <tr>
                <td><%= rs.getInt("ID") %></td>
                <td><%= rs.getString("NAME") %></td>
                <td><%= rs.getInt("SALARY") %></td>
                <td><%= rs.getString("DESIGNATION") %></td>
                <td><a href="editForm.jsp">Edit</a></td>
            </tr>
            <%
                    }
                    rs.close();
                    stmt.close();
                    conn.close();
                } catch (Exception e) {
                    out.println("<tr><td colspan='5' style='color:red;'>Error: " + e.getMessage() + "</td></tr>");
                }
            %>
        </table>
        <br>
        <a href="empForm.jsp">Add New Employee</a> | <a href="index.html">Back to Home</a>
    </body>
</html>