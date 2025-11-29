package datadriverntesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		// step 1: create fileInpiutstream object
		FileInputStream fis = new FileInputStream("./Testdata/commondata.properties");
		
		//step2: create respective file data object 
		Properties pro = new Properties();
		
		//step3:call read methods
		pro.load(fis);
		String Email = pro.getProperty("url");
		System.out.println(Email);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(Email); 

	}

}
