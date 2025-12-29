import java.sql.*;

public class PassportDAO {

    public boolean register(String u, String p) {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps =
             con.prepareStatement("INSERT INTO users VALUES(null,?,?)")) {

            ps.setString(1, u);
            ps.setString(2, p);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean login(String u, String p) {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps =
             con.prepareStatement(
                 "SELECT * FROM users WHERE username=? AND password=?")) {

            ps.setString(1, u);
            ps.setString(2, p);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            return false;
        }
    }

    public boolean applyPassport(String u, String name, int age, String nation) {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps =
             con.prepareStatement(
                 "INSERT INTO passports(username,name,age,nationality,status) VALUES(?,?,?,?,?)")) {

            ps.setString(1, u);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, nation);
            ps.setString(5, "Applied");
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public void viewPassport(String u) throws Exception {
        Connection con = DBUtil.getConnection();
        PreparedStatement ps =
            con.prepareStatement("SELECT * FROM passports WHERE username=?");
        ps.setString(1, u);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("\n--- Passport Details ---");
            System.out.println("Name        : " + rs.getString("name"));
            System.out.println("Age         : " + rs.getInt("age"));
            System.out.println("Nationality : " + rs.getString("nationality"));
            System.out.println("Status      : " + rs.getString("status"));
        } else {
            System.out.println("No passport application found.");
        }
    }
}
