package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserRegistration {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\Desktop\\selenium\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1: Open site and go to Signup/Login
            driver.get("https://automationexercise.com");
            driver.findElement(By.linkText("Signup / Login")).click();

            // Step 2: Generate a dynamic email and print it
            String generatedEmail = "Dumi" + System.currentTimeMillis() + "@Shane12.com";
            String password = "Test@1234"; // fixed password used during registration

            driver.findElement(By.name("name")).sendKeys("Dumi Shanilka");
            driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(generatedEmail);
            //System.out.println("📧 Generated Email: " + generatedEmail);
            //System.out.println("🔑 Password: " + password);

            driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();

            // Step 3: Fill full registration form
            driver.findElement(By.id("id_gender1")).click(); // Title - Mr
            driver.findElement(By.id("password")).sendKeys(password);

            driver.findElement(By.id("days")).sendKeys("10");
            driver.findElement(By.id("months")).sendKeys("May");
            driver.findElement(By.id("years")).sendKeys("2000");

            driver.findElement(By.id("first_name")).sendKeys("Dumi");
            driver.findElement(By.id("last_name")).sendKeys("Shanilka");
            driver.findElement(By.id("address1")).sendKeys("No,22");
            driver.findElement(By.id("state")).sendKeys("Salmal State");
            driver.findElement(By.id("city")).sendKeys("Colombo");
            driver.findElement(By.id("zipcode")).sendKeys("10000");
            driver.findElement(By.id("mobile_number")).sendKeys("071 584 6523");

            // Submit the form
            driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();

            // Step 4: Validate "Account Created!" message
            WebElement successMsg = driver.findElement(By.xpath("//h2[@data-qa='account-created']"));
            String actualMsg = successMsg.getText().trim();

            if (actualMsg.equalsIgnoreCase("Account Created!")) {
                System.out.println("Registration successful.");
            } else {
                System.out.println("Registration failed.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
