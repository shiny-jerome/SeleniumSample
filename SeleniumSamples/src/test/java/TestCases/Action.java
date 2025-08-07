package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebDriver;
public class Action {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://demoqa.com/buttons");
//	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
	        

	        Actions actions = new Actions(driver);

	        // Example 1: Hover over an element
	        WebElement elementToHover = driver.findElement(By.xpath("//button[text()='Click Me']"));
	        actions.moveToElement(elementToHover).perform();

	        // Example 2: Right-click (context click)
	        WebElement rightClickButton = driver.findElement(By.id("rightClickBtn"));
	        actions.contextClick(rightClickButton).perform();

	        // Example 3: Double-click
	        WebElement doubleClickButton = driver.findElement(By.id("doubleClickBtn"));
	        actions.doubleClick(doubleClickButton).perform();
	        
	        

	        

	}

}
