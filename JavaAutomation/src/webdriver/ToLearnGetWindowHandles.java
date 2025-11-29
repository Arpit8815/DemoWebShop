package webdriver;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetWindowHandles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/27");
		Thread.sleep(15000);
		
		driver.findElement(By.id("compare")).click();
		
		        Set<String> allwindowId = driver.getWindowHandles();
		System.out.println(allwindowId);
		
		for ( String id : allwindowId ) {
			System.out.println(id);
		}	
		driver.quit();
	}

}
