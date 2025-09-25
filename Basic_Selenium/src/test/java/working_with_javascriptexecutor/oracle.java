package working_with_javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class oracle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.loction='https://www.oracle.com/java/technologies/javase-jdk24-doc-downloads.html';");
		Thread.sleep(1000);
		
		WebElement aa = driver.findElement(By.xpath("//a[text()='jdk-24.0.2_doc-all.zip']"));
		
	}

}
