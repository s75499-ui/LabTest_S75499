<%-- 
    Document   : book_session
    Created on : 16 Jun 2026, 3:51:25 PM
    Author     : MRPC
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="header.html" %>
<h2>Book a Driving Session</h2>
<form method="POST" action="BookSessionServlet">
    Student Name: <input type="text" name="student_name" required><br>
    Branch Location:
    <select name="branch_location">
        <option value="Kuala Lumpur">Kuala Lumpur</option>
        <option value="Penang">Penang</option>
        <option value="Johor">Johor</option>
    </select><br>
    Lesson Type:
    <select name="lesson_type">
        <option value="Manual Car">Manual Car</option>
        <option value="Automatic Car">Automatic Car</option>
        <option value="Motorcycle">Motorcycle</option>
    </select><br>
    <input type="submit" value="Book Session">
</form>
<%@ include file="footer.jsp" %>