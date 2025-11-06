// HTML Profile Generator and Launcher
// Name: Ananya Bisht

import java.io.*;
import java.awt.Desktop;

public class Main {
    public static void main(String[] args) {
        try {
            // Create HTML content
            String htmlContent = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                  <meta charset="UTF-8">
                  <title>Ananya Bisht - Profile</title>
                </head>
                <body>
                  <h1>Ananya Bisht</h1>
                  <h2>My Skills</h2>
                  <p><b>Dedicated</b> and <i>creative</i> BCA student passionate about coding and design.</p>
                  <hr>

                  <img src="LOGO.jpg" alt="College Logo" width="100"><br>

                  <p>My Student ID: 9</p>
                  <br>

                  <table border="1" cellpadding="5">
                    <tr><th>Subject</th><th>Marks</th></tr>
                    <tr><td>Java Programming</td><td>90</td></tr>
                    <tr><td>Web Design</td><td>85</td></tr>
                    <tr><td>Database Management</td><td>88</td></tr>
                  </table>

                  <br><hr>

                  <form>
                    Username: <input type="text" name="username">
                    <input type="submit" value="Submit">
                  </form>

                  <br>
                  <a href="https://github.com/ananyabisht/BCA-Java">My GitHub Repository</a>
                  <p>&copy; 2025 Ananya Bisht</p>
                </body>
                </html>
                """;

            // Create and write to the HTML file
            File file = new File("AnanyaBisht.html");
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(htmlContent);
            }

            System.out.println("✅ HTML file created successfully: " + file.getAbsolutePath());

            // Open the file in the default browser
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(file.toURI());
                System.out.println("🌐 Opened AnanyaBisht.html in your browser!");
            } else {
                System.out.println("⚠️ Desktop not supported. Open the file manually.");
            }

        } catch (IOException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
