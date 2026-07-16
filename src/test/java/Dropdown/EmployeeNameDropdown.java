package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmployeeNameDropdown {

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

		// Click Admin
		driver.findElement(By.xpath("//span[text()='Admin']")).click();

		// Click Add
		driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

		// Enter Employee Name
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"))
		      .sendKeys("a");

		// Select First Suggestion
		driver.findElement(By.xpath("//div[@role='option'][1]")).click();

		System.out.println("Employee Selected Successfully");

		driver.quit();
	}
}