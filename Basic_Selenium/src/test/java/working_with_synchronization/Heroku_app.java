package working_with_synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Heroku_app {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();driver.get("https://the-internet.herokuapp.com/dynamic_controls");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		//for Enable
		WebElement enable = driver.findElement(By.xpath("//button[text()='Enable']"));
		enable.click();
		
		//waiting b/w enable to textfield {explicit wait }
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type = 'text']")));
	   // wait.until(ExpectedConditions.elementToBeClickable(checkButton));
		
		//for textfield send name
		WebElement textfield = driver.findElement(By.xpath("//input[@type = 'text']"));
		textfield.sendKeys("anu");
		
		
	   //for remove
		WebElement remove = driver.findElement(By.xpath("//button[text()='Remove']"));
		remove.click();
		
		//for Add
	    WebElement Add = driver.findElement(By.xpath("//button[text()='Add']"));
		Add.click();
		
		
		Thread.sleep(10000);
		driver.quit();
		
		
	}

}
