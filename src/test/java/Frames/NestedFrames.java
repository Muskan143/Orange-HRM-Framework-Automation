
package Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class NestedFrames {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Frames.html");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        // Click Nested Frames tab
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Iframe with in an Iframe']"))).click();

        // Wait for outer iframe
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//iframe[@src='MultipleFrames.html']")));

        // Switch to parent frame
        WebElement parentFrame = driver.findElement(
                By.xpath("//iframe[@src='MultipleFrames.html']"));

        driver.switchTo().frame(parentFrame);

        // Switch to child frame
        WebElement childFrame = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//iframe")));

        driver.switchTo().frame(childFrame);

        // Enter text inside child frame
        WebElement textbox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@type='text']")));

        textbox.sendKeys("Hello Nested Frames");

        System.out.println("Text entered inside nested frame");

        // Return to parent frame
        driver.switchTo().parentFrame();

        System.out.println("Returned to parent frame");

        // Return to main webpage
        driver.switchTo().defaultContent();

        System.out.println("Returned to main webpage");

        driver.quit();
    }
}
