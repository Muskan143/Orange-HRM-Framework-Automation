package Frames;


 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class byindex {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Frames.html");

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        // Wait until iframe is available
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.name("SingleFrame")));

        // Switch to first iframe using index
        driver.switchTo().frame(0);

        // Find textbox inside iframe
        WebElement textbox = driver.findElement(
                By.xpath("//input[@type='text']"));

        textbox.sendKeys("Hello Selenium");

        System.out.println("Switched to frame using index");

        // Return to main webpage
        driver.switchTo().defaultContent();

        driver.quit();
    }
}
