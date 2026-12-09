package Frames;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FrameByName {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Frames.html");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait for iframe
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.name("SingleFrame")));

        // Switch to frame using name
        driver.switchTo().frame("SingleFrame");

        // Locate textbox inside frame
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@type='text']")))
                .sendKeys("Hello Selenium");

        System.out.println("Text entered using frame name");

        // Return to main webpage
        driver.switchTo().defaultContent();

        driver.quit();
    }
}
