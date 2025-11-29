package webdriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetCurrentUrl {

	public static void main(String[] args) {
	   WebDriver driver = new ChromeDriver();
	   
	   driver.get("https://krafton.in/");
	   String Url = driver.getCurrentUrl();
	   System.out.println(Url);
	}

}
