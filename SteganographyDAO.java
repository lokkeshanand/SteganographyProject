// src/SteganographyDAO.java
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SteganographyDAO {

    public void insertImageRecord(String originalPath,String message, String convertedPath) {
        String sql = "INSERT INTO steganography_images (original_path, message_embedded, converted_path) VALUES (?, ?, ?)";


        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, originalPath);
            ps.setString(2, message);
            ps.setString(3, convertedPath);
            // ps.setString(4, "encoded");

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Image record inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error inserting image record!");
            e.printStackTrace();
        }
    }

    public void fetchAllRecords() {
        String sql = "SELECT * FROM steganography_images";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n📁 Stored Steganography Records:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Original Path: " + rs.getString("original_path"));
                System.out.println("Converted Path: " + rs.getString("converted_path"));
                System.out.println("Converted Name: " + rs.getString("converted_name"));
                System.out.println("Date Created: " + rs.getTimestamp("date_created"));
                System.out.println("--------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching records!");
            e.printStackTrace();
        }
    }
}