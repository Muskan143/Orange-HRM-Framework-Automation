package webelementmethods;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClearMethod {

	public static void main(String[] args) throws InterruptedException {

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

		// Wait for 3 seconds
		Thread.sleep(3000);

		// Clear Username
		driver.findElement(By.name("username")).clear();

		// Clear Password
		driver.findElement(By.name("password")).clear();

		System.out.println("Username and Password cleared successfully.");

		driver.quit();
	}
}