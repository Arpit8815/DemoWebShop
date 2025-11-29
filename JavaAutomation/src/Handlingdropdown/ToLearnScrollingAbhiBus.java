package Handlingdropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ToLearnScrollingAbhiBus {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.get("https://www.abhibus.com/");
	    WebElement element = driver.findElement(By.linkText("bus booking offers"));
	    Actions act = new Actions(driver);
	    act.scrollToElement(element).perform();
	    
		
		

	}

}
