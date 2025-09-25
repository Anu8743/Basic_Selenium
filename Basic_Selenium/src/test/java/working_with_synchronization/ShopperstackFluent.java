package working_with_synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class ShopperstackFluent {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://shoppersstack.com/products_page/24");

		Thread.sleep(10000);
		driver.findElement(By.id("Check Delivery")).sendKeys("201301");
		WebElement checkButton = driver.findElement(By.id("Check"));
		checkButton.sendKeys("201301");

//       EXPLICIT WAIT
//      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//      wait.until(ExpectedConditions.elementToBeClickable(CheckButton));

		
//		FLUENT WAIT
		FluentWait wait = new FluentWait(driver);
		wait.withTimeout(Duration.ofSeconds(15));
		wait.pollingEvery(Duration.ofMillis(1000));

		wait.until(ExpectedConditions.elementToBeClickable(checkButton));

		checkButton.click();
		Thread.sleep(2000);

	}

}
