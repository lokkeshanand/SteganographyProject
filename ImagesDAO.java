import java.sql.*;

public class ImagesDAO {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/steganography";
        String user = "root";
        String password = "root";

        String imgPath = "Digital_Steganography\\images"; // Change this to your image path

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            String query = "INSERT INTO users (name, image_path) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "Hello"); // Change this to your desired name
            ps.setString(2, imgPath);
            ps.executeUpdate();
            System.out.println("Image path saved successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
