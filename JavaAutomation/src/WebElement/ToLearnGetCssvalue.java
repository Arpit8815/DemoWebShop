package WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetCssvalue {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/login");
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		 WebElement value = driver.findElement(By.xpath("//div[@class='validation-summary-errors']"));
	    System.out.println(value.getCssValue("font-size"));
	    System.out.println(value.getCssValue("color"));
	    System.out.println(value.getCssValue("font-weight"));
	    System.out.println(value.getCssValue("font-family"));
	    
	}

}
