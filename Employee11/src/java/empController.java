import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import person.bean.Staff;

@WebServlet(urlPatterns = {"/emp.controller"})
public class empController extends HttpServlet {

    private final String DB_URL = "jdbc:derby://localhost:1527/emp";
    private final String DB_USER = "app";
    private final String DB_PASS = "app";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String name = request.getParameter("name");
        String salaryStr = request.getParameter("salary");
        String designation = request.getParameter("designation");

        try {
            int salary = (int) Double.parseDouble(salaryStr); // handles both 85000 and 35000.0
            Staff staff = new Staff(name, salary, designation);

            Class.forName("org.apache.derby.jdbc.ClientDriver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

                if ("add".equals(action)) {
                    String sql = "INSERT INTO staff (NAME, SALARY, DESIGNATION) VALUES (?, ?, ?)";
                    try (PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setString(1, staff.getName());
                        ps.setInt(2, staff.getSalary());
                        ps.setString(3, staff.getDesignation());
                        ps.executeUpdate();
                    }
                    request.setAttribute("message", "Employee " + staff.getName() + " added successfully.");

                } else if ("edit".equals(action)) {
                    int id = Integer.parseInt(request.getParameter("id"));
                    staff.setId(id);
                    String sql = "UPDATE staff SET NAME = ?, SALARY = ?, DESIGNATION = ? WHERE ID = ?";
                    try (PreparedStatement ps = conn.prepareStatement(sql)) {
                        ps.setString(1, staff.getName());
                        ps.setInt(2, staff.getSalary());
                        ps.setString(3, staff.getDesignation());
                        ps.setInt(4, staff.getId());
                        ps.executeUpdate();
                    }
                    request.setAttribute("message", "Employee ID " + staff.getId() + " updated successfully.");
                }
            }

            RequestDispatcher rd = request.getRequestDispatcher("/success.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            request.setAttribute("errorMessage", e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("/error.jsp");
            rd.forward(request, response);
        }
    }
}