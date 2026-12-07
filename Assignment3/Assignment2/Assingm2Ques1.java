import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Demo03Main {
	static void delay(int ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		String url = "https://nilesh-g.github.io/learn-web/JS/demo16.html";
		WebDriver driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(20000));
		driver.get(url);
		delay(2000);
		
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		delay(2000);
		
		WebElement nameInput = driver.findElement(By.id("nameInput"));
		nameInput.sendKeys("Nilesh Ghule");
		delay(2000);
		
		WebElement emailInput = driver.findElement(By.id("emailInput"));
		emailInput.sendKeys("nilesh@gmail.com");
		delay(2000);
		
		WebElement mobileInput = driver.findElement(By.id("mobileInput"));
		mobileInput.sendKeys("9527331338123");
		delay(2000);
		
		WebElement queryInput = driver.findElement(By.id("queryInput"));
		queryInput.sendKeys("What is placement of Aug26 CDAC batch?");
		delay(2000);
		
		WebElement submitBtn = driver.findElement(By.cssSelector("input[type='submit']"));
		submitBtn.click();
		delay(2000);
		
		WebElement msgSpan = driver.findElement(By.id("msg"));
		System.out.println("Status: " + msgSpan.getText());
		delay(5000);
		
		driver.quit();
	}
}
