package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserLogin {
    public static void main(String[] args) {
        // Replace this with the same email used in registration
        String email = "Dumi1754147598958@Shane12.com";  // <- 🔁 Use the real registered email
        String password = "Test@1234";

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\Desktop\\selenium\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1: Open website and navigate to login page
            driver.get("https://automationexercise.com");
            driver.findElement(By.linkText("Signup / Login")).click();

            // Step 2: Fill in login form
            driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys(email);
            driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys(password);
            driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

            // Step 3: Verify login by checking "Logged in as <name>" element
            WebElement loggedInText = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
            String loginMessage = loggedInText.getText().trim();

            if (loginMessage.contains("Dumi Shanilka")) {
                System.out.println("Login successful: " + loginMessage);
            } else {
                System.out.println("Login failed or unexpected user: " + loginMessage);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
