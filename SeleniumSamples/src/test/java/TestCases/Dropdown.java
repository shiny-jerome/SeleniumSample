package TestCases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		 driver.get("https://demoqa.com/select-menu");
	        driver.manage().window().maximize();
//	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	        
	        // Locate the dropdown element (Old Style Select Menu)
	        WebElement oldStyleMenu = driver.findElement(By.id("oldSelectMenu"));

	        // Use Select class for static dropdown
	        Select select = new Select(oldStyleMenu);

	        // Select by visible text
	        select.selectByVisibleText("Purple");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//	         Select by index
	        select.selectByIndex(3);
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//	        // Select by value
	        select.selectByValue("red");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // Print selected option
	        WebElement selectedOption = select.getFirstSelectedOption();
	        System.out.println("Selected: " + selectedOption.getText());
	        
	     // Get all options
	        List<WebElement> allOptions = select.getOptions();

	        // Print each option text
	        for (WebElement option : allOptions) {
	            System.out.println(option.getText());
	        }

	        // Close browser
//	        driver.quit();
	}

}
