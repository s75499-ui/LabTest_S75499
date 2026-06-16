<%-- 
    Document   : schedule
    Created on : 16 Jun 2026, 3:50:42 PM
    Author     : MRPC
--%>


</table>
<%@ include file="footer.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Student Name</th>
        <th>Branch</th>
        <th>Lesson Type</th>
        <th>Status</th>
    </tr>

    <c:forEach var="session" items="${sessionList}">
        <tr>
            <td>${session.session_id}</td>
            <td>${session.student_name}</td>
            <td>${session.branch_location}</td>
            <td>${session.lesson_type}</td>
            <td>${session.status}</td>
        </tr>
    </c:forEach>
</table>