 package webdriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TolearnSwitchTo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/30");
		Thread.sleep(20000);
		driver.findElement(By.id("compare")).click();
		
		Set<String> allWindowIds = driver.getWindowHandles();
		for (String Id : allWindowIds) {
			driver.switchTo().window(Id);
			String url = driver.getCurrentUrl();
			if ( url.equals("https://www.flipkart.com/")) {
				break;
			}
		}
		driver.manage().window().fullscreen();
		Thread.sleep(15000);
	}

}
