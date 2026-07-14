package webelementmethods;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickMethod {

	public static void main(String[] args) {

		// Launch Chrome Browser
		WebDriver driver = new ChromeDriver();

		// Maximize Browser
		driver.manage().window().maximize();

		// Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open OrangeHRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Enter Username
		driver.findElement(By.name("username")).sendKeys("Admin");

		// Enter Password
		driver.findElement(By.name("password")).sendKeys("admin123");

		// Click Login Button
		driver.findElement(By.cssSelector("button[type='submit']")).click();

		// Print Dashboard Title
		System.out.println(driver.getTitle());

		// Close Browser
		driver.quit();

	}
}