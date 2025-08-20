package application;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {
    public boolean saveStudent(Student student) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO students (name, email, phone, course) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getCourse());
            ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
		return false;
    }
}
