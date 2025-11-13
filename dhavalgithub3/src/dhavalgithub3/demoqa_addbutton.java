package dhavalgithub3;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoqa_addbutton {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		
		
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/webtables");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,150)", "");
		
		
		driver.findElement(By.id("addNewRecordButton")).click();
		
		driver.findElement(By.id("firstName")).sendKeys("Dhaval");
		
		driver.findElement(By.id("lastName")).sendKeys("Patel");
		
		driver.findElement(By.id("userEmail")).sendKeys("dha@aa.com");
		
		driver.findElement(By.id("age")).sendKeys("50");
		
		driver.findElement(By.id("salary")).sendKeys("100");
		
		driver.findElement(By.id("department")).sendKeys("Medicine");
		driver.findElement(By.id("submit")).click();
		Thread.sleep(5000);
		
		
		driver.findElement(By.id("edit-record-4")).click();
		
		driver.findElement(By.id("firstName")).clear();
        driver.findElement(By.id("firstName")).sendKeys("Alaina");
		
        driver.findElement(By.id("lastName")).clear();
        driver.findElement(By.id("lastName")).sendKeys("Austin");
        
        driver.findElement(By.id("userEmail")).clear();
		driver.findElement(By.id("userEmail")).sendKeys("aaa@aa.com");
		
		driver.findElement(By.id("age")).clear();
		driver.findElement(By.id("age")).sendKeys("25");
		
		driver.findElement(By.id("salary")).clear();
		driver.findElement(By.id("salary")).sendKeys("555");
		
		
		driver.findElement(By.id("department")).clear();
		driver.findElement(By.id("department")).sendKeys("Medicine");
		
		
		driver.findElement(By.id("submit")).click();
		
		
		driver.findElement(By.id("delete-record-4")).click();
		
		
		
		
		
		
		
		
		
		
	
	
		
		
		
				
	
		
		
		
		
		
		

	}

}
