package ineur;

import java.sql.*;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Assign {

    static String url = "jdbc:mysql://localhost:3306/srm";
    static String user = "root";
    static String password = "1234";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. Create");
            System.out.println("2. Read");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> insertStudent(sc);
                case 2 -> readStudents();
                case 3 -> updateStudent(sc);
                case 4 -> deleteStudent(sc);
                case 5 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ---------- INSERT ----------
    static void insertStudent(Scanner sc) {
        try (Connection con = DriverManager.getConnection(url, user, password)) {

            String sql = "INSERT INTO Student1 VALUES (?,?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();

            System.out.print("Name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Address: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Gender: ");
            ps.setString(4, sc.nextLine());

            System.out.print("DOB (dd-MM-yyyy): ");
            ps.setDate(5, parseDate(sc.next(), "dd-MM-yyyy"));

            System.out.print("DOJ (MM-dd-yyyy): ");
            ps.setDate(6, parseDate(sc.next(), "MM-dd-yyyy"));

            System.out.print("DOM (yyyy-MM-dd): ");
            ps.setDate(7, parseDate(sc.next(), "yyyy-MM-dd"));

            ps.executeUpdate();
            System.out.println("Record inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- READ ----------
    static void readStudents() {
        try (Connection con = DriverManager.getConnection(url, user, password)) {

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM Student1");

            ResultSet rs = ps.executeQuery();

            System.out.println("\nID NAME ADDRESS GENDER DOB DOJ DOM");

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getString(3) + " " +
                        rs.getString(4) + " " +
                        rs.getDate(5) + " " +
                        rs.getDate(6) + " " +
                        rs.getDate(7)
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- UPDATE ----------
    static void updateStudent(Scanner sc) {
        try (Connection con = DriverManager.getConnection(url, user, password)) {

            String sql = "UPDATE Student1 SET address=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("New Address: ");
            sc.nextLine();
            ps.setString(1, sc.nextLine());

            System.out.print("Student ID: ");
            ps.setInt(2, sc.nextInt());

            int count = ps.executeUpdate();
            System.out.println(count + " record updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- DELETE ----------
    static void deleteStudent(Scanner sc) {
        try (Connection con = DriverManager.getConnection(url, user, password)) {

            PreparedStatement ps =
                    con.prepareStatement("DELETE FROM Student1 WHERE id=?");

            System.out.print("Student ID: ");
            ps.setInt(1, sc.nextInt());

            int count = ps.executeUpdate();
            System.out.println(count + " record deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------- DATE PARSER ----------
    static java.sql.Date parseDate(String date, String format) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        Date utilDate = sdf.parse(date);
        return new java.sql.Date(utilDate.getTime());
    }
}
