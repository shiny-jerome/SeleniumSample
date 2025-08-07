package TestCases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		 driver.get("https://www.facebook.com/login.php/");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
		
		//By.id
		
//		WebElement txtUsername=driver.findElement(By.id("email"));
//		txtUsername.sendKeys("username");
		
		//driver.findElement(By.id("email")).sendKeys("username");
		
		//By.name
		
		//By.classname
//		WebElement txtUsername=driver.findElement(By.className("inputtext"));
//		txtUsername.sendKeys("username");
		
		//By.linkedtext
//		WebElement lnkForgotPwd=driver.findElement(By.linkText("Forgotten account?"));
//		lnkForgotPwd.click();
		
		//By.partiallinktext
//		WebElement lnkForgotPwd=driver.findElement(By.partialLinkText("Forgotten"));
//		lnkForgotPwd.click();
		
		//By.tagname
//		List<WebElement> inputs=driver.findElements(By.tagName("input"));
//		
//		System.out.println("Number of inputs="+inputs.size());
		
//		inputs.get(0).sendKeys("username");
//		inputs.get(1).sendKeys("username");
		
		//By.cssselector
		  
		//id
//		WebElement txtUsername=driver.findElement(By.cssSelector("#email"));
//		txtUsername.sendKeys("username");
		
		//class name
		WebElement txtUsername=driver.findElement(By.cssSelector(".inputtext._55r1._1kbt"));
		txtUsername.clear();
		txtUsername.sendKeys("username");
     	
     	txtUsername.click();
     	txtUsername.submit();
     	
     	txtUsername.isSelected();
     	
     	txtUsername.isEnabled();
     	
     	String text=txtUsername.getText();
     	
//     	txtUsername.getAttribute("")
     	
     	Dimension size=txtUsername.getSize();
     	size.getHeight();
     	size.getWidth();
     	
     	Point point=txtUsername.getLocation();
     	int x=point.getX();
     	int y=point.getY();
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
     	
		
//		 WebElement txtUsername=driver.findElement(By.xpath("//input[@id='email']"));
//			txtUsername.sendKeys("username");
     	
     	
//		
		
		
		
		
		
		
		
		
		

	}

}
