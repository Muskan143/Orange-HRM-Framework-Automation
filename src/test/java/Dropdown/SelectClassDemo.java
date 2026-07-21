package Dropdown;

 

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demoqa.com/select-menu");

        WebElement dropdown = driver.findElement(By.id("oldSelectMenu"));

        Select select = new Select(dropdown);

        select.selectByVisibleText("Blue");

        System.out.println("Selected : " +
                select.getFirstSelectedOption().getText());

        driver.quit();
    }
}