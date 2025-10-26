import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.swing.*;
// import java.sql.connection;
// import.java.sql.SQLException;

public class SteganographyGUI extends JFrame {
    private JTextField inputImageField, outputImageField;
    private JTextArea messageTextArea, extractedTextArea;
    private JButton hideButton, extractButton, browseInputButton, browseOutputButton;

    SteganographyDAO dao = new SteganographyDAO();

    public SteganographyGUI() {
        setTitle("Digital Steganography");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Input image label and path field
        JLabel inputLabel = new JLabel("Enter path of image:");
        inputLabel.setBounds(20, 5, 150, 20);
        add(inputLabel);

        inputImageField = new JTextField();
        inputImageField.setBounds(20, 30, 400, 25);
        add(inputImageField);

        browseInputButton = new JButton("Browse");
        browseInputButton.setBounds(430, 30, 100, 25);
        add(browseInputButton);

        // Message label and text area
        JLabel messageLabel = new JLabel("Enter message to hide:");
        messageLabel.setBounds(20, 65, 150, 20);
        add(messageLabel);

        messageTextArea = new JTextArea();
        messageTextArea.setBounds(20, 90, 510, 60);
        add(messageTextArea);

        // Output image label and path field
        JLabel outputLabel = new JLabel("Enter path to save steganographed image:");
        outputLabel.setBounds(20, 160, 280, 20);
        add(outputLabel);

        outputImageField = new JTextField();
        outputImageField.setBounds(20, 185, 400, 25);
        add(outputImageField);

        browseOutputButton = new JButton("Browse");
        browseOutputButton.setBounds(430, 185, 100, 25);
        add(browseOutputButton);

        // Hide Message button
        hideButton = new JButton("Hide Message");
        hideButton.setBounds(20, 225, 200, 30);
        add(hideButton);

        // Extract Message button
        extractButton = new JButton("Extract Message");
        extractButton.setBounds(250, 225, 200, 30);
        add(extractButton);

        // Extracted message label and text area
        JLabel extractedLabel = new JLabel("Extracted Message:");
        extractedLabel.setBounds(20, 265, 150, 20);
        add(extractedLabel);

        extractedTextArea = new JTextArea();
        extractedTextArea.setBounds(20, 290, 510, 80);
        add(extractedTextArea);

        // Button action listeners
        browseInputButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                inputImageField.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });

        browseOutputButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            if (fileChooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                outputImageField.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });

        hideButton.addActionListener(e -> {
    try {
        BufferedImage coverImage = Steganography.loadImage(inputImageField.getText());
        String secret = messageTextArea.getText();
        BufferedImage stegoImage = Steganography.hideMessage(coverImage, secret);
        Steganography.saveImage(stegoImage, outputImageField.getText());

        // Insert record into DB
        dao.insertImageRecord(inputImageField.getText(), outputImageField.getText(), secret);

        JOptionPane.showMessageDialog(null, "Message hidden successfully and saved in database!");
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
    }
});


        extractButton.addActionListener(e -> {
            try {
                BufferedImage stegImage = Steganography.loadImage(inputImageField.getText());
                String extracted = Steganography.extractMessage(stegImage);
                extractedTextArea.setText(extracted);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SteganographyGUI().setVisible(true));
    }
}
