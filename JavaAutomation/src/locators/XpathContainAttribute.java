package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathContainAttribute {

	public static void main(String[] args) throws InterruptedException {
	      WebDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      	
	      driver.get("https://www.instagram.com/");
	      Thread.sleep(15000);
	      
	     
	      driver.findElement(By.xpath("//span[contains(text(),'Articles')]")).click();

	}

}
