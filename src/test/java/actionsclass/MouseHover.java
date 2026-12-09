
package actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MouseHover {

    public static void main(String[] args) {

        // Step 1: Launch Browser
    	WebDriver driver = new ChromeDriver();

        // Step 2: Maximize Browser
        driver.manage().window().maximize();

        // Step 3: Open OrangeHRM
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 4: Login
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("username"))).sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Step 5: Wait for Dashboard
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-userdropdown-tab")));

        // Step 6: Locate Profile Icon
        WebElement profile = driver.findElement(
                By.cssSelector(".oxd-userdropdown-tab"));

        // Step 7: Create Actions Object
        Actions act = new Actions(driver);

        // Step 8: Move Mouse to Profile
        act.moveToElement(profile).perform();

        // Step 9: Click Profile using Actions
        act.click(profile).perform();

        // Step 10: Locate Logout
        WebElement logout = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[text()='Logout']")));

        // Step 11: Click Logout using Actions
        act.click(logout).perform();

        System.out.println("Logout Successful");

        // Step 12: Close Browser
        driver.quit();
    }
}
