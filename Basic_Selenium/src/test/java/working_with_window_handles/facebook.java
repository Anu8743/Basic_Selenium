package working_with_window_handles;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		
		String pid = driver.getWindowHandle();
		
		driver.findElement(By.linkText("Meta Pay")).click();
		
		Set<String> id = driver.getWindowHandles();
		
		for(String i : id) {
			driver.switchTo().window(i);
			Thread.sleep(4000);
			
			if(driver.getTitle().contains("Meta")) {
				Thread.sleep(1000);
				driver.close();
				break;
			}
		}
		driver.switchTo().window(pid);
		Thread.sleep(5000);
		driver.close();

	}

}
