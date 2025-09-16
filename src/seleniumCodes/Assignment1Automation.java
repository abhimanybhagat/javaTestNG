 package seleniumCodes;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Scanner;

public class Assignment1Automation {
    public static void main(String[] args) throws InterruptedException {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter browser (1=Chrome, 2=Edge, 3=Firefox): ");
            int choice = scanner.nextInt();

            WebDriver driver = null;

            switch (choice) {
                case 1:
                    driver = new ChromeDriver();
                    break;
                case 2:
                    driver = new EdgeDriver();
                    break;
                case 3:
                    driver = new FirefoxDriver();
                    break;
                default:
                    System.out.println("Invalid choice. Use 1=Chrome, 2=Edge, 3=Firefox");
                    System.exit(0);
            }

            driver.get("https://www.demoblaze.com/");
            driver.manage().window().maximize();

            // Wait 5 seconds
            Thread.sleep(5000);

            // Close browser
            driver.quit();
        }
    }
}

	
