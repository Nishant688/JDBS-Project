import java.sql.*;

public class ResultDAO {
    Connection con = DBConnection.getConnection();

    public void addResult(Result r) throws Exception {
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO results VALUES (?,?,?)"
        );
        ps.setInt(1, r.getStudentId());
        ps.setInt(2, r.getMarks());
        ps.setString(3, r.getGrade());
        ps.executeUpdate();
        System.out.println("Result Added!");
    }

    public void viewResults() throws Exception {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM results");

        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + " | " +
                            rs.getInt(2) + " | " +
                            rs.getString(3)
            );
        }
    }

    public void deleteResult(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM results WHERE studentId=?"
        );
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Result Deleted!");
    }
}
