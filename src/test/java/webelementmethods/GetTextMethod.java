package webelementmethods;

 

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextMethod {

	public static void main(String[] args) {

		// Launch Chrome Browser
		WebDriver driver = new ChromeDriver();

		// Maximize Browser
		driver.manage().window().maximize();

		// Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open OrangeHRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		// Capture "Forgot your password?" text
		String text = driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p orangehrm-login-forgot-header']")).getText();

		// Print the text
		System.out.println("Text is : " + text);

		// Close browser
		driver.quit();

	}
}