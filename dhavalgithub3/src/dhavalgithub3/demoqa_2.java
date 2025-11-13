package dhavalgithub3;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoqa_2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/text-box");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,250)", "");
		
		
		driver.findElement(By.id("userName")).sendKeys("Dhaval");
		
		
		driver.findElement(By.id("userEmail")).sendKeys("dha@aa.com");
		

		driver.findElement(By.id("currentAddress")).sendKeys("Thaltej");
		
		
		
		driver.findElement(By.id("permanentAddress")).sendKeys("Thaltej");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("window.scrollBy(0,250)", "");
		
		
		//Thread.sleep(5000);
		
		
		driver.findElement(By.xpath("//*[@id=\"submit\"]")).click();
		
	}

}
