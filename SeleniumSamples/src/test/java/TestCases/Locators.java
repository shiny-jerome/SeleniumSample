package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://www.facebook.com/login.php/");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		 
//		 driver.findElement(By.id("email")).sendKeys("username");

		 //		 driver.findElement(By.tagName("input")).sendKeys("username");

		 //		 driver.findElement(By.cssSelector("input#email")).sendKeys("username");
//		 driver.findElement(By.cssSelector("input#email")).sendKeys("username");
		 driver.findElement(By.className("inputtext")).sendKeys("username");
//		 driver.findElement(By.xpath("//input[@id='email']")).sendKeys("username");
		 driver.findElement(By.name("pass")).sendKeys("pwd");
//		 driver.findElement(By.id("loginbutton")).click();
		 driver.findElement(By.linkText("Forgotten account?")).click();
//		 driver.findElement(By.partialLinkText("Sign up")).click();
		 
		 
		 
	}

}
