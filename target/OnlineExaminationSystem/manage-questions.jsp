<%@ page contentType="text/html;charset=UTF-8" %><%@ page import="java.util.*" %><% if(session.getAttribute("admin")==null){response.sendRedirect("admin-login.jsp");return;} %>
<!DOCTYPE html><html><head><title>Manage Questions</title><link rel="stylesheet" href="style.css"></head><body><div class="container wide">
<h2>Manage Questions</h2><h3>Add Question</h3><form action="questions" method="post"><input type="hidden" name="action" value="add">
<textarea name="question" placeholder="Enter question" required></textarea>
<input name="a" placeholder="Option A" required><input name="b" placeholder="Option B" required><input name="c" placeholder="Option C" required><input name="d" placeholder="Option D" required>
<select name="correct"><option value="A">Correct option: A</option><option value="B">B</option><option value="C">C</option><option value="D">D</option></select><button>Add Question</button></form>
<h3>Existing Questions</h3><% List<Map<String,Object>> qs=(List<Map<String,Object>>)request.getAttribute("questions"); if(qs!=null) for(Map<String,Object> q:qs){ %>
<div class="question"><b><%=q.get("id")%>. <%=q.get("question")%></b><p>A. <%=q.get("a")%> | B. <%=q.get("b")%> | C. <%=q.get("c")%> | D. <%=q.get("d")%></p><p>Correct: <%=q.get("correct")%></p>
<details><summary>Edit this question</summary><form action="questions" method="post">
<input type="hidden" name="action" value="update"><input type="hidden" name="id" value="<%=q.get("id")%>">
<textarea name="question" required><%=q.get("question")%></textarea>
<input name="a" value="<%=q.get("a")%>" required><input name="b" value="<%=q.get("b")%>" required>
<input name="c" value="<%=q.get("c")%>" required><input name="d" value="<%=q.get("d")%>" required>
<select name="correct"><option value="A" <%= "A".equals(q.get("correct"))?"selected":"" %>>Correct: A</option>
<option value="B" <%= "B".equals(q.get("correct"))?"selected":"" %>>Correct: B</option>
<option value="C" <%= "C".equals(q.get("correct"))?"selected":"" %>>Correct: C</option>
<option value="D" <%= "D".equals(q.get("correct"))?"selected":"" %>>Correct: D</option></select><button>Update Question</button></form></details>
<form class="inline" action="questions" method="post"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="<%=q.get("id")%>"><button class="danger">Delete</button></form></div><% } %>
<a href="admin.jsp">Dashboard</a> | <a href="logout">Logout</a></div></body></html>