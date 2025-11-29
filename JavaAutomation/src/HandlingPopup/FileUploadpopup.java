package HandlingPopup;

import java.time.Duration;

import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FileUploadpopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("fullName")).sendKeys("Arpit gupta");
		Thread.sleep(2000);
		driver.findElement(By.id("emailId")).sendKeys("arpitgolu098@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("arpit8815");
		Thread.sleep(2000);
		driver.findElement(By.id("mobile")).sendKeys("8815847830");
		Thread.sleep(2000);
		WebElement City = driver.findElement(By.id("city"));
		Select s = new Select(City);
		s.selectByVisibleText("Mumbai");
		Thread.sleep(2000);
		driver.findElement(By.id("resume")).sendKeys("C:\\Users\\hp\\Downloads\\CV_2024073123063240.pdf");
		Thread.sleep(2000);
		
		WebElement skills = driver.findElement(By.xpath("//select[@multiple]"));
		Select a = new Select(skills);
		a.selectByIndex(1);
		a.selectByIndex(3);
		Thread.sleep(2000);
		
		driver.findElement(By.id("alert")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Create Profile']")).click();
		
		

	}

}
