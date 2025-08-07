package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://demoqa.com/radio-button");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		 driver.findElement(By.xpath("//label[@for='yesRadio']")).click();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		 String text= driver.findElement(By.xpath("//span[@class='text-success']")).getText();
		 System.out.println(text);
		  if(text.equals("Yes"))
		  {
			  System.out.println("Pass");
		  }
		  else
		  {
			  System.out.println("Fail");
		  }
		 

	}

}
