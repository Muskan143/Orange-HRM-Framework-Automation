package Dropdown;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmployeeSearchDropdowns {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Login
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // Open PIM Module
        driver.findElement(By.xpath("//span[text()='PIM']")).click();

        // Job Title
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[1]")).click();
        driver.findElement(By.xpath("//span[text()='QA Engineer']")).click();

        // Employment Status
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[2]")).click();
        driver.findElement(By.xpath("//span[text()='Full-Time Permanent']")).click();

        // Job Category
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[3]")).click();
        driver.findElement(By.xpath("//span[text()='Officials and Managers']")).click();

        // Sub Unit
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[4]")).click();
        driver.findElement(By.xpath("//span[text()='Engineering']")).click();

        // Location
        driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[5]")).click();
        driver.findElement(By.xpath("//span[text()='New York Sales Office']")).click();

        // Search
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        System.out.println("All dropdowns selected successfully.");

        driver.quit();
    }
}