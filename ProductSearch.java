package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductSearch {
    public static void main(String[] args) {
        // Set path to chromedriver
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\Desktop\\selenium\\chromedriver-win64\\chromedriver.exe");

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Step 1: Open the website6
            driver.get("https://automationexercise.com");

            // Step 2: Wait and click on 'Products'
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement productLink = wait.until(d -> {
                WebElement el = d.findElement(By.xpath("//a[@href='/products']"));
                return (el.isDisplayed() && el.isEnabled()) ? el : null;
            });
            productLink.click();

            // Step 3: Wait and verify navigation to 'ALL PRODUCTS' page
            WebElement allProductsHeader = wait.until(d -> {
                WebElement el = d.findElement(By.xpath("//h2[contains(text(),'All Products')]"));
                return (el.isDisplayed()) ? el : null;
            });
            System.out.println("-Navigated to All Products page.");

            // Step 4: Search for a product
            WebElement searchInput = driver.findElement(By.id("search_product"));
            searchInput.sendKeys("fancy");
            driver.findElement(By.id("submit_search")).click();

            // Step 5: Verify 'SEARCHED PRODUCTS' is visible
            WebElement searchedProductHeader = wait.until(d -> {
                WebElement el = d.findElement(By.xpath("//h2[contains(text(),'Searched Products')]"));
                return (el.isDisplayed()) ? el : null;
            });
            System.out.println("-Searched Products section is visible.");

            // Optional: Verify product result appears
            WebElement productResult = wait.until(d -> {
                WebElement el = d.findElement(By.className("productinfo"));
                return (el.isDisplayed()) ? el : null;
            });
            System.out.println("Product results displayed.");

        } catch (Exception e) {
            System.out.println("Error during automation:");
            e.printStackTrace();
        } finally {
            driver.quit(); // Close browser
        }
    }
}
