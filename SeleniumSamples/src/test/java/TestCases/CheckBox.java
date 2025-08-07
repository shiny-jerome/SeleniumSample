package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/checkbox");
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));

		// Expand all checkboxes
		WebElement expandButton = driver.findElement(By.cssSelector("button[title='Expand all']"));
		expandButton.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Click on "Desktop" checkbox
		WebElement desktopCheckbox = driver.findElement(By.xpath("//span[text()='Desktop']/preceding-sibling::span[@class='rct-checkbox']"));
		desktopCheckbox.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
	}

}
