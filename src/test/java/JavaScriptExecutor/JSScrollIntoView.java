
package JavaScriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class JSScrollIntoView {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("username"))).sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")));

        // Locate PIM element
        WebElement pim = driver.findElement(
                By.xpath("//span[text()='PIM']"));

        // JavaScriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll until PIM element is visible
        js.executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                pim);

        System.out.println("Element scrolled into view successfully");

        driver.quit();
    }
}

