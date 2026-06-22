/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeeServlet;

/**
 * @author KattPadilla
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import empresa.database.com.DatabaseHelper;
import java.sql.*;

@WebServlet("/EmployeeServlet")
public class employeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            DatabaseHelper db = new DatabaseHelper();

            PreparedStatement pstmt = db.getConnection().prepareStatement("SELECT * FROM empleados;");
            ResultSet rs = pstmt.executeQuery();

            response.setContentType("text/html;charset=UTF-8");

            try (PrintWriter out = response.getWriter()) {

                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Lista de Empleados</title>");
                out.println("</head>");
                out.println("<body>");

                out.println("<h1>Lista de empleados</h1>");

                while (rs.next()) {
                    out.println("<h2>" + rs.getString("nombre") + "</h2>");
                    out.println("<p>Departamento: " + rs.getString("departamento") + "</p>");
                }

                out.println("</body>");
                out.println("</html>");
            }
            
            db.Close();

        } catch (SQLException ex) {
            System.getLogger(employeServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
