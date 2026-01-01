import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestApp {
    public static void main(String[] args) {

        Connection con = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String insertSQL =
                "INSERT INTO Student (sid, sname, sage, saddr) VALUES (?, ?, ?, ?)";
        try {
            // Load Driver
            //Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/srm",
                    "root",
                    "1234"
            );
            System.out.println("Connection successful");

            // Create Statement
            statement = con.createStatement();
            System.out.println("Statement object is created :: " + statement);
            
//            PreparedStatement ps = con.prepareStatement(insertSQL);
//
//            // Set values
//            ps.setInt(1, 102);
//            ps.setString(2, "Rav");
//            ps.setInt(3, 21);
//            ps.setString(4, "Chennai");
//
//            // Execute Insert
//            int rowsInserted = ps.executeUpdate();
//
//            if (rowsInserted > 0) {
//                System.out.println("Data inserted successfully");
//            }

            // SQL Query (USE CORRECT TABLE NAME)
            String sqlSelectQuery =
                    "SELECT sid, sname, sage, saddr FROM Student";

            resultSet = statement.executeQuery(sqlSelectQuery);
            System.out.println("ResultSet object is created :: " + resultSet);

            // Process ResultSet
            System.out.println("SID\tSNAME\tSAGE\tSADDR");

            while (resultSet.next()) {
                int id = resultSet.getInt("sid");
                String name = resultSet.getString("sname");
                int age = resultSet.getInt("sage");
                String addr = resultSet.getString("saddr");

                System.out.println(id + "\t" + name + "\t" + age + "\t" + addr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (con != null) con.close();
                System.out.println("Connection closed");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}