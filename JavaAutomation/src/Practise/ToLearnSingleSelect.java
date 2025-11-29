package Practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSingleSelect {

	public static void main(String[] args) {
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
       driver.get("file:///C:/Users/hp/Downloads/City.html");
       WebElement City = driver.findElement(By.id("city"));
       Select sel = new Select(City);
       //sel.selectByIndex(4);
       //sel.selectByValue("5");
       sel.selectByVisibleText("Delhi");

	}

}
