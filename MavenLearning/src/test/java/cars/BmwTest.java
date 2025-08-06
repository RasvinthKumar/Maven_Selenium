package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class BmwTest {
	@Test
	public void openofficialSite() {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/aclk?sa=L&ai=DChsSEwiz3KTE2t-OAxWVo2YCHXs8CcMYACICCAEQABoCc20&co=1&ase=2&gclid=CjwKCAjwv5zEBhBwEiwAOg2YKNBxqUZwaGlWn9Ng4m6CxyQiH3btHrg8Tk9GichPOTEX835G54tV0BoC6rEQAvD_BwE&cce=2&category=acrcp_v1_32&sig=AOD64_2U8QA6relFzs-trFapHs0-aOB09g&q&nis=4&adurl&ved=2ahUKEwiZ9p7E2t-OAxUv1zgGHQ_NOhIQ0Qx6BAg4EAE");
		Reporter.log("Bmw Launched",true);

	}
}
