package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StatusDropdown {

	public static void main(String[] args) {

		// Launch Browser
		WebDriver driver = new ChromeDriver();

		// Maximize Browser
		driver.manage().window().maximize();

		// Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open OrangeHRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Login
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.cssSelector("button[type='submit']")).click();

		// Click Admin Module
		driver.findElement(By.xpath("//span[text()='Admin']")).click();

		// Click Add Button
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

		// Click Status Dropdown
		driver.findElement(By.xpath("(//div[contains(@class,'oxd-select-text')])[2]")).click();

		// Select Enabled
		driver.findElement(By.xpath("//span[text()='Enabled']")).click();

		System.out.println("Status Selected Successfully");

		driver.quit();
	}
}