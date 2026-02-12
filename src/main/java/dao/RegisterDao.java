package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Register;


public class RegisterDao {

    private static final String DB_URL =
    		"jdbc:mysql://localhost:3306/userdb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "Password@123";

    // 🔍 Check if user already exists
    public boolean userExists(String userId, String email) {

        String sql = "SELECT 1 FROM tblmember WHERE userId = ? OR email = ?";

        try (
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, userId);
            stmt.setString(2, email);

            ResultSet rs = stmt.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ➕ Insert new user
//    public boolean registerUser(Register r) {
//
//        String sql = "INSERT INTO tblmember" +
//                "(userId, password, email, mobile) " +
//                "VALUES (?, ?, ?, ?)";
//        
//        // Load the MySQL driver
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL 8 driver
//        } catch (ClassNotFoundException e) {
//            e.printStackTrace();
//            return false; // driver not found
//        }
//
//        try (
//            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
//            PreparedStatement stmt = conn.prepareStatement(sql)
//        ) {
//
//            stmt.setString(1, r.getUserId());
//            stmt.setString(2, r.getPassword());
//            stmt.setString(3, r.getEmail());
//            stmt.setString(4, r.getMobile());
//
//            stmt.executeUpdate();
//            return true;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return false;
//    }
// 
    public List<Register> registerUser(Register r) {

        String insertSql = "INSERT INTO tblmember (userId, password, email, mobile) VALUES (?, ?, ?, ?)";
        String selectSql = "SELECT * FROM tblmember";

        List<Register> members = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                PreparedStatement selectStmt = conn.prepareStatement(selectSql)
            ) {

                // INSERT
                insertStmt.setString(1, r.getUserId());
                insertStmt.setString(2, r.getPassword());
                insertStmt.setString(3, r.getEmail());
                insertStmt.setString(4, r.getMobile());
                insertStmt.executeUpdate();

                // SELECT
                ResultSet rs = selectStmt.executeQuery();

                while (rs.next()) {
                    Register member = new Register();
                    member.setUserId(rs.getString("userId"));
                    member.setPassword(rs.getString("password"));
                    member.setEmail(rs.getString("email"));
                    member.setMobile(rs.getString("mobile"));
                    members.add(member);
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return members;
    }
}
