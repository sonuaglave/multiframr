package Iframe;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoMultipleNestedFrame {
	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(2000);

		driver.findElement(By.linkText("Multiple iframe")).click();
		Thread.sleep(2000);

		WebElement firstFrame = driver.findElement(By.cssSelector("iframe.w-full.h-96"));

		
		driver.findElement(By.id("email")).sendKeys("Admin@123@gmail.com");

		driver.findElement(By.id("password")).sendKeys("admin123");

		driver.switchTo().defaultContent();
		Thread.sleep(1000);

		WebElement secondFrame = driver.findElement(By.xpath("(//iframe)[2]"));
		driver.switchTo().frame(secondFrame);

		driver.findElement(By.id("username")).sendKeys("Aditya");

		driver.findElement(By.id("password")).sendKeys("admin123");

		Thread.sleep(2000);
		driver.quit();
	}
}