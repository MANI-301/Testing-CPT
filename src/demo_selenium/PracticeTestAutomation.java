package demo_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ById;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeTestAutomation {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver wb=new ChromeDriver();
		
		wb.get("https://practicetestautomation.com/practice-test-login/");
		
		wb.manage().window().maximize();
		
		
		WebElement username=wb.findElement(By.id("username"));		
		username.click(); 
		username.sendKeys("student");
		
		WebElement password=wb.findElement(By.id("password"));
		password.clear();
		password.sendKeys("1234A");
		
		
		WebElement submit =wb.findElement(By.id("submit"));
		submit.click();
		
		
		WebElement errormsg=wb.findElement(By.id("error"));
		
		String error= errormsg.getText();
		System.out.println(error);
		
		
		
		}

}
