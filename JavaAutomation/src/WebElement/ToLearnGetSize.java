package WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSize {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().window().getSize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Dimension Size = driver.findElement(By.xpath("//input[@id='small-searchterms']")).getSize();
		System.out.println(Size);

	}

}
