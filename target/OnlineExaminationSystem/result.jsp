<%@ page contentType="text/html;charset=UTF-8" %><%@ page import="java.util.*" %><% if(session.getAttribute("studentId")==null){response.sendRedirect("student-login.jsp");return;} %>
<!DOCTYPE html><html><head><title>Exam Result</title><link rel="stylesheet" href="style.css"></head><body><div class="container wide">
<h2>Exam Result</h2><h3>${sessionScope.studentName}</h3><div class="score">Your Score: ${sessionScope.score} / ${sessionScope.total}</div>
<h3>Correct Answers</h3><% List<Map<String,Object>> as=(List<Map<String,Object>>)request.getAttribute("answers"); if(as!=null){int n=1; for(Map<String,Object> q:as){ %>
<div class="question"><b><%=n++%>. <%=q.get("question")%></b><p>Correct option: <%=q.get("correct")%></p></div><% }} %>
<a class="btn" href="exam">Take Exam Again</a><a class="btn" href="logout">Logout</a></div></body></html>