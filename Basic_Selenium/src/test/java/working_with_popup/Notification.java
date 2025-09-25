package working_with_popup;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Notification {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		Notifucation pop-up
		ChromeOptions set1 = new ChromeOptions();
		set1.addArguments("--disable-notifications");
//		set1.addArguments("--incognito");
		set1.addArguments("--start-maximized");
		
		
		WebDriver driver = new ChromeDriver(set1);
//		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.easemytrip.com/");
		
		Thread.sleep(10000);
		//driver.quit();
	
	}

}
