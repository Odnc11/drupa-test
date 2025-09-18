import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Student {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\tmrod\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		ChromeOptions option = new ChromeOptions();

		option.addArguments("--remote-allow-origins=*");

		WebDriver driver = new ChromeDriver(option);

		driver.get("https://cmpsprojectgroup1.com/isit356/subscription/");

		// Locate form fields and fill them
		WebElement firstName = driver.findElement(By.id("firstName"));
		firstName.sendKeys("John");

		WebElement lastName = driver.findElement(By.id("lastName"));
		lastName.sendKeys("Doe");

		// Select year (radio button)
		WebElement seniorYear = driver.findElement(By.id("senior"));
		seniorYear.click();

		// Select clubs (checkboxes)
		WebElement soccerClub = driver.findElement(By.id("soccer"));
		soccerClub.click();

		WebElement gameClub = driver.findElement(By.id("game"));
		gameClub.click();

		WebElement writingClub = driver.findElement(By.id("writing"));
		writingClub.click();

		WebElement programmingClub = driver.findElement(By.id("programming"));
		programmingClub.click();

		// Scroll to the submit button (if necessary)
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement subscribeButton = driver.findElement(By.id("subscribe"));
		js.executeScript("arguments[0].scrollIntoView(true);", subscribeButton);

		// Submit the form
		subscribeButton.click();

		// Adding a pause to view the result before closing the browser
		Thread.sleep(5000);

		// accept the pop-up
		driver.switchTo().alert().accept();

		// Adding a pause to view the result before closing the browser
		Thread.sleep(5000);

		// Close the browser
		driver.quit();
	}

}
