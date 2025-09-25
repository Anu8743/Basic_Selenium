package working_with_action;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Zomato {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.zomato.com/");

		Thread.sleep(5000);
		
		TakesScreenshot tks = (TakesScreenshot) driver;
		File src = tks.getScreenshotAs(OutputType.FILE);
		File destination = new File(
				"C:\\ANU\\java eclipse\\A-12-selenium-superstar\\src\\test\\java\\working_with_screenshot\\Zomato.png");
		FileHandler.copy(src, destination);
		
		System.out.println("Screenshot taken successfully!!!");
		
		Thread.sleep(3000);
		driver.quit();
			
	}
}
