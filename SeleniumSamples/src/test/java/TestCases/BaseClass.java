package TestCases;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	
	static WebDriver driver;
	
	Properties prop;

	public static void main(String[] args) throws IOException {
		

		
		
		setUpDriver("chrome");
		
		BaseClass bs=new BaseClass();
		bs.loadConfigData();
		
		String baseUrl=bs.prop.getProperty("baseurl");		
		
		launchUrl(baseUrl);
		
		driver.navigate().to("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
//		driver.navigate().back();
//		driver.navigate().forward();
//		driver.navigate().refresh();
		
		System.out.println("Current url="+driver.getCurrentUrl()); 
		System.out.println("Page source="+driver.getPageSource()); 
		System.out.println("Page title="+driver.getTitle()); 
		
//		driver.close();
//		driver.quit();
		
		
	}

	private static void launchUrl(String baseUrl) {
		driver.get(baseUrl);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
	}
	
	private static void setUpDriver(String browser) {
		if(browser.equals("chrome"))
		{
			driver=new ChromeDriver();
			
		}else if(browser.equals("firfox"))
		{
			driver=new FirefoxDriver();
		}else if(browser.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		
	}

	

	private void loadConfigData() throws IOException {
		
		try {
			prop=new Properties();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String filePath=System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties";
		FileInputStream fc=new FileInputStream(filePath);
		prop.load(fc);
		
	}
	
	
	public void logout()
	{
		driver.close();
		driver.quit();
	}
	
	
	
	
	
	
	

}
