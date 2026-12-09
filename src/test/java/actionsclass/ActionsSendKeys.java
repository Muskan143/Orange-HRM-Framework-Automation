package actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionsSendKeys {

    public static void main(String[] args) {

        // Step 1: Launch Browser
    	WebDriver driver = new ChromeDriver();

        // Step 2: Maximize Browser
        driver.manage().window().maximize();

        // Step 3: Open OrangeHRM
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 4: Locate Username
        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")));

        // Step 5: Locate Password
        WebElement password = driver.findElement(By.name("password"));

        // Step 6: Locate Login Button
        WebElement login = driver.findElement(
                By.cssSelector("button[type='submit']"));

        // Step 7: Create Actions Object
        Actions act = new Actions(driver);

        // Step 8: Enter Username using Actions
        act.sendKeys(username, "Admin").perform();

        // Step 9: Enter Password using Actions
        act.sendKeys(password, "admin123").perform();

        // Step 10: Click Login using Actions
        act.click(login).perform();

        // Step 11: Verify Dashboard
        WebElement dashboard = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[text()='Dashboard']")));

        System.out.println("Login Successful");
        System.out.println("Page Heading: " + dashboard.getText());

        // Step 12: Close Browser
        driver.quit();
    }
}
