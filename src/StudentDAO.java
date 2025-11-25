import java.sql.*;

public class StudentDAO {
    Connection con = DBConnection.getConnection();

    public void addStudent(Student s) throws Exception {
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students VALUES (?,?,?)"
        );
        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getName());
        ps.setString(3, s.getCourse());
        ps.executeUpdate();
        System.out.println("Student Added!");
    }

    public void viewStudents() throws Exception {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + " | " +
                            rs.getString(2) + " | " +
                            rs.getString(3)
            );
        }
    }

    public void deleteStudent(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM students WHERE studentId=?"
        );
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Student Deleted!");
    }
}
