package HandlingPopup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HiddenPopup {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[text()='Hidden division']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Add Customer']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("customerName")).sendKeys("Arpit");Thread.sleep(1000);
		Thread.sleep(1000);
		driver.findElement(By.id("customerEmail")).sendKeys("arpitgolu098@gmail.com");
		Thread.sleep(1000);
		WebElement Product = driver.findElement(By.id("prod"));
		Select a = new Select(Product);
		a.selectByVisibleText("Mobile");
		driver.findElement(By.id("message")).sendKeys("done");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		Thread.sleep(6000);
        driver.quit();
	}

}
