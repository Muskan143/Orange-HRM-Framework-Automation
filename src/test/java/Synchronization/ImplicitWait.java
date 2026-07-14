package Synchronization;

 

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) {

		// Launch Browser
		WebDriver driver = new ChromeDriver();

		// Maximize Browser
		driver.manage().window().maximize();

		// Apply Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open OrangeHRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Enter Username
		driver.findElement(By.name("username")).sendKeys("Admin");

		// Enter Password
		driver.findElement(By.name("password")).sendKeys("admin123");

		// Click Login
		driver.findElement(By.cssSelector("button[type='submit']")).click();

		// Verify Dashboard
		String heading = driver.findElement(By.tagName("h6")).getText();

		System.out.println("Dashboard Heading : " + heading);

		// Close Browser
		driver.quit();
	}
}