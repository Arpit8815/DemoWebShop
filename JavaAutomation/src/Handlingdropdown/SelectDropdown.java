package Handlingdropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("file:///C:/Users/hp/Downloads/City.html");
	    WebElement City = driver.findElement(By.id("city"));
	    Select s =  new Select ( City);
	    Thread.sleep(2000);
	    s.selectByIndex(1);
	    s.selectByValue("1");
	    s.selectByVisibleText("Chennai");
	}

}
