<%@ page contentType="text/html;charset=UTF-8" %><%@ page import="java.util.*" %><% if(session.getAttribute("studentId")==null){response.sendRedirect("student-login.jsp");return;} %>
<!DOCTYPE html><html><head><title>Take Exam</title><link rel="stylesheet" href="style.css"></head><body><div class="container wide">
<h2>Online Examination</h2><p>Student: ${sessionScope.studentName}</p><% List<Map<String,Object>> qs=(List<Map<String,Object>>)request.getAttribute("questions"); if(qs==null||qs.isEmpty()){ %><p>No questions available. Please contact admin.</p><% } else { %>
<form action="exam" method="post"><% int n=1; for(Map<String,Object> q:qs){ %><div class="question"><b><%=n++%>. <%=q.get("question")%></b>
<label><input type="radio" name="q<%=q.get("id")%>" value="A" required> A. <%=q.get("a")%></label>
<label><input type="radio" name="q<%=q.get("id")%>" value="B"> B. <%=q.get("b")%></label>
<label><input type="radio" name="q<%=q.get("id")%>" value="C"> C. <%=q.get("c")%></label>
<label><input type="radio" name="q<%=q.get("id")%>" value="D"> D. <%=q.get("d")%></label></div><% } %><button type="submit">Submit Exam</button></form><% } %>
<a href="logout">Logout</a></div></body></html>