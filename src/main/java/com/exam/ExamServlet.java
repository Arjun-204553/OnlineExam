package com.exam;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/exam")
public class ExamServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (req.getSession().getAttribute("studentId") == null) { res.sendRedirect("student-login.jsp"); return; }
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM questions ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            java.util.List<java.util.Map<String,Object>> list = new java.util.ArrayList<>();
            while (rs.next()) {
                java.util.Map<String,Object> q = new java.util.HashMap<>();
                q.put("id", rs.getInt("id")); q.put("question", rs.getString("question"));
                q.put("a", rs.getString("option_a")); q.put("b", rs.getString("option_b"));
                q.put("c", rs.getString("option_c")); q.put("d", rs.getString("option_d")); list.add(q);
            }
            req.setAttribute("questions", list);
            req.getRequestDispatcher("exam.jsp").forward(req, res);
        } catch (Exception e) { throw new ServletException(e); }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if (session.getAttribute("studentId") == null) { res.sendRedirect("student-login.jsp"); return; }
        int score = 0, total = 0;
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT id,correct_option FROM questions");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                total++;
                String answer = req.getParameter("q" + rs.getInt("id"));
                if (answer != null && answer.equalsIgnoreCase(rs.getString("correct_option"))) score++;
            }
            try (PreparedStatement save = con.prepareStatement("INSERT INTO results(student_id,score,total) VALUES(?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
                save.setInt(1, (Integer) session.getAttribute("studentId"));
                save.setInt(2, score); save.setInt(3, total); save.executeUpdate();
                ResultSet keys = save.getGeneratedKeys();
                if (keys.next()) session.setAttribute("resultId", keys.getInt(1));
            }
            session.setAttribute("score", score); session.setAttribute("total", total);
            res.sendRedirect("result");
        } catch (Exception e) { throw new ServletException(e); }
    }
}
