package Day1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
/*
Test Case
---------
1)Launch Browser
2)Open URL
3)Validate title should be 
4)close browser

 */

public class FirstTestCase {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//1)Launch Browser
		//ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		
		//2)Open URL
		driver.get("https://www.flipkart.com/");
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		//3)Validate title should be
//		String act_title = driver.getTitle();
//		if (act_title.equals("OrangeHRM"))
//		{
//		   System.out.println("Test Passed");	
//		} else {
//			System.out.println("Test Failed");
//		}
		
		//Click on Furniture
		Thread.sleep(5000);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//img[@alt='Furniture']")).click();
		
		Thread.sleep(5000);
		
//		driver.findElement(By.xpath("//span[contains(text(),'Home & Furniture')]"));
		
		WebElement HFelement = driver.findElement(By.xpath("//span[contains(text(),'Home & Furniture')]"));
		
		Actions action = new Actions(driver);
		action.moveToElement(HFelement).perform();
	
		//driver.findElement(By.xpath("//a[contains(text(),'Beds')]")).click();
		
		driver.findElement(By.xpath("//a[contains(text(),'Bean Bags')]")).click();
		
	WebElement BB =	driver.findElement(By.xpath("//a[@class='R0cyWM' and text()='Bean Bags']"));
		
		if(BB.isDisplayed()) {
			System.out.println("Test Passed: Sucessfully navigated to the Beans Bags page and element is present ");
			}else {
				System.out.println("Test Failed: Sucessfully not navigated to the Beans Bags page and element is not present ");
					
			}
		
		
		
		
		//4)close browser
         // driver.close();
         //driver.quit();
		
	}

}
