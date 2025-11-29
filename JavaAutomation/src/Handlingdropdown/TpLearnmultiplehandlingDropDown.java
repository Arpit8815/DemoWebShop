package Handlingdropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TpLearnmultiplehandlingDropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/hp/Downloads/City.html");
		WebElement job_location = driver.findElement(By.id("job location"));
		Select s = new Select(job_location);
		s.selectByIndex(0);
		Thread.sleep(2000);
		s.selectByValue("2");Thread.sleep(2000);
		s.selectByVisibleText("Gurgaon");Thread.sleep(2000);
		s.deselectByIndex(2);Thread.sleep(2000);
		s.deselectByValue("3");Thread.sleep(2000);
		s.deselectByVisibleText("Kolkata");

	}

}
