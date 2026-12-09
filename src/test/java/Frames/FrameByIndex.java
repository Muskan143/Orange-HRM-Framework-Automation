
package Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FrameByIndex {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Frames.html");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait for iframe using its name
        WebElement frame = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.name("SingleFrame")));

        // Switch to iframe
        driver.switchTo().frame(frame);

        // Find textbox inside iframe
        WebElement textbox = driver.findElement(
                By.xpath("//input[@type='text']"));

        textbox.sendKeys("Hello Selenium");

        System.out.println("Text entered successfully");

        // Return to main webpage
        driver.switchTo().defaultContent();

        driver.quit();
    }
}
