package TestCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserCommands {
	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://www.google.com");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		 
		 System.out.println("Page source="+driver.getPageSource()); 
		 System.out.println("Page title="+driver.getTitle()); 
		 System.out.println("Current url="+driver.getCurrentUrl()); 
//		 driver.close();
//		 driver.quit();
		 
	}

}
