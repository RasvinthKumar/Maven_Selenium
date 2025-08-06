package Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Launch {
	public static WebDriver driver;
	@Test
	public void launch()
	{
	driver=new ChromeDriver();	
	Reporter.log("Launch browser");
	}
}
