import java.awt.Window;
import java.nio.file.Path;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.google.common.io.Files;

public class demo {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\tmrod\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeOptions option = new ChromeOptions();

		option.addArguments("--remote-allow-origins=*");

		WebDriver driver = new ChromeDriver(option);

		driver.get("https://cmpsprojectgroup1.com/wpdemo/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, -document.body.scrollHeight);");

		WebElement loginButton = driver
				.findElement(By.xpath("//a[@href='https://cmpsprojectgroup1.com/wpdemo/wp-login.php']"));

		loginButton.click();

		WebElement registerHref = driver.findElement(
				By.xpath("//a[@href='https://cmpsprojectgroup1.com/wpdemo/wp-login.php?action=register']"));

		registerHref.click();

		WebElement userName = driver.findElement(By.id("user_login"));
		userName.sendKeys("tamer");
		WebElement userMail = driver.findElement(By.id("user_email"));
		userMail.sendKeys("tmrodnc03@gmail.com");

		WebElement registerButton = driver.findElement(By.id("wp-submit"));
		registerButton.click();
		Thread.sleep(3000);

		loginButton = driver.findElement(By.xpath("//a[@href='https://cmpsprojectgroup1.com/wpdemo/wp-login.php']"));
		loginButton.click();

		userName = driver.findElement(By.id("user_login"));
		userName.sendKeys("tamer");
		WebElement password = driver.findElement(By.id("user_pass"));
		password.sendKeys("test1234");
		loginButton = driver.findElement(By.id("wp-submit"));
		loginButton.click();

		Thread.sleep(3000);

		driver.quit();

	}

}
