package ParalleExecutionDistribute;
import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.testng.Reporter;
	import org.testng.annotations.AfterMethod;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.BeforeTest;

	public class BassClass1 {
		public static WebDriver driver;
		@BeforeTest
	public void OpenBrowser() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		Reporter.log("OpenBrowser", true);
		}
		@BeforeMethod
		public void login() {
			driver.findElement(By.linkText("Log in")).click();
			driver.findElement(By.id("Email")).sendKeys("admin123@email.com");
			driver.findElement(By.id("Password")).sendKeys("12345678");
			driver.findElement(By.className("login-button")).click();
			Reporter.log("login",true);
		}
		@AfterMethod
		public void Logout() {
			driver.findElement(By.linkText("Log out")).click();
			Reporter.log("Logout",true);
		}
		@AfterTest
		public void CloseBrowser() {
			driver.quit();
			Reporter.log("CloseBrowser", true);
		}
	}

