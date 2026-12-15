package com.exam;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/questions")
public class AdminServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (req.getSession().getAttribute("admin") == null) { res.sendRedirect("admin-login.jsp"); return; }
        String action = req.getParameter("action");
        try (Connection con = DBUtil.getConnection()) {
            if ("add".equals(action)) {
                String sql = "INSERT INTO questions(question,option_a,option_b,option_c,option_d,correct_option) VALUES(?,?,?,?,?,?)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, req.getParameter("question"));
                    ps.setString(2, req.getParameter("a")); ps.setString(3, req.getParameter("b"));
                    ps.setString(4, req.getParameter("c")); ps.setString(5, req.getParameter("d"));
                    ps.setString(6, req.getParameter("correct")); ps.executeUpdate();
                }
            } else if ("update".equals(action)) {
                String sql = "UPDATE questions SET question=?,option_a=?,option_b=?,option_c=?,option_d=?,correct_option=? WHERE id=?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, req.getParameter("question")); ps.setString(2, req.getParameter("a"));
                    ps.setString(3, req.getParameter("b")); ps.setString(4, req.getParameter("c"));
                    ps.setString(5, req.getParameter("d")); ps.setString(6, req.getParameter("correct"));
                    ps.setInt(7, Integer.parseInt(req.getParameter("id"))); ps.executeUpdate();
                }
            } else if ("delete".equals(action)) {
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM questions WHERE id=?")) {
                    ps.setInt(1, Integer.parseInt(req.getParameter("id"))); ps.executeUpdate();
                }
            }
            res.sendRedirect("questions");
        } catch (Exception e) { throw new ServletException(e); }
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (req.getSession().getAttribute("admin") == null) { res.sendRedirect("admin-login.jsp"); return; }
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM questions ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            java.util.List<java.util.Map<String,Object>> list = new java.util.ArrayList<>();
            while (rs.next()) {
                java.util.Map<String,Object> q = new java.util.HashMap<>();
                q.put("id", rs.getInt("id")); q.put("question", rs.getString("question"));
                q.put("a", rs.getString("option_a")); q.put("b", rs.getString("option_b"));
                q.put("c", rs.getString("option_c")); q.put("d", rs.getString("option_d"));
                q.put("correct", rs.getString("correct_option")); list.add(q);
            }
            req.setAttribute("questions", list);
            req.getRequestDispatcher("manage-questions.jsp").forward(req, res);
        } catch (Exception e) { throw new ServletException(e); }
    }
}
