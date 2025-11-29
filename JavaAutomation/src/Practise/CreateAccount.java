package Practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateAccount {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.get("https://x.com/i/flow/signup");
		driver.findElement(By.xpath("//span[text()='Create account']")).click();
		driver.findElement(By.name("name")).sendKeys("Chalnarenoob");
		driver.findElement(By.name("email")).sendKeys("arpitgolu8815@gmail.com");
		 WebElement month = driver.findElement(By.xpath("//span[text()='Month']"));
		 Select sel = new Select(month);
		 sel.deselectByVisibleText("May");

	}

}
