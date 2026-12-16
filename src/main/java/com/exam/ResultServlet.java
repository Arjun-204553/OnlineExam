
package com.exam;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        // Check student session
        if (session == null ||
            session.getAttribute("studentId") == null ||
            session.getAttribute("score") == null) {

            res.sendRedirect("student-login.jsp");
            return;
        }

        String sql = "SELECT question, option_a, option_b, " +
                     "option_c, option_d, correct_option " +
                     "FROM questions ORDER BY id";

        List<Map<String, Object>> list = new ArrayList<>();

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Map<String, Object> q = new HashMap<>();

                q.put("question", rs.getString("question"));
                q.put("a", rs.getString("option_a"));
                q.put("b", rs.getString("option_b"));
                q.put("c", rs.getString("option_c"));
                q.put("d", rs.getString("option_d"));
                q.put("correct", rs.getString("correct_option"));

                list.add(q);
            }

            req.setAttribute("answers", list);

            req.getRequestDispatcher("result.jsp")
               .forward(req, res);

        } catch (Exception e) {
            throw new ServletException("Error fetching examination results", e);
        }
    }
}
