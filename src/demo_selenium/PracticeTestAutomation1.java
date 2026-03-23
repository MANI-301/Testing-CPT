package demo_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeTestAutomation1 {

	public static void main(String[] args) throws InterruptedException {
		
WebDriver wb=new ChromeDriver();
		
		wb.get("https://practicetestautomation.com/practice-test-login/");
		
		wb.manage().window().maximize();
		
		
		WebElement username=wb.findElement(By.id("username"));		
		username.click(); 
		username.sendKeys("student");
//		
//		WebElement password=wb.findElement(By.id("password"));
//		password.clear();
//		password.sendKeys("Password123");
//		
//		
//		WebElement submit =wb.findElement(By.id("submit"));
//		submit.click();
		
		Thread.sleep(2000);
		String s=username.getAttribute("name");
		System.out.println(s);
		
		
		System.out.println(username.getTagName());
		
		System.out.println(username.getSize());
		
		System.out.println(username.isDisplayed());
		
		System.out.println(username.isEnabled());
		System.out.println(username.isSelected());
		
		username.clear();
		
		

	}

}
