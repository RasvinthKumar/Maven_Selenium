package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class BenzTest {
	@Test
	public void openofficialSite() {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/aclk?sa=L&ai=DChsSEwiNvpvP2t-OAxVjqWYCHf18Bg0YACICCAEQABoCc20&ae=2&co=1&ase=2&gclid=CjwKCAjwv5zEBhBwEiwAOg2YKByFkWHA_TdndA4sn6k7mTAVwNoxVFPEZN59zRtgL9tjLF6NDl0VfhoC89UQAvD_BwE&cce=2&category=acrcp_v1_71&sig=AOD64_2uH-J-8loCJa1wSLxkCNCbH5Bi2A&q&nis=4&adurl&ved=2ahUKEwjU5JXP2t-OAxXF4jgGHa4pHuMQ0Qx6BAg4EAE");
		Reporter.log("Benz Launched",true);
	}
}
