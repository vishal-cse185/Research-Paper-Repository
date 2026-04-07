import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection con = DBConnection.getConnection();

        if (con == null) {
            System.out.println("❌ Database connection failed.");
            return;
        }

        int choice;

        do {
            System.out.println("\n--- Research Paper Repository ---");
            System.out.println("1. Add Paper");
            System.out.println("2. View Papers");
            System.out.println("3. Search by Author");
            System.out.println("4. Update Paper");
            System.out.println("5. Delete Paper");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ➕ ADD PAPER
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Domain: ");
                    String domain = sc.nextLine();

                    try {
                        String query = "INSERT INTO papers(title, author, year, domain) VALUES (?, ?, ?, ?)";
                        PreparedStatement pst = con.prepareStatement(query);

                        pst.setString(1, title);
                        pst.setString(2, author);
                        pst.setInt(3, year);
                        pst.setString(4, domain);

                        pst.executeUpdate();
                        System.out.println("✅ Paper Added!");

                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;

                // 🔍 VIEW PAPERS
                case 2:
                    try {
                        String query = "SELECT * FROM papers";
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery(query);

                        System.out.println("\nID | Title | Author | Year | Domain");
                        System.out.println("------------------------------------------------");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("year") + " | " +
                                rs.getString("domain")
                            );
                        }

                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;

                // 🔎 SEARCH BY AUTHOR
                case 3:
                    System.out.print("Enter Author name to search: ");
                    String searchAuthor = sc.nextLine();

                    try {
                        String query = "SELECT * FROM papers WHERE author LIKE ?";
                        PreparedStatement pst = con.prepareStatement(query);

                        pst.setString(1, "%" + searchAuthor + "%");

                        ResultSet rs = pst.executeQuery();

                        System.out.println("\nSearch Results:");
                        System.out.println("ID | Title | Author | Year | Domain");
                        System.out.println("-------------------------------------");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getInt("year") + " | " +
                                rs.getString("domain")
                            );
                        }

                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;

                // ✏️ UPDATE PAPER
                case 4:
                    System.out.print("Enter Paper ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();

                    try {
                        String query = "UPDATE papers SET title=? WHERE id=?";
                        PreparedStatement pst = con.prepareStatement(query);

                        pst.setString(1, newTitle);
                        pst.setInt(2, updateId);

                        int rows = pst.executeUpdate();

                        if (rows > 0)
                            System.out.println("✅ Updated Successfully!");
                        else
                            System.out.println("❌ ID not found!");

                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;

                // ❌ DELETE PAPER
                case 5:
                    System.out.print("Enter Paper ID to delete: ");
                    int deleteId = sc.nextInt();

                    try {
                        String query = "DELETE FROM papers WHERE id=?";
                        PreparedStatement pst = con.prepareStatement(query);

                        pst.setInt(1, deleteId);

                        int rows = pst.executeUpdate();

                        if (rows > 0)
                            System.out.println("✅ Deleted Successfully!");
                        else
                            System.out.println("❌ ID not found!");

                    } catch (Exception e) {
                        System.out.println(e);
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }
}