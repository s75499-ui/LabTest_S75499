/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.SessionDAO;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import model.SessionBean;

public class BookSessionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String studentName = request.getParameter("student_name");
        String branchLocation = request.getParameter("branch_location");
        String lessonType = request.getParameter("lesson_type");
        String status = "Booked";
        SessionBean session = new SessionBean();
        session.setStudent_name(studentName);
        session.setBranch_location(branchLocation);
        session.setLesson_type(lessonType);
        session.setStatus(status);
        try {
            SessionDAO dao = new SessionDAO();
            dao.bookSession(session);
            response.sendRedirect("ScheduleServlet");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
