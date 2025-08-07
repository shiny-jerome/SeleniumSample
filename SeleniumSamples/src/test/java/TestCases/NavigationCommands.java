package TestCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationCommands {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
        
		//Navigation commands
		driver.navigate().to("https://demoqa.com/text-box");
		driver.navigate().back();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		driver.navigate().forward();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		driver.navigate().refresh();

	}
}
