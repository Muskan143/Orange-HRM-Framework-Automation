package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserRoleDropdown {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Login
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();

		// Admin Module
		driver.findElement(By.xpath("//span[text()='Admin']")).click();

		// Add User
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

		// User Role Dropdown
		driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[1]")).click();

		// Select Admin
		driver.findElement(By.xpath("//span[text()='Admin']")).click();

		System.out.println("User Role Selected Successfully");

		driver.quit();
	}
}