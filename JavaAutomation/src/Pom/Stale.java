package Pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Stale {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.myntra.com/");
		
		Myntrapage Pg = new Myntrapage(driver);
		Pg.getSearchTextFeild().sendKeys("shoes",Keys.ENTER);
		Pg.getSearchTextFeild().sendKeys("mobiles");
		
		
		
		
		
		
		
		//WebElement searchTF = driver.findElement(By.xpath("//input[contains(@placeholder,'Search for products')]"));
		//searchTF.sendKeys("shoes",Keys.ENTER);
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Search for products')]")).sendKeys("mobiles");

	}

}
