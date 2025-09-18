	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.JavascriptExecutor;
	
	public class DrupalTest {
		public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver",
					"C:\\Users\\tmrod\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			ChromeOptions option = new ChromeOptions();
	
			option.addArguments("--remote-allow-origins=*");
	
			WebDriver driver = new ChromeDriver(option);
			driver.manage().window().maximize();
			driver.get("http://216.225.192.63/dpdemo/");
			// <a href='https://www.drupal.org'>Drupal</a>
			WebElement element = driver.findElement(By.xpath("//a[@href='https://www.drupal.org']"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true)", element);
			Thread.sleep(3000);
			element.click();
			driver.navigate().back();
	
			js.executeScript("window.scrollTo(0, -document.body.scrollHeight);");
			WebElement logInLink = driver.findElement(By.xpath("//a[@href='/dpdemo/user/login']"));
			Thread.sleep(3000);
			logInLink.click();
			
			WebElement username = driver.findElement(By.id("edit-name"));
			username.sendKeys("admin");
			WebElement password = driver.findElement(By.id("edit-pass"));
			password.sendKeys("test1234");
			WebElement login = driver.findElement(By.name("op"));
			login.click();
			
			//<a href="/dpdemo/user"
			Thread.sleep(3000);
			driver.findElement(By.xpath("//a[@href='/dpdemo/user']")).click();
			driver.findElement(By.xpath("//a[@href='/dpdemo/user/logout']")).click();
			
					
			
		}
	
	}
