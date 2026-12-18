import java.sql.*;
import java.util.Scanner;

public class StudentDatabase {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String password = "your_password";

        Scanner sc = new Scanner(System.in);

        try (Connection con =
                DriverManager.getConnection(url, user, password)) {

            System.out.println("Database Connected!");

            int choice;

            do {
                System.out.println("\n1. Insert Student");
                System.out.println("2. Update Marks");
                System.out.println("3. Display Students");
                System.out.println("4. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Roll: ");
                        int roll = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        String insert =
                            "INSERT INTO students (roll, name, marks) VALUES (?, ?, ?)";

                        try (PreparedStatement ps =
                                con.prepareStatement(insert)) {

                            ps.setInt(1, roll);
                            ps.setString(2, name);
                            ps.setInt(3, marks);
                            ps.executeUpdate();

                            System.out.println("Data Inserted!");
                        }
                        break;

                    case 2:
                        System.out.print("Enter Roll: ");
                        int updateRoll = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        String update =
                            "UPDATE students SET marks = ? WHERE roll = ?";

                        try (PreparedStatement ps =
                                con.prepareStatement(update)) {

                            ps.setInt(1, newMarks);
                            ps.setInt(2, updateRoll);

                            int rows = ps.executeUpdate();

                            System.out.println(rows > 0
                                ? "Data Updated!"
                                : "Student Not Found");
                        }
                        break;

                    case 3:
                        String select = "SELECT * FROM students";

                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(select)) {

                            while (rs.next()) {
                                System.out.println(
                                    rs.getInt("roll") + " "
                                    + rs.getString("name") + " "
                                    + rs.getInt("marks")
                                );
                            }
                        }
                        break;

                    case 4:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 4);

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
