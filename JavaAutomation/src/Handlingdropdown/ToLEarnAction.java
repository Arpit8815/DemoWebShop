package Handlingdropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLEarnAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//P[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		driver.findElement(By.linkText("Right Click")).click();
		WebElement button = driver.findElement(By.id("btn_a"));
		Actions a = new Actions(driver);
		a.contextClick(button).perform();
		WebElement yesBtn = driver.findElement(By.xpath("//div[text()='Yes']"));
		a.click(yesBtn).perform();
		driver.findElement(By.linkText("Double Click")).click();
		WebElement button2 = driver.findElement(By.id("btn_a"));
		//Actions a = new Actions(driver);
		a.doubleClick(button2).perform();


	}

}
