package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://demoqa.com/droppable");
	        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
	        System.out.println("Time out");
	        Actions actions = new Actions(driver);       
	        

	        // Example 4: Drag and Drop
	        WebElement source = driver.findElement(By.id("draggable"));
	        WebElement target = driver.findElement(By.id("droppable"));
	        actions.dragAndDrop(source, target).perform();

	}

}
