package webelementmethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayedMethod {

	public static void main(String[] args) {

		// Launch Chrome Browser
		WebDriver driver = new ChromeDriver();

		// Maximize Browser
		driver.manage().window().maximize();

		// Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open OrangeHRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Check Username Textbox
		boolean status = driver.findElement(By.name("username")).isDisplayed();

		// Print Result
		System.out.println("Username Textbox Displayed : " + status);

		// Close Browser
		driver.quit();
	}
}
