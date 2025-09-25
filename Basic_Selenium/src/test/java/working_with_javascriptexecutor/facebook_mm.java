package working_with_javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook_mm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
//		with the help of javascript we can click on url
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("window.location='https://www.facebook.com/';");
		
//		with the help of javascript we can click on create new account
		WebElement cna = driver.findElement(By.linkText("Create new account"));
		jse.executeScript("arguments[0].click();",cna);
		
		
//		click ho raha hai 
//		WebElement custom =driver.findElement(By.xpath("//label[text()='Custom']"));
//		jse.executeScript("arguments[0].click();",custom);
//		Thread.sleep(3000);
		
//		click() => click()
//		sendKeys() => value=''
		
//		value add ho raha hai 
		String ff = "female";
		WebElement cg = driver.findElement(By.id("custom_gender"));
//		jse.executeScript("arguments[0].value='Female';",cg);
		jse.executeScript("arguments[0].value=arguments[1];",cg,ff);
		
		Thread.sleep(5000);
//		driver.quit();

	}

}
