/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author MRPC
 */
import java.sql.*;
import java.util.*;
import model.SessionBean;

public class SessionDAO {

    private final String jdbcURL = "jdbc:mysql://localhost:3306/drivesmart_db";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = ""; // Set your MySQL password

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    public void bookSession(SessionBean session) throws SQLException {
        String sql = "INSERT INTO Training_Sessions (student_name, branch_location, lesson_type, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, session.getStudent_name());
            stmt.setString(2, session.getBranch_location());
            stmt.setString(3, session.getLesson_type());
            stmt.setString(4, session.getStatus());
            stmt.executeUpdate();
        }
    }

    public List<SessionBean> getAllSessions() throws SQLException {
        List<SessionBean> sessions = new ArrayList<>();
        String sql = "SELECT * FROM Training_Sessions ORDER BY branch_location ASC";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                SessionBean session = new SessionBean(rs.getInt("session_id"), rs.getString("student_name"), rs.getString("branch_location"), rs.getString("lesson_type"), rs.getString("status"));
                sessions.add(session);
            }
        }
        return sessions;
    }
}
