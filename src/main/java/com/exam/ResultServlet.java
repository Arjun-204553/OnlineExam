package com.exam;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if (session.getAttribute("studentId") == null || session.getAttribute("score") == null) {
            res.sendRedirect("student-login.jsp"); return;
        }
        int resultId = (Integer) session.getAttribute("resultId");
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT q.question,q.option_a,q.option_b,q.option_c,q.option_d,q.correct_option " +
                 "FROM questions q JOIN (SELECT id FROM questions) x ON q.id=x.id ORDER BY q.id")) {
            java.util.List<java.util.Map<String,Object>> list = new java.util.ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    java.util.Map<String,Object> q = new java.util.HashMap<>();
                    q.put("question", rs.getString("question")); q.put("a", rs.getString("option_a"));
                    q.put("b", rs.getString("option_b")); q.put("c", rs.getString("option_c"));
                    q.put("d", rs.getString("option_d")); q.put("correct", rs.getString("correct_option")); list.add(q);
                }
            }
            req.setAttribute("answers", list);
            req.getRequestDispatcher("result.jsp").forward(req, res);
        } catch (Exception e) { throw new ServletException(e); }
    }
}
