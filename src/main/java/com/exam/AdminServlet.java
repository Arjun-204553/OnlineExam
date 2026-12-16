package com.exam;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/questions")
public class AdminServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private boolean isAdmin(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session != null && session.getAttribute("admin") != null;
    }

    private boolean isValidQuestion(HttpServletRequest req) {
        String question = req.getParameter("question");
        String a = req.getParameter("a");
        String b = req.getParameter("b");
        String c = req.getParameter("c");
        String d = req.getParameter("d");
        String correct = req.getParameter("correct");

        return question != null && !question.trim().isEmpty()
                && a != null && !a.trim().isEmpty()
                && b != null && !b.trim().isEmpty()
                && c != null && !c.trim().isEmpty()
                && d != null && !d.trim().isEmpty()
                && correct != null
                && correct.matches("(?i)[A-D]");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        if (!isAdmin(req)) {
            res.sendRedirect("admin-login.jsp");
            return;
        }

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");

        if (action == null) {
            throw new ServletException("Action is missing");
        }

        try (Connection con = DBUtil.getConnection()) {

            switch (action) {

            case "add" -> {
                if (!isValidQuestion(req)) {
                    throw new ServletException("Please enter valid question details");
                }

                String insertSql =
                        "INSERT INTO questions(question, option_a, option_b, option_c, option_d, correct_option) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";
                
                try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                    ps.setString(1, req.getParameter("question").trim());
                    ps.setString(2, req.getParameter("a").trim());
                    ps.setString(3, req.getParameter("b").trim());
                    ps.setString(4, req.getParameter("c").trim());
                    ps.setString(5, req.getParameter("d").trim());
                    ps.setString(6, req.getParameter("correct").toUpperCase());
                    ps.executeUpdate();
                }
                }

            case "update" -> {
                if (!isValidQuestion(req)) {
                    throw new ServletException("Please enter valid question details");
                }

                int updateId = Integer.parseInt(req.getParameter("id"));

                String updateSql =
                        "UPDATE questions SET question=?, option_a=?, option_b=?, "
                        + "option_c=?, option_d=?, correct_option=? WHERE id=?";
                
                try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                    ps.setString(1, req.getParameter("question").trim());
                    ps.setString(2, req.getParameter("a").trim());
                    ps.setString(3, req.getParameter("b").trim());
                    ps.setString(4, req.getParameter("c").trim());
                    ps.setString(5, req.getParameter("d").trim());
                    ps.setString(6, req.getParameter("correct").toUpperCase());
                    ps.setInt(7, updateId);
                    ps.executeUpdate();
                }
                }

            case "delete" -> {
                int deleteId = Integer.parseInt(req.getParameter("id"));

                String deleteSql = "DELETE FROM questions WHERE id=?";

                try (PreparedStatement ps = con.prepareStatement(deleteSql)) {
                    ps.setInt(1, deleteId);
                    ps.executeUpdate();
                }
                }

            default -> throw new ServletException("Invalid action");
            }

            res.sendRedirect("questions");

        } catch (Exception e) {
            throw new ServletException("Error managing questions", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        if (!isAdmin(req)) {
            res.sendRedirect("admin-login.jsp");
            return;
        }

        List<Map<String, Object>> list = new ArrayList<>();

        String sql = "SELECT * FROM questions ORDER BY id";

        try (
                Connection con = DBUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Map<String, Object> q = new java.util.LinkedHashMap<>();

                q.put("id", rs.getInt("id"));
                q.put("question", rs.getString("question"));
                q.put("a", rs.getString("option_a"));
                q.put("b", rs.getString("option_b"));
                q.put("c", rs.getString("option_c"));
                q.put("d", rs.getString("option_d"));
                q.put("correct", rs.getString("correct_option"));

                list.add(q);
            }

            req.setAttribute("questions", list);
            req.getRequestDispatcher("manage-questions.jsp")
               .forward(req, res);

        } catch (Exception e) {
            throw new ServletException("Error fetching questions", e);
        }
    }
}