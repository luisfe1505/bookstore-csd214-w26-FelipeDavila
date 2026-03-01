package csd214.bookstore.mysql;

import csd214.bookstore.pojos.Iphone;
import java.sql.*;

public class JdbcIphoneApp {
    private static final String URL = "jdbc:mysql://localhost:3333/bookstore";
    private static final String USER = "csd214";
    private static final String PASS = "itstudies12345";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

            createTable(conn);

            System.out.println("\n--- INSERTING ---");
            Iphone phone1 = new Iphone("Iphone 13", 799.99, 10, "Midnight", 128);
            Iphone phone2 = new Iphone("Iphone 15 Pro", 1199.50, 5, "Titanium", 256);
            insertIphone(conn, phone1);
            insertIphone(conn, phone2);

            System.out.println("\n--- READING ---");
            listIphones(conn);

            System.out.println("\n--- UPDATING ---");
            updateIphonePrice(conn, "Iphone 13", 699.00);

            System.out.println("\n--- DELETING ---");
            deleteIphone(conn, "Iphone 15 Pro");

            System.out.println("\n--- FINAL READ ---");
            listIphones(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void createTable(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS iphones (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(255), " +
                "price DOUBLE, " +
                "color VARCHAR(50), " +
                "storage INT)";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'iphones' ready.");
        }
    }

    private static void insertIphone(Connection conn, Iphone phone) throws SQLException {
        String sql = "INSERT INTO iphones (name, price, color, storage) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone.getName());
            ps.setDouble(2, phone.getPrice());
            ps.setString(3, phone.getColor());
            ps.setInt(4, phone.getStorage());

            ps.executeUpdate();
            System.out.println("Saved: " + phone.getName());
        }
    }

    private static void listIphones(Connection conn) throws SQLException {
        String sql = "SELECT * FROM iphones";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Price: $%.2f | Color: %s | Storage: %dGB%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getString("color"),
                        rs.getInt("storage"));
            }
        }
    }

    private static void updateIphonePrice(Connection conn, String name, double newPrice) throws SQLException {
        String sql = "UPDATE iphones SET price = ? WHERE name = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setString(2, name);

            int rows = ps.executeUpdate();
            System.out.println("Updated " + rows + " Iphone(s).");
        }
    }

    private static void deleteIphone(Connection conn, String name) throws SQLException {
        String sql = "DELETE FROM iphones WHERE name = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.executeUpdate();
            System.out.println("Deleted Iphone: " + name);
        }
    }
}