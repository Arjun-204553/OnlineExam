package com.exam;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        try (Connection con = DBUtil.getConnection()) {
            if ("register".equals(action)) {
                String name = req.getParameter("name");
                try (PreparedStatement ps = con.prepareStatement("INSERT INTO students(name,email,password) VALUES(?,?,?)")) {
                    ps.setString(1, name); ps.setString(2, email); ps.setString(3, password);
                    ps.executeUpdate();
                }
                req.setAttribute("message", "Registration successful. Please log in.");
                req.getRequestDispatcher("student-login.jsp").forward(req, res);
            } else {
                try (PreparedStatement ps = con.prepareStatement("SELECT id,name FROM students WHERE email=? AND password=?")) {
                    ps.setString(1, email); ps.setString(2, password);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        HttpSession session = req.getSession();
                        session.setAttribute("studentId", rs.getInt("id"));
                        session.setAttribute("studentName", rs.getString("name"));
                        res.sendRedirect("exam");
                    } else {
                        req.setAttribute("error", "Invalid email or password.");
                        req.getRequestDispatcher("student-login.jsp").forward(req, res);
                    }
                }
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            req.setAttribute("error", "This email is already registered.");
            req.getRequestDispatcher("register.jsp").forward(req, res);
        } catch (Exception e) { throw new ServletException(e); }
    }
}
