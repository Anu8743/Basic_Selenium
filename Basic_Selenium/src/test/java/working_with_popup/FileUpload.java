package working_with_popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("file:///C:/ANU/java%20eclipse/A-12-selenium-superstar/src/test/java/html/Fileupload.html");
		
		driver.findElement(By.id("username")).sendKeys("Anu singh");
		Thread.sleep(3000);
		
		driver.findElement(By.id("resumeUpload")).sendKeys("C:/Users/singh/Desktop/wipro_interview.pdf");
		Thread.sleep(4000);
		driver.quit();
		

	}

}
