package TestCases;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wait {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://demoqa.com/text-box");
//	        driver.manage().window().maximize();
	        
	        //Implicit wait
	        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));

	        // Explicit wait
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement submitBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("submit")));
	        submitBtn.click();
	        
	        //Fluent wait
	        FluentWait<WebDriver> wait1 = new FluentWait<>(driver)
	                .withTimeout(Duration.ofSeconds(15))
	                .pollingEvery(Duration.ofSeconds(2))
	                .ignoring(NoSuchElementException.class);

	            WebElement submitBtn1 = wait1.until(new Function<WebDriver, WebElement>() {
	                public WebElement apply(WebDriver driver) {
	                    return driver.findElement(By.id("submit"));
	                }
	            });

	            submitBtn1.click();

	}

}
