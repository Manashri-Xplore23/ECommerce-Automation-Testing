package build_001;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;


public class Testing {


    public static void main(String[] args) {
        System.out.println("======= ECLIPSE SELENIUM ENVIRONMENT CHECK =======\n");

        // Check Java
        System.out.println("🟢 Java Version: " + System.getProperty("java.version"));
        System.out.println("🟢 Java Home: " + System.getProperty("java.home"));

        // Check OS
        System.out.println("🖥️  OS: " + System.getProperty("os.name") + " " + System.getProperty("os.version"));
        System.out.println("👤 User: " + System.getProperty("user.name"));
        System.out.println();

        // Try checking Maven
        try {
            System.out.println("Checking Maven...");
            Process process = Runtime.getRuntime().exec("mvn -version");
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("   " + line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("🔴 Maven not found in PATH or not accessible from Eclipse runtime.");
        }

        System.out.println();

        // Check Selenium & TestNG presence
        try {
            Class.forName("org.openqa.selenium.WebDriver");
            System.out.println("🟢 Selenium detected in classpath");
        } catch (ClassNotFoundException e) {
            System.out.println("🔴 Selenium NOT found in classpath");
        }

        try {
            Class.forName("org.testng.Assert");
            System.out.println("🟢 TestNG detected in classpath");
        } catch (ClassNotFoundException e) {
            System.out.println("🔴 TestNG NOT found in classpath");
        }

        System.out.println("\n==================================================");
    }
}
